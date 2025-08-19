package X;

import Y.ACListenerS549S0100000_23;
import Y.AObjectS305S0100000_14;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric;
import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.live.api.commerce.param.ICommerceInfoTracer;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.dialog.ECFlashPromotionDialog;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.livesdk.livecommerce.event.refactor.EntranceShowStatusByRoomState;
import com.bytedance.android.livesdk.livecommerce.event.refactor.ReportWhenEnter;
import com.bytedance.android.livesdk.livecommerce.event.refactor.RequestLivePromotions;
import com.bytedance.android.livesdk.livecommerce.eventcenter.LiveEventCenter;
import com.bytedance.android.livesdk.livecommerce.messagev2.interceptor.UpdatePopPromotionInterceptor;
import com.bytedance.android.livesdk.livecommerce.model.AuctionUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuthorOrderLimitInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2BarrageBuyInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2CouponInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopMsgProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2PopupInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2RoomTagOfflineInfo;
import com.bytedance.android.livesdk.livecommerce.model.EndTimeRefreshInfo;
import com.bytedance.android.livesdk.livecommerce.model.LiveCommonMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveHighHeatMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveInteractionMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.android.livesdk.livecommerce.model.LiveSellerMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.ProductUpdateMessage;
import com.bytedance.android.livesdk.livecommerce.promotion.card.DefaultPromotionSimpleSku;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model.LivePromotionListStreamOptConfig;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.LynxAnchorPromotionListUtils;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectInfo;
import com.bytedance.android.livesdk.livecommerce.room.utils.LiveRoomRedirectPriority;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OVH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVH {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(boolean z, final RealRoomController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(new C0OYK() { // from class: X.1Gir
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    String str;
                    String str2;
                    boolean z2;
                    String str3;
                    int i;
                    Intrinsics.checkNotNullParameter(message, "message");
                    C2335311GMs c2335311GMs = message.a;
                    if (c2335311GMs != null) {
                        str = c2335311GMs.LIZIZ;
                        str2 = c2335311GMs.LIZ;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    if (c2335311GMs != null) {
                        z2 = c2335311GMs.LJFF;
                    } else {
                        z2 = false;
                    }
                    C2344271Gis c2344271Gis = new C2344271Gis();
                    C2335311GMs c2335311GMs2 = message.a;
                    if (c2335311GMs2 == null || (str3 = c2335311GMs2.LJ) == null) {
                        str3 = "";
                    }
                    c2344271Gis.LIZLLL(str3);
                    c2344271Gis.LIZJ(str2);
                    c2344271Gis.LIZIZ(z2);
                    if (!ECAppInfoService.INSTANCE.isLocalTest()) {
                        message = null;
                    }
                    c2344271Gis.LIZ(message);
                    if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LiveInteractionMessage", "ProductListUpdateMessage", "ProductUpdateMessage"}), str)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                    C2214481Bf1.LIZ.getClass();
                    C2214481Bf1.LIZ("Live").LJII(null, str, c2344271Gis, i);
                    return false;
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OUa
                public final LruCache<String, Long> LJ;

                @Override // X.C0OYK
                public final boolean LJ() {
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = new LruCache<>(100);
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    String str;
                    long jLongValue;
                    InterfaceC624380OUf interfaceC624380OUf;
                    int i;
                    String str2;
                    String str3;
                    String typeStr;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof ProductRefreshMessage)) {
                        return false;
                    }
                    ProductRefreshMessage productRefreshMessage = (ProductRefreshMessage) message;
                    String str4 = null;
                    if (productRefreshMessage.e == 3) {
                        C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
                        C2335311GMs c2335311GMs = productRefreshMessage.a;
                        String str5 = "NoValue";
                        if (c2335311GMs == null || (str2 = c2335311GMs.LIZ) == null) {
                            str2 = "NoValue";
                        }
                        c622230OLy.LIZJ("message_id", str2);
                        ECV2HotAtmosphere eCV2HotAtmosphere = productRefreshMessage.h;
                        if (eCV2HotAtmosphere == null || (str3 = eCV2HotAtmosphere.num) == null) {
                            str3 = "NoValue";
                        }
                        c622230OLy.LIZJ("hot_sale_num", str3);
                        ECV2HotAtmosphere eCV2HotAtmosphere2 = productRefreshMessage.h;
                        if (eCV2HotAtmosphere2 != null && (typeStr = eCV2HotAtmosphere2.getTypeStr()) != null) {
                            str5 = typeStr;
                        }
                        c622230OLy.LIZJ("hot_sale_type", str5);
                        c622230OLy.LIZIZ(productRefreshMessage.b, "promotion_id");
                        c622230OLy.LIZJ("use_new_message", ProfileManager.VERSION);
                        c622230OLy.LIZJ("handled", "0");
                        c622230OLy.LJII(null);
                    }
                    if ((EComABUtils.useNewProductRefreshMessage() == 1 && ((i = productRefreshMessage.e) == 1 || i == 2 || i == 4 || i == 5)) || (EComABUtils.useNewProductRefreshMessageAtmosphere() && productRefreshMessage.e == 3)) {
                        long j = productRefreshMessage.b;
                        int i2 = productRefreshMessage.e;
                        C2335311GMs c2335311GMs2 = productRefreshMessage.a;
                        if (c2335311GMs2 != null) {
                            str = c2335311GMs2.LJ;
                        } else {
                            str = null;
                        }
                        String strValueOf = String.valueOf(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(j);
                        sb.append('_');
                        sb.append(i2);
                        sb.append('_');
                        sb.append(strValueOf);
                        String strRelease = StringBuilderCache.release(sb);
                        long j2 = productRefreshMessage.k;
                        Long l = this.LJ.get(strRelease);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (j2 > jLongValue) {
                            this.LJ.put(strRelease, Long.valueOf(productRefreshMessage.k));
                            C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, productRefreshMessage);
                            if (c0ov4 != null) {
                                c0ov4.LIZ(productRefreshMessage);
                            }
                            C0OUY c0ouy = (C0OUY) LIZJ(C0OUY.class, productRefreshMessage);
                            if (c0ouy != null) {
                                c0ouy.LIZ(productRefreshMessage);
                            }
                            InterfaceC624410OUi interfaceC624410OUi = (InterfaceC624410OUi) LIZJ(InterfaceC624410OUi.class, productRefreshMessage);
                            if (interfaceC624410OUi != null) {
                                interfaceC624410OUi.LIZ(productRefreshMessage);
                            }
                            C0OUZ c0ouz = (C0OUZ) LIZJ(C0OUZ.class, productRefreshMessage);
                            if (c0ouz != null) {
                                c0ouz.LIZ(productRefreshMessage);
                            }
                            if (ECLiveABUtils.INSTANCE.getECOM_DETAIL_SHOW_HOT_ATMOSPHERE().booleanValue() && i2 == 3 && (interfaceC624380OUf = (InterfaceC624380OUf) LIZJ(InterfaceC624380OUf.class, productRefreshMessage)) != null) {
                                C2335311GMs c2335311GMs3 = productRefreshMessage.a;
                                if (c2335311GMs3 != null) {
                                    str4 = c2335311GMs3.LJ;
                                }
                                List<InterfaceC624400OUh> listLIZ = interfaceC624380OUf.LIZ(str4);
                                if (listLIZ != null) {
                                    Iterator<T> it = listLIZ.iterator();
                                    while (it.hasNext()) {
                                        ((InterfaceC624400OUh) it.next()).LIZ(productRefreshMessage.h, String.valueOf(j));
                                    }
                                }
                            }
                        }
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.1Glh
                @Override // X.C0OYK
                public final boolean LJ() {
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof C2575209wJ)) {
                        return false;
                    }
                    LivePromotionListStreamOptConfig ec_live_list_stream_opt = ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_STREAM_OPT();
                    if (ec_live_list_stream_opt != null && ec_live_list_stream_opt.getEnableListRefreshMsgOpt() == 1) {
                        InterfaceC2346371GmG interfaceC2346371GmG = (InterfaceC2346371GmG) LIZJ(InterfaceC2346371GmG.class, message);
                        if (interfaceC2346371GmG != null) {
                            interfaceC2346371GmG.LJIIJJI((C2575209wJ) message);
                        }
                    } else {
                        C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, message);
                        if (c0ov4 != null) {
                            c0ov4.LJIIL((C2575209wJ) message);
                            return true;
                        }
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.1Glg
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof CategoryRefreshMessage)) {
                        return false;
                    }
                    LivePromotionListStreamOptConfig ec_live_list_stream_opt = ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_STREAM_OPT();
                    if (ec_live_list_stream_opt != null && ec_live_list_stream_opt.getEnableCategoryMsgOpt() == 1) {
                        InterfaceC2346371GmG interfaceC2346371GmG = (InterfaceC2346371GmG) LIZJ(InterfaceC2346371GmG.class, message);
                        if (interfaceC2346371GmG != null) {
                            interfaceC2346371GmG.LJI((CategoryRefreshMessage) message);
                        }
                    } else {
                        C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, message);
                        if (c0ov4 != null) {
                            c0ov4.LJIIIZ((CategoryRefreshMessage) message);
                            return true;
                        }
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.1Gk1
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveMarketingMessage)) {
                        return false;
                    }
                    LiveMarketingMessage liveMarketingMessage = (LiveMarketingMessage) message;
                    if (liveMarketingMessage.i == null) {
                        return false;
                    }
                    InterfaceC2344971Gk0 interfaceC2344971Gk0LJJLIIIJJIZ = ControllerCenter.LJIIIIZZ(null, null).LJJLIIIJJIZ();
                    if (interfaceC2344971Gk0LJJLIIIJJIZ != null) {
                        interfaceC2344971Gk0LJJLIIIJJIZ.LJIIIZ(liveMarketingMessage.i);
                        return true;
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0A3D
                public C0OWP LJ;

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    String str;
                    C0OWP c0owp;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveInteractionMessage)) {
                        return false;
                    }
                    LiveInteractionMessage liveInteractionMessage = (LiveInteractionMessage) message;
                    if (liveInteractionMessage.b != 0) {
                        return false;
                    }
                    ECV2BarrageBuyInfo eCV2BarrageBuyInfo = liveInteractionMessage.c;
                    if (eCV2BarrageBuyInfo != null && (str = eCV2BarrageBuyInfo.nickName) != null && !StringsKt__StringsKt.isBlank(str) && (c0owp = this.LJ) != null) {
                        c0owp.jetDanmaku(eCV2BarrageBuyInfo.nickName, eCV2BarrageBuyInfo.purchaseCnt, eCV2BarrageBuyInfo.icon, eCV2BarrageBuyInfo.text);
                    }
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJ = (C0OWP) LIZJ(C0OWP.class, null);
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0A3o
                public C0OWP LJ;

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    long j;
                    String str;
                    int i;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveMarketingMessage)) {
                        return false;
                    }
                    LiveMarketingMessage liveMarketingMessage = (LiveMarketingMessage) message;
                    int i2 = liveMarketingMessage.b;
                    if (i2 == 2 || i2 == 1 || i2 == 3) {
                        ECV2CouponInfo eCV2CouponInfo = liveMarketingMessage.h;
                        C0OWP c0owp = this.LJ;
                        if (c0owp != null) {
                            long j2 = 0;
                            if (eCV2CouponInfo != null) {
                                j = eCV2CouponInfo.serverTime;
                                str = eCV2CouponInfo.activity;
                                i = eCV2CouponInfo.couponType;
                                j2 = eCV2CouponInfo.metaId;
                            } else {
                                j = 0;
                                str = null;
                                i = 0;
                            }
                            c0owp.onCouponMessage(i2, j, str, i, j2);
                        }
                    }
                    return false;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJ = (C0OWP) LIZJ(C0OWP.class, null);
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OUd
                public final RealRoomController LJ;
                public EntryController LJFF;
                public C0OUN LJI;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
                @Override // X.C0OYK
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZLLL(X.C0OTH r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "message"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        boolean r0 = r6 instanceof com.bytedance.android.livesdk.livecommerce.model.LivePopMessage
                        r4 = 0
                        if (r0 != 0) goto Lb
                        return r4
                    Lb:
                        com.bytedance.android.livesdk.livecommerce.model.LivePopMessage r6 = (com.bytedance.android.livesdk.livecommerce.model.LivePopMessage) r6
                        int r0 = r6.b
                        r3 = 1
                        java.lang.String r2 = "explainCardController"
                        r1 = 0
                        if (r0 != 0) goto L36
                        int r0 = r6.c
                        if (r0 != 0) goto L36
                        com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController r0 = r5.LJFF
                        if (r0 != 0) goto L23
                        java.lang.String r0 = "entryController"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r0 = r1
                    L23:
                        boolean r0 = r0.LJLJI()
                        if (r0 == 0) goto L36
                        X.0OUN r0 = r5.LJI
                        if (r0 != 0) goto L34
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    L30:
                        r1.LJJJJLL(r3)
                    L33:
                        return r4
                    L34:
                        r1 = r0
                        goto L30
                    L36:
                        int r0 = r6.b
                        if (r0 != r3) goto L33
                        int r0 = r6.c
                        if (r0 != 0) goto L33
                        X.0OUN r0 = r5.LJI
                        if (r0 != 0) goto L49
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    L45:
                        r1.LJJJJLL(r4)
                        return r4
                    L49:
                        r1 = r0
                        goto L45
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C624360OUd.LIZLLL(X.0OTH):boolean");
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    EntryController entryControllerLJ;
                    C0OUN c0ounLJFF;
                    ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
                    if (eCLiveABUtils.getENABLE_CONTROLLER_OPT() || this.LJ.LJJJJIZL()) {
                        entryControllerLJ = this.LJ.LJJIIJZLJL();
                    } else {
                        boolean z3 = EntryController.T1;
                        entryControllerLJ = ControllerCenter.LJ(str, this.LJ.LJJJI());
                    }
                    this.LJFF = entryControllerLJ;
                    if (eCLiveABUtils.getENABLE_CONTROLLER_OPT() || this.LJ.LJJJJIZL()) {
                        c0ounLJFF = this.LJ.LJJIIZ();
                    } else {
                        c0ounLJFF = ControllerCenter.LJFF(str, this.LJ.LJJJI());
                    }
                    this.LJI = c0ounLJFF;
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OVL
                public final RealRoomController LJ;
                public EntryController LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    LivePopMessage livePopMessage;
                    boolean z2;
                    boolean z3;
                    boolean z4;
                    LiveCommonMessage liveCommonMessage;
                    LivePopMessage livePopMessage2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    boolean z5 = message instanceof LivePopMessage;
                    EntryController entryController = null;
                    if (z5) {
                        livePopMessage = (LivePopMessage) message;
                    } else {
                        livePopMessage = null;
                    }
                    if (livePopMessage != null && livePopMessage.b == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z5 && (livePopMessage2 = (LivePopMessage) message) != null && livePopMessage2.b == 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((message instanceof LiveCommonMessage) && (liveCommonMessage = (LiveCommonMessage) message) != null && liveCommonMessage.b == 1) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    EntryController entryController2 = this.LJFF;
                    if (entryController2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("entryController");
                    } else {
                        entryController = entryController2;
                    }
                    if (!entryController.LJLJI()) {
                        if (z2 || z3 || z4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    EntryController entryControllerLJ;
                    if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || this.LJ.LJJJJIZL()) {
                        entryControllerLJ = this.LJ.LJJIIJZLJL();
                    } else {
                        boolean z3 = EntryController.T1;
                        entryControllerLJ = ControllerCenter.LJ(str, this.LJ.LJJJI());
                    }
                    this.LJFF = entryControllerLJ;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OT9
                public boolean LJ;
                public C623400OQl LJFF;

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LivePopMessage)) {
                        return false;
                    }
                    LivePopMessage livePopMessage = (LivePopMessage) message;
                    if (livePopMessage.b == 2 && !this.LJ) {
                        if (ECLiveABUtils.INSTANCE.getEC_LIVE_USE_NEW_FLASH_DIALOG().booleanValue()) {
                            return true;
                        }
                        final C623400OQl c623400OQl = this.LJFF;
                        if (c623400OQl != null) {
                            C625210OXk c625210OXkLIZ = C2335321GMt.LIZ(livePopMessage.a);
                            c623400OQl.LJI = c625210OXkLIZ;
                            if (c625210OXkLIZ != null) {
                                c625210OXkLIZ.LIZIZ("pop_up");
                            }
                            String str = c623400OQl.LJ;
                            String str2 = c623400OQl.LJFF;
                            final String str3 = c623400OQl.LIZJ;
                            String str4 = c623400OQl.LIZLLL;
                            if (c623400OQl.LIZ && c623400OQl.LIZIZ != null && TextUtils.equals(str3, str3)) {
                                CoreRequests.LJFF(str, str2, str3, str4, "live_bubble", ProfileManager.VERSION, new InterfaceC1902420zUr<ECPromotion>() { // from class: X.0OQi
                                    public final /* synthetic */ int LIZIZ = 1;
                                    public final /* synthetic */ int LIZJ = 1;

                                    @Override // X.InterfaceC1902420zUr
                                    public final void onError(Throwable th) {
                                    }

                                    @Override // X.InterfaceC1902420zUr
                                    public final void onSuccess(ECPromotion eCPromotion) throws JSONException {
                                        C623390OQk c623390OQk;
                                        String strValueOf;
                                        String str5;
                                        Dialog dialog;
                                        ECPromotion eCPromotion2 = eCPromotion;
                                        if (TextUtils.equals(str3, c623400OQl.LIZJ)) {
                                            C623400OQl c623400OQl2 = c623400OQl;
                                            int i = this.LIZIZ;
                                            int i2 = this.LIZJ;
                                            if (c623400OQl2.LIZ && (c623390OQk = c623400OQl2.LIZIZ) != null && i == 1 && i2 == 1) {
                                                C625210OXk c625210OXk = c623400OQl2.LJI;
                                                if (eCPromotion2 != null && C0OV6.LJJIJIL().LJJIJL() != null) {
                                                    if (i2 == 1) {
                                                        c623390OQk.LJ = c625210OXk;
                                                        Context contextLJJIJL = C0OV6.LJJIJIL().LJJIJL();
                                                        ECUIPromotion eCUIPromotionLIZLLL = C0OP7.LIZLLL(eCPromotion2);
                                                        if (eCUIPromotionLIZLLL != null && contextLJJIJL != null) {
                                                            WeakReference<Dialog> weakReference = c623390OQk.LIZ;
                                                            if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                                                                dialog.dismiss();
                                                            }
                                                            ECFlashPromotionDialog eCFlashPromotionDialog = new ECFlashPromotionDialog(contextLJJIJL);
                                                            eCFlashPromotionDialog.setData(eCUIPromotionLIZLLL);
                                                            eCFlashPromotionDialog.setGoBuyListener(new C623410OQm(c623390OQk, contextLJJIJL, eCUIPromotionLIZLLL, eCFlashPromotionDialog, c623400OQl2));
                                                            eCFlashPromotionDialog.setCloseListener(new C623430OQo(c623390OQk, eCUIPromotionLIZLLL, c623400OQl2));
                                                            C625210OXk c625210OXk2 = c623390OQk.LJ;
                                                            if (c625210OXk2 != null) {
                                                                c625210OXk2.LIZ();
                                                            }
                                                            boolean zLJJJLZIJ = c623390OQk.LJFF.LJJJLZIJ();
                                                            int iLJJJJLI = c623390OQk.LJFF.LJJJJLI();
                                                            Map<String, String> mapLJJJJLL = c623390OQk.LJFF.LJJJJLL();
                                                            C623350OQg c623350OQg = new C623350OQg(c623390OQk.LIZJ, c623390OQk.LIZIZ, C622130OLo.LIZLLL(Integer.valueOf(eCUIPromotionLIZLLL.getFlashType())), null);
                                                            c623350OQg.LJIIL(mapLJJJJLL);
                                                            c623350OQg.LJIILIIL(eCUIPromotionLIZLLL.getPromotionId(), eCUIPromotionLIZLLL.getEventItemType(), eCUIPromotionLIZLLL.getProductId(), eCUIPromotionLIZLLL.getEventParams(), null);
                                                            c623350OQg.LIZLLL("label_name", eCUIPromotionLIZLLL.getTrackLabelName());
                                                            c623350OQg.LIZLLL("base_verified_category", eCUIPromotionLIZLLL.getBaseVerifiedCategory());
                                                            c623350OQg.LJIILJJIL(zLJJJLZIJ);
                                                            Lazy<C0OTT> lazy = LiveEventCenter.LIZIZ;
                                                            C0OOI.LIZ().sendEvent("product_show", new C0OT7(c623390OQk.LIZIZ, c623390OQk.LJFF.LJJIIZI(), eCUIPromotionLIZLLL, 3));
                                                            C0OM7 c0om7 = new C0OM7(iLJJJJLI, null);
                                                            c0om7.LJIIJJI(mapLJJJJLL);
                                                            c0om7.LJIIL(eCUIPromotionLIZLLL.getEventParams());
                                                            c0om7.LIZLLL("anchor_id", c623390OQk.LIZJ);
                                                            c0om7.LIZLLL("room_id", c623390OQk.LIZIZ);
                                                            c0om7.LIZLLL("commodity_id", eCUIPromotionLIZLLL.getPromotionId());
                                                            c0om7.LIZLLL("product_id", eCUIPromotionLIZLLL.getProductId());
                                                            c0om7.LIZLLL("commodity_type", eCUIPromotionLIZLLL.getEventItemType());
                                                            long j = c623390OQk.LIZLLL;
                                                            if (j > 0) {
                                                                strValueOf = String.valueOf(SystemClock.elapsedRealtime() - j);
                                                            } else {
                                                                strValueOf = "0";
                                                            }
                                                            c0om7.LIZLLL("duration", strValueOf);
                                                            c0om7.LIZLLL("ecom_entrance_form", C622130OLo.LIZLLL(Integer.valueOf(eCUIPromotionLIZLLL.getFlashType())));
                                                            c0om7.LIZLLL("product_label", eCUIPromotionLIZLLL.getEventLabel());
                                                            if (eCUIPromotionLIZLLL.isCampaign) {
                                                                str5 = "seckill";
                                                            } else {
                                                                str5 = "nonactivity";
                                                            }
                                                            c0om7.LIZLLL("product_activity_type", str5);
                                                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                                                            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c29961.d60805", Boolean.FALSE);
                                                            btmItemBuilder.withView(eCFlashPromotionDialog.getDialogView());
                                                            String strObtainEventBtmParams = btmSDK.obtainEventBtmParams(btmItemBuilder.build());
                                                            if (strObtainEventBtmParams != null) {
                                                                c0om7.LIZLLL("btm_id", strObtainEventBtmParams);
                                                            }
                                                            String screenOrientation = C622130OLo.LJIILJJIL(c623390OQk.LIZIZ, c623390OQk.LJFF.LJJIIZI());
                                                            Intrinsics.checkNotNullParameter(screenOrientation, "screenOrientation");
                                                            c0om7.LIZLLL("screen_type", screenOrientation);
                                                            if (eCFlashPromotionDialog.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(eCFlashPromotionDialog.getWindow()) != null) {
                                                                c623350OQg.LJIIJ(btmSDK.getPageId(PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(eCFlashPromotionDialog.getWindow()))));
                                                                c0om7.LJIIJ(btmSDK.getPageId(PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(eCFlashPromotionDialog.getWindow()))));
                                                            }
                                                            eCFlashPromotionDialog.bindNewBst(eCUIPromotionLIZLLL, c0om7.LIZJ.LIZ);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCFlashPromotionDialog);
                                                            c623350OQg.LJIIIIZZ("c29961.d60805", btmSDK.getPageId(PageFinder.via(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(eCFlashPromotionDialog.getWindow()))));
                                                            WeakReference<Dialog> weakReference2 = c623390OQk.LIZ;
                                                            if (weakReference2 != null) {
                                                                weakReference2.clear();
                                                            }
                                                            c623390OQk.LIZ = new WeakReference<>(eCFlashPromotionDialog);
                                                        }
                                                    }
                                                    if (c623390OQk.LJII == null) {
                                                        final AObjectS305S0100000_14 aObjectS305S0100000_14 = new AObjectS305S0100000_14(c623390OQk, 2);
                                                        C0OS1 c0os1 = C0OS0.LIZ;
                                                        c623390OQk.LJII = C0OS0.LIZ(new C624810OVw(), new IDispatcherListener() { // from class: X.0OHb
                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LIZLLL() {
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LJFF() {
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LJIIJ() {
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void afterOpenPromotionDetail() {
                                                                IDispatcherListener.DefaultImpls.afterOpenPromotionDetail(this);
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void beforeOpenLandscapeLotteryPanel() {
                                                                IDispatcherListener.DefaultImpls.beforeOpenLandscapeLotteryPanel(this);
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void checkSkuError(ECUIPromotion eCUIPromotion) {
                                                                IDispatcherListener.DefaultImpls.checkSkuError(this, eCUIPromotion);
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final boolean LJ(String schema) {
                                                                Intrinsics.checkNotNullParameter(schema, "schema");
                                                                return false;
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LIZ(PromotionParams promotionParams, String str6) {
                                                                IDispatcherListener.DefaultImpls.LIZ(str6, promotionParams);
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LIZJ(Context context, BtmModel btmModel) {
                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LJIIIIZZ(Context context, BtmModel btmModel) {
                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final boolean LJIIIZ(String clickArea, BtmModel btmModel) {
                                                                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                                                                return false;
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final Map<String, String> appendClickProductEventParams(String str6, Map<String, String> map) {
                                                                return IDispatcherListener.DefaultImpls.appendClickProductEventParams(this, str6, map);
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LIZIZ(PromotionParams promotionParams, String clickArea) {
                                                                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                                                                Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final boolean LJII(Context context, BtmModel btmModel, boolean z2) {
                                                                Intrinsics.checkNotNullParameter(context, "context");
                                                                return false;
                                                            }

                                                            @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
                                                            public final void LJI(String clickArea, C0OP6 promotion, BtmItemBuilder btmItemBuilder2) {
                                                                Intrinsics.checkNotNullParameter(clickArea, "clickArea");
                                                                Intrinsics.checkNotNullParameter(promotion, "promotion");
                                                                aObjectS305S0100000_14.invoke(promotion);
                                                            }
                                                        }, DefaultPromotionSimpleSku.INSTANCE);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJ = z2;
                    this.LJFF = (C623400OQl) LIZJ(C623400OQl.class, null);
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OTc
                public final RealRoomController LJ;
                public boolean LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) throws JSONException {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof C2574909wG)) {
                        return false;
                    }
                    if (!ECLiveABUtils.INSTANCE.getEC_LIVE_USE_NEW_FLASH_DIALOG().booleanValue()) {
                        ECLogService.INSTANCE.tag("LiveTargetFlashMsgInterceptor").i("ec_live_use_new_flash_dialog is false");
                        return false;
                    }
                    if (this.LJFF) {
                        return false;
                    }
                    Context contextLJJIJL = this.LJ.LJJII().LJJIJL();
                    LiveRoomParams liveRoomParamsLJJJIL = this.LJ.LJJII().LJJJIL();
                    if (contextLJJIJL != null && liveRoomParamsLJJJIL != null) {
                        C2574909wG c2574909wG = (C2574909wG) message;
                        String str = c2574909wG.b;
                        if (str == null) {
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveTargetFlashMsgInterceptor");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId: ");
                            sb.append(this.LIZJ);
                            sb.append(" roomUniqueKey: ");
                            sb.append(this.LIZLLL);
                            sb.append(" promotionId: ");
                            sb.append(c2574909wG.d);
                            sb.append(" create_time: ");
                            sb.append(c2574909wG.c);
                            sb.append(" schema is null");
                            ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                            return false;
                        }
                        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
                        urlBuilderV2.addOrReplaceParam("room_id", liveRoomParamsLJJJIL.getRoomId());
                        urlBuilderV2.addOrReplaceParam("author_id", liveRoomParamsLJJJIL.getAuthorId());
                        urlBuilderV2.addOrReplaceParam("room_unique_key", liveRoomParamsLJJJIL.getRoomUniqueKey());
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        urlBuilderV2.addOrReplaceParam("remained_view_id", string);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("remained_view_id", string);
                        ECLiveHybridUtil.enqueueEvent("ec.live.targetFlashCloseOtherDialogs", jSONObject);
                        String strBuild = urlBuilderV2.build();
                        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("LiveTargetFlashMsgInterceptor");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("open schema: ");
                        sb2.append(strBuild);
                        eCLoggerTag2.i(StringBuilderCache.release(sb2));
                        TransmitHandler transmitHandler = C0OP7.LIZ;
                        C625110OXa.LIZIZ(contextLJJIJL, strBuild);
                        return false;
                    }
                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("LiveTargetFlashMsgInterceptor");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("liveRoomParams: ");
                    sb3.append(liveRoomParamsLJJJIL);
                    sb3.append(" or context: ");
                    sb3.append(contextLJJIJL);
                    sb3.append(" is null roomId: ");
                    sb3.append(this.LIZJ);
                    sb3.append(" roomUniqueKey: ");
                    sb3.append(this.LIZLLL);
                    ILogger.DefaultImpls.w$default(eCLoggerTag3, StringBuilderCache.release(sb3), null, 2, null);
                    return false;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJFF = z2;
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OUO
                public final RealRoomController LJ;
                public InterfaceC624370OUe LJFF;

                @Override // X.C0OYK
                public final boolean LJ() {
                    return true;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    String strRoomId;
                    String strLIZ;
                    C0OUN c0ounLJFF;
                    String strRoomId2;
                    String strLIZ2;
                    C0OUN c0ounLJFF2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LivePopMessage)) {
                        return false;
                    }
                    C0OUY c0ouy = (C0OUY) LIZJ(C0OUY.class, message);
                    InterfaceC624370OUe interfaceC624370OUe = this.LJFF;
                    if (interfaceC624370OUe != null && !interfaceC624370OUe.isAnchor()) {
                        C0OUZ c0ouz = (C0OUZ) LIZJ(C0OUZ.class, message);
                        if (c0ouz != null) {
                            c0ouz.LIZJ((LivePopMessage) message);
                        }
                        LivePopMessage livePopMessage = (LivePopMessage) message;
                        int i = livePopMessage.b;
                        String string = null;
                        if (i != 0) {
                            if (i == 1) {
                                if (c0ouy != null) {
                                    c0ouy.LJFF(C0OTJ.LIZ(livePopMessage));
                                }
                                if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                                    c0ounLJFF2 = this.LJ.LJJIIZ();
                                } else {
                                    InterfaceC624370OUe interfaceC624370OUe2 = this.LJFF;
                                    if (interfaceC624370OUe2 != null) {
                                        strRoomId2 = interfaceC624370OUe2.roomId();
                                    } else {
                                        strRoomId2 = null;
                                    }
                                    InterfaceC624370OUe interfaceC624370OUe3 = this.LJFF;
                                    if (interfaceC624370OUe3 != null) {
                                        strLIZ2 = interfaceC624370OUe3.LIZ();
                                    } else {
                                        strLIZ2 = null;
                                    }
                                    c0ounLJFF2 = ControllerCenter.LJFF(strRoomId2, strLIZ2);
                                }
                                String strValueOf = String.valueOf(livePopMessage.d);
                                ECV2PopMsgProductInfo eCV2PopMsgProductInfo = livePopMessage.f;
                                if (eCV2PopMsgProductInfo != null) {
                                    string = Long.valueOf(eCV2PopMsgProductInfo.productId).toString();
                                }
                                c0ounLJFF2.LJJJJLI(new com.bytedance.android.ec.common.api.PromotionParams(strValueOf, string, true));
                            }
                        } else {
                            if (c0ouy != null) {
                                c0ouy.LJ(C0OTJ.LIZ(livePopMessage));
                            }
                            if (this.LJ.LJJJJIZL()) {
                                c0ounLJFF = this.LJ.LJJIIZ();
                            } else {
                                InterfaceC624370OUe interfaceC624370OUe4 = this.LJFF;
                                if (interfaceC624370OUe4 != null) {
                                    strRoomId = interfaceC624370OUe4.roomId();
                                } else {
                                    strRoomId = null;
                                }
                                InterfaceC624370OUe interfaceC624370OUe5 = this.LJFF;
                                if (interfaceC624370OUe5 != null) {
                                    strLIZ = interfaceC624370OUe5.LIZ();
                                } else {
                                    strLIZ = null;
                                }
                                c0ounLJFF = ControllerCenter.LJFF(strRoomId, strLIZ);
                            }
                            String strValueOf2 = String.valueOf(livePopMessage.d);
                            ECV2PopMsgProductInfo eCV2PopMsgProductInfo2 = livePopMessage.f;
                            if (eCV2PopMsgProductInfo2 != null) {
                                string = Long.valueOf(eCV2PopMsgProductInfo2.productId).toString();
                            }
                            c0ounLJFF.LJJJJLI(new com.bytedance.android.ec.common.api.PromotionParams(strValueOf2, string, false));
                            return false;
                        }
                    }
                    return false;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    C624550OUw liveRoomInfo;
                    InterfaceC625350OXy interfaceC625350OXy = this.LIZIZ;
                    if (interfaceC625350OXy != null) {
                        liveRoomInfo = interfaceC625350OXy.getLiveRoomInfo();
                    } else {
                        liveRoomInfo = null;
                    }
                    this.LJFF = liveRoomInfo;
                }
            });
            arrayList.add(new C19887812kr());
            arrayList.add(new C0OYK() { // from class: X.0OUb
                @Override // X.C0OYK
                public final boolean LJ() {
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    int i;
                    String str;
                    String str2;
                    String typeStr;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof ProductUpdateMessage)) {
                        return false;
                    }
                    ProductUpdateMessage productUpdateMessage = (ProductUpdateMessage) message;
                    if (productUpdateMessage.c == 9) {
                        C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
                        C2335311GMs c2335311GMs = productUpdateMessage.a;
                        String str3 = "NoValue";
                        if (c2335311GMs == null || (str = c2335311GMs.LIZ) == null) {
                            str = "NoValue";
                        }
                        c622230OLy.LIZJ("message_id", str);
                        ECV2HotAtmosphere eCV2HotAtmosphere = productUpdateMessage.f6825m;
                        if (eCV2HotAtmosphere == null || (str2 = eCV2HotAtmosphere.num) == null) {
                            str2 = "NoValue";
                        }
                        c622230OLy.LIZJ("hot_sale_num", str2);
                        ECV2HotAtmosphere eCV2HotAtmosphere2 = productUpdateMessage.f6825m;
                        if (eCV2HotAtmosphere2 != null && (typeStr = eCV2HotAtmosphere2.getTypeStr()) != null) {
                            str3 = typeStr;
                        }
                        c622230OLy.LIZJ("hot_sale_type", str3);
                        c622230OLy.LIZJ("product_id", String.valueOf(productUpdateMessage.b));
                        c622230OLy.LIZJ("use_new_message", "0");
                        c622230OLy.LIZJ("handled", "0");
                        c622230OLy.LJII(null);
                    }
                    if ((EComABUtils.useNewProductRefreshMessage() != 1 || ((i = productUpdateMessage.c) != 1 && i != 3 && i != 6 && i != 11 && i != 12)) && (!EComABUtils.useNewProductRefreshMessageAtmosphere() || productUpdateMessage.c != 9)) {
                        C0OUY c0ouy = (C0OUY) LIZJ(C0OUY.class, productUpdateMessage);
                        if (c0ouy != null) {
                            c0ouy.LIZJ(productUpdateMessage);
                        }
                        C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, productUpdateMessage);
                        if (c0ov4 != null) {
                            c0ov4.LIZJ(productUpdateMessage);
                        }
                    }
                    boolean z2 = LynxAnchorPromotionListUtils.LIZ;
                    try {
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), productUpdateMessage);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                        ECLiveHybridUtil.enqueueEvent("ecom.anchor.productUpdateMessage", jSONObjectAnyToJSONObject);
                        return true;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.lyn35", "senpro5ume", "org/json/JSONException", ProfileManager.VERSION);
                        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom.anchor.productUpdateMessage"), String.valueOf(e.getMessage()), null, 2, null);
                        ECExceptionMonitor.ensureNotReachHere(String.valueOf(e.getMessage()));
                        return true;
                    }
                }
            });
            arrayList.add(new UpdatePopPromotionInterceptor());
            arrayList.add(new C0OYK(controller) { // from class: X.0OV2
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                }

                /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
                
                    if (r1 == 5) goto L11;
                 */
                @Override // X.C0OYK
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZLLL(X.C0OTH r11) {
                    /*
                        r10 = this;
                        java.lang.String r0 = "message"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        boolean r0 = r11 instanceof com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage
                        r9 = 0
                        if (r0 != 0) goto Lb
                        return r9
                    Lb:
                        android.content.Context r8 = X.C625110OXa.LIZ()
                        r6 = r11
                        com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage r6 = (com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage) r6
                        int r1 = r6.b
                        r0 = 6
                        r7 = 1
                        if (r1 == r0) goto L46
                        r0 = 4
                        if (r1 == r0) goto L46
                        r0 = 5
                        if (r1 != r0) goto L5d
                    L1e:
                        java.lang.Class<X.0OV4> r0 = X.C0OV4.class
                        java.lang.Object r0 = r10.LIZJ(r0, r6)
                        X.0OV4 r0 = (X.C0OV4) r0
                        if (r0 == 0) goto L2b
                        r0.LIZIZ(r6)
                    L2b:
                        java.lang.Class<X.0OUY> r0 = X.C0OUY.class
                        java.lang.Object r0 = r10.LIZJ(r0, r6)
                        X.0OUY r0 = (X.C0OUY) r0
                        if (r0 == 0) goto L38
                        r0.LIZIZ(r6)
                    L38:
                        java.lang.Class<X.0OUZ> r0 = X.C0OUZ.class
                        java.lang.Object r0 = r10.LIZJ(r0, r6)
                        X.0OUZ r0 = (X.C0OUZ) r0
                        if (r0 == 0) goto L45
                        r0.LIZIZ(r6)
                    L45:
                        return r7
                    L46:
                        X.1GMs r0 = r11.a
                        if (r0 == 0) goto L5a
                        long r4 = r0.LIZJ
                    L4c:
                        java.lang.String r3 = "ec_update_auction_timestamp"
                        long r1 = X.C0OV3.LIZ(r8, r3)
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 > 0) goto L5d
                        X.C0OV3.LIZJ(r4, r8, r3)
                        goto L1e
                    L5a:
                        r4 = 0
                        goto L4c
                    L5d:
                        return r9
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0OV2.LIZLLL(X.0OTH):boolean");
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OUc
                public final RealRoomController LJ;
                public ExtraController LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
                
                    if (1 != 0) goto L33;
                 */
                /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
                @Override // X.C0OYK
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LIZLLL(X.C0OTH r10) throws org.json.JSONException {
                    /*
                        r9 = this;
                        java.lang.String r0 = "message"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        boolean r0 = r10 instanceof com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage
                        r4 = 0
                        if (r0 != 0) goto Lb
                        return r4
                    Lb:
                        com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage r10 = (com.bytedance.android.livesdk.livecommerce.model.LiveMarketingMessage) r10
                        int r0 = r10.b
                        r8 = 1
                        switch(r0) {
                            case 10: goto L14;
                            case 11: goto L14;
                            case 12: goto L18;
                            default: goto L13;
                        }
                    L13:
                        return r4
                    L14:
                        r1 = 1
                        if (r1 == 0) goto L13
                        goto L91
                    L18:
                        com.bytedance.android.livesdk.livecommerce.model.ECV2WinLotteryInfo r6 = r10.f
                        if (r6 == 0) goto L90
                        android.content.Context r5 = r9.LIZIZ()
                        if (r5 == 0) goto L90
                        org.json.JSONObject r3 = com.bytedance.fastgjson.FastJSONObject.anyToJSONObject(r6)     // Catch: java.lang.Exception -> L27
                        goto L3b
                    L27:
                        r7 = move-exception
                        java.lang.String r3 = "java/lang/Exception"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.a.li.liv.mes12.int2.upd22"
                        java.lang.String r0 = "prwin1lot1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r3, r2)
                        com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r7)
                        org.json.JSONObject r3 = new org.json.JSONObject
                        r3.<init>()
                    L3b:
                        int r1 = r6.lotteryType
                        r0 = 2
                        if (r1 != r0) goto Lb0
                        java.lang.String r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getSettingScarceLotteryResultUrl()
                    L44:
                        android.net.Uri r0 = android.net.Uri.parse(r0)
                        android.net.Uri$Builder r2 = r0.buildUpon()
                        org.json.JSONObject r1 = new org.json.JSONObject
                        r1.<init>()
                        java.lang.String r0 = "ecom_live_lynx_data"
                        r1.put(r0, r3)
                        java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
                        java.lang.String r0 = "mega_object"
                        android.net.Uri$Builder r0 = r2.appendQueryParameter(r0, r1)
                        android.net.Uri r0 = r0.build()
                        java.lang.String r3 = r0.toString()
                        java.lang.String r0 = "toString(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                        com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController r0 = r9.LJFF
                        r2 = 0
                        java.lang.String r1 = "extraController"
                        if (r0 != 0) goto L78
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                        r0 = r2
                    L78:
                        boolean r0 = r0.LJJJ()
                        if (r0 == 0) goto L9f
                        com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController r0 = r9.LJFF
                        if (r0 != 0) goto L86
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                        r0 = r2
                    L86:
                        boolean r0 = r0.LJJJIL()
                        if (r0 != 0) goto L9f
                        r0 = 0
                        com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.LIZLLL(r5, r3, r0, r4, r4)
                    L90:
                        r1 = 0
                    L91:
                        java.lang.Class<X.0OV4> r0 = X.C0OV4.class
                        java.lang.Object r0 = r9.LIZJ(r0, r10)
                        X.0OV4 r0 = (X.C0OV4) r0
                        if (r0 == 0) goto L9e
                        r0.LJIIJ(r10, r1)
                    L9e:
                        return r8
                    L9f:
                        boolean r0 = r6.isWin
                        if (r0 == 0) goto L90
                        com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController r0 = r9.LJFF
                        if (r0 != 0) goto Lae
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    Laa:
                        r2.LJJJJZ(r3)
                        goto L90
                    Lae:
                        r2 = r0
                        goto Laa
                    Lb0:
                        java.lang.String r0 = com.bytedance.android.livesdk.livecommerce.utils.EComABUtils.getSettingLotteryResultUrl()
                        goto L44
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C624350OUc.LIZLLL(X.0OTH):boolean");
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    ExtraController extraControllerLJI;
                    if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || this.LJ.LJJJJIZL()) {
                        extraControllerLJI = this.LJ.LJJIIZI();
                    } else {
                        Lazy<HashSet<String>> lazy = ExtraController.f6860m;
                        extraControllerLJI = ControllerCenter.LJI(str, this.LJ.LJJJI());
                    }
                    this.LJFF = extraControllerLJI;
                }
            });
            arrayList.add(new C0OYK(controller) { // from class: X.0OVK
                public final RealRoomController LJ;
                public C0OV6 LJFF;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(true);
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    this.LJ = controller;
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    ECV2RoomTagOfflineInfo eCV2RoomTagOfflineInfo;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveCommonMessage)) {
                        return false;
                    }
                    LiveCommonMessage liveCommonMessage = (LiveCommonMessage) message;
                    if (liveCommonMessage.b != 3) {
                        return false;
                    }
                    C0OV6 c0ov6 = this.LJFF;
                    if (c0ov6 != null && !c0ov6.LJJL() && (eCV2RoomTagOfflineInfo = liveCommonMessage.d) != null) {
                        C0OWG c0owg = (C0OWG) LIZJ(C0OWG.class, liveCommonMessage);
                        if (c0owg != null) {
                            c0owg.kv(eCV2RoomTagOfflineInfo);
                        }
                        C0OUY c0ouy = (C0OUY) LIZJ(C0OUY.class, liveCommonMessage);
                        if (c0ouy != null) {
                            c0ouy.LIZLLL(eCV2RoomTagOfflineInfo);
                            return true;
                        }
                        return true;
                    }
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    C0OV6 c0ov6LIZLLL;
                    if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT() || this.LJ.LJJJJIZL()) {
                        c0ov6LIZLLL = this.LJ.LJJII();
                    } else {
                        c0ov6LIZLLL = ControllerCenter.LIZLLL(str, this.LJ.LJJJI());
                    }
                    this.LJFF = c0ov6LIZLLL;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0A3E
                public static final /* synthetic */ int LJ = 0;

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    ArrayList arrayList2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveInteractionMessage)) {
                        return false;
                    }
                    LiveInteractionMessage liveInteractionMessage = (LiveInteractionMessage) message;
                    if (liveInteractionMessage.b != 1) {
                        return false;
                    }
                    ECV2InteractionData eCV2InteractionData = liveInteractionMessage.d;
                    if (eCV2InteractionData != null) {
                        List<ECV2InteractionData.InteractionContent> list = eCV2InteractionData.contents;
                        if (list != null) {
                            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(C0A3A.LIZ((ECV2InteractionData.InteractionContent) it.next()));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, liveInteractionMessage);
                        if (c0ov4 != null) {
                            c0ov4.LJFF(arrayList2, eCV2InteractionData.full);
                        }
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OXc
                public boolean LJ;

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    LiveSellerMessage liveSellerMessage;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (message instanceof LiveSellerMessage) {
                        liveSellerMessage = (LiveSellerMessage) message;
                    } else {
                        liveSellerMessage = null;
                    }
                    if (liveSellerMessage == null || liveSellerMessage.b != 0 || !this.LJ) {
                        return false;
                    }
                    Context contextLIZIZ = LIZIZ();
                    if (contextLIZIZ != null) {
                        LJI(contextLIZIZ, liveSellerMessage);
                    } else {
                        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
                        if (currentActivity != null) {
                            LJI(currentActivity, liveSellerMessage);
                            return true;
                        }
                    }
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJ = z2;
                }

                public final void LJI(Context context, LiveSellerMessage liveSellerMessage) {
                    int i;
                    List<String> list;
                    ECV2AuthorOrderLimitInfo eCV2AuthorOrderLimitInfo = liveSellerMessage.c;
                    if (eCV2AuthorOrderLimitInfo != null) {
                        ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
                        eCAlertDialog.setTitle(eCV2AuthorOrderLimitInfo.title);
                        eCAlertDialog.setMessage(eCV2AuthorOrderLimitInfo.content);
                        eCAlertDialog.setPositiveButton(eCV2AuthorOrderLimitInfo.button, new ACListenerS549S0100000_23(eCAlertDialog, 0));
                        eCAlertDialog.hideNegativeButton();
                        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1800306uc.LIZ(60.0f), C1800306uc.LIZ(60.0f));
                        layoutParams.gravity = 1;
                        layoutParams.topMargin = C1800306uc.LIZ(16.0f);
                        layoutParams.bottomMargin = C1800306uc.LIZ(8.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
                        ECUrlModel eCUrlModel = new ECUrlModel();
                        ECV2AuthorOrderLimitInfo.ICON icon = eCV2AuthorOrderLimitInfo.icon;
                        int i2 = 0;
                        if (icon != null) {
                            i = icon.width;
                        } else {
                            i = 0;
                        }
                        eCUrlModel.setWidth(i);
                        ECV2AuthorOrderLimitInfo.ICON icon2 = eCV2AuthorOrderLimitInfo.icon;
                        if (icon2 != null) {
                            i2 = icon2.height;
                        }
                        eCUrlModel.setHeight(i2);
                        ECV2AuthorOrderLimitInfo.ICON icon3 = eCV2AuthorOrderLimitInfo.icon;
                        if (icon3 != null) {
                            list = icon3.urlList;
                        } else {
                            list = null;
                        }
                        eCUrlModel.setUrlList(list);
                        ECFrescoHelper.bindImage(eCDraweeView, eCUrlModel);
                        eCAlertDialog.setTopCustomView(eCDraweeView);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
                    }
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OVI
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    LiveSellerMessage liveSellerMessage;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (message instanceof LiveSellerMessage) {
                        liveSellerMessage = (LiveSellerMessage) message;
                    } else {
                        liveSellerMessage = null;
                    }
                    if (liveSellerMessage == null || liveSellerMessage.b != 1) {
                        return false;
                    }
                    boolean z2 = LynxAnchorPromotionListUtils.LIZ;
                    try {
                        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), liveSellerMessage);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                        ECLiveHybridUtil.enqueueEvent("ecom.anchor.sellerMessage", jSONObjectAnyToJSONObject);
                        return true;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.lyn35", "senancsel7me", "org/json/JSONException", ProfileManager.VERSION);
                        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom.anchor.sellerMessage"), String.valueOf(e.getMessage()), null, 2, null);
                        ECExceptionMonitor.ensureNotReachHere(String.valueOf(e.getMessage()));
                        return true;
                    }
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OV5
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof C2575009wH)) {
                        return false;
                    }
                    C0OV6 c0ov6 = (C0OV6) LIZJ(C0OV6.class, message);
                    if (c0ov6 != null) {
                        c0ov6.LJJLIIIJILLIZJL((C2575009wH) message);
                    }
                    C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, message);
                    if (c0ov4 != null) {
                        c0ov4.LIZLLL((C2575009wH) message);
                    }
                    return false;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OVN
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    long j;
                    C0OSP c0osp;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof LiveHighHeatMessage)) {
                        return false;
                    }
                    Context contextLIZIZ = LIZIZ();
                    LiveHighHeatMessage liveHighHeatMessage = (LiveHighHeatMessage) message;
                    Lazy<ConcurrentHashMap<String, Map<String, String>>> lazy = LiveRoomRedirectInfo.LIZLLL;
                    Map mapLIZ = C1354950lFq.LIZ(liveHighHeatMessage.c);
                    if (mapLIZ == null) {
                        c0osp = null;
                    } else {
                        C2335311GMs c2335311GMs = liveHighHeatMessage.a;
                        if (c2335311GMs != null) {
                            j = c2335311GMs.LIZJ;
                        } else {
                            j = 0;
                        }
                        c0osp = new C0OSP("LiveBase", "redirect_api_path", new LiveRoomRedirectInfo(mapLIZ, LiveRoomRedirectPriority.LIVE_HIGH_HEAT_MESSAGE, j));
                    }
                    if (contextLIZIZ != null && c0osp != null) {
                        Object objLIZJ = LIZJ(C0OV6.class, message);
                        Lazy<LiveDynamicContext> lazy2 = LiveDynamicContext.LIZJ;
                        C623880OSh.LIZ().LIZ().LIZ(contextLIZIZ, c0osp, objLIZJ, null, null);
                        return true;
                    }
                    return true;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.15Z5
                public boolean LJ;

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) {
                    LiveSellerMessage liveSellerMessage;
                    ECV2PopupInfo eCV2PopupInfo;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (message instanceof LiveSellerMessage) {
                        liveSellerMessage = (LiveSellerMessage) message;
                    } else {
                        liveSellerMessage = null;
                    }
                    if (liveSellerMessage == null || liveSellerMessage.b != 2 || !this.LJ) {
                        return false;
                    }
                    Context contextLIZIZ = LIZIZ();
                    if (contextLIZIZ != null && (eCV2PopupInfo = liveSellerMessage.e) != null) {
                        C15YD.LIZ.getClass();
                        C15YD.LIZ(contextLIZIZ, eCV2PopupInfo);
                    }
                    return true;
                }

                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                    this.LJ = z2;
                }
            });
            arrayList.add(new C0OYK() { // from class: X.0OVJ
                @Override // X.C0OYK
                public final void LJFF(String str, boolean z2) {
                }

                @Override // X.C0OYK
                public final boolean LIZLLL(C0OTH message) throws JSONException {
                    JSONObject jSONObjectOrNull;
                    Context contextLIZIZ;
                    String str;
                    Context contextLIZIZ2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (!(message instanceof AuctionUpdateMessage)) {
                        return false;
                    }
                    AuctionUpdateMessage auctionUpdateMessage = (AuctionUpdateMessage) message;
                    int i = auctionUpdateMessage.d;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && (str = auctionUpdateMessage.e) != null && str.length() > 0 && (contextLIZIZ2 = LIZIZ()) != null) {
                                TransmitHandler transmitHandler = C0OP7.LIZ;
                                C625110OXa.LIZIZ(contextLIZIZ2, str);
                            }
                        } else {
                            EndTimeRefreshInfo endTimeRefreshInfo = auctionUpdateMessage.f;
                            if (endTimeRefreshInfo != null) {
                                String str2 = endTimeRefreshInfo.toast;
                                if (str2 != null && str2.length() > 0 && (contextLIZIZ = LIZIZ()) != null) {
                                    C0OP7.LJIILLIIL(contextLIZIZ, str2);
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.putOpt("end_time", Long.valueOf(endTimeRefreshInfo.endTime));
                                ECLiveHybridUtil.enqueueEvent("ecom.live.auction.update.endtime", jSONObject);
                                return true;
                            }
                        }
                    } else {
                        String str3 = auctionUpdateMessage.g;
                        if (str3 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str3)) != null) {
                            ECLiveHybridUtil.enqueueEvent("ecom.live.auction.update", jSONObjectOrNull);
                            return true;
                        }
                    }
                    return true;
                }
            });
            return arrayList;
        }
        arrayList.add(new AbstractC2344241Gip(controller) { // from class: X.0OXf
            public final RealRoomController LIZ;
            public ICommerceInfoTracer LIZIZ;
            public C0OV6 LIZJ;
            public EntryController LIZLLL;

            {
                Intrinsics.checkNotNullParameter(controller, "controller");
                this.LIZ = controller;
            }

            @Override // X.AbstractC2344241Gip
            public final void LIZJ(InterfaceC625350OXy provider) {
                C0OV6 c0ov6LIZLLL;
                EntryController entryControllerLJ;
                Intrinsics.checkNotNullParameter(provider, "provider");
                EntryController entryControllerLJIIL = provider.LJIIL();
                Intrinsics.checkNotNullExpressionValue(entryControllerLJIIL, "getCommerceInfoTracer(...)");
                this.LIZIZ = entryControllerLJIIL;
                if (this.LIZ.LJJJJIZL()) {
                    c0ov6LIZLLL = this.LIZ.LJJII();
                } else {
                    c0ov6LIZLLL = ControllerCenter.LIZLLL(provider.roomId(), null);
                }
                this.LIZJ = c0ov6LIZLLL;
                if (this.LIZ.LJJJJIZL()) {
                    entryControllerLJ = this.LIZ.LJJIIJZLJL();
                } else {
                    boolean z2 = EntryController.T1;
                    entryControllerLJ = ControllerCenter.LJ(provider.roomId(), null);
                }
                this.LIZLLL = entryControllerLJ;
            }

            @Override // X.AbstractC2344241Gip
            public final boolean LIZIZ(LiveShoppingMessageWrapper message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C0OV6 c0ov6 = this.LIZJ;
                C0OV6 c0ov62 = null;
                EntryController entryController = null;
                ICommerceInfoTracer iCommerceInfoTracer = null;
                C0OV6 c0ov63 = null;
                ICommerceInfoTracer iCommerceInfoTracer2 = null;
                if (c0ov6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roomContextController");
                    c0ov6 = null;
                }
                boolean zLJJL = c0ov6.LJJL();
                int msgType = message.getMsgType();
                if (msgType != 13) {
                    if (msgType != 14) {
                        EntryController entryController2 = this.LIZLLL;
                        if (entryController2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entryController");
                        } else {
                            entryController = entryController2;
                        }
                        if (!entryController.LJLJI()) {
                            if (message.getMsgType() == 2 || message.getMsgType() == 0 || message.getMsgType() == 4 || message.getMsgType() == 8 || message.getMsgType() == 10) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    EntryController entryController3 = this.LIZLLL;
                    if (entryController3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("entryController");
                        entryController3 = null;
                    }
                    entryController3.LLIIJI(false);
                    if (zLJJL) {
                        C0OV6 c0ov64 = this.LIZJ;
                        if (c0ov64 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("roomContextController");
                            c0ov64 = null;
                        }
                        Context contextLJJIJL = c0ov64.LJJIJL();
                        if (contextLJJIJL != null) {
                            C0OP7.LJIILLIIL(contextLJJIJL, message.getCommerceAuthorityChangeToast());
                        }
                        ICommerceInfoTracer iCommerceInfoTracer3 = this.LIZIZ;
                        if (iCommerceInfoTracer3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("commerceInfoTracer");
                        } else {
                            iCommerceInfoTracer = iCommerceInfoTracer3;
                        }
                        iCommerceInfoTracer.onAnchorPermissionChanged(false);
                        return true;
                    }
                    RoomCartIcons roomCartIcons = C2347221Gnd.LIZLLL;
                    C2347221Gnd c2347221GndLIZIZ = C0OXY.LIZIZ(message);
                    C0OV6 c0ov65 = this.LIZJ;
                    if (c0ov65 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roomContextController");
                    } else {
                        c0ov63 = c0ov65;
                    }
                    C0OXY.LJFF(c2347221GndLIZIZ, c0ov63);
                    return true;
                }
                EntryController entryController4 = this.LIZLLL;
                if (entryController4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("entryController");
                    entryController4 = null;
                }
                entryController4.LLIIJI(true);
                if (zLJJL) {
                    C0OV6 c0ov66 = this.LIZJ;
                    if (c0ov66 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roomContextController");
                        c0ov66 = null;
                    }
                    Context contextLJJIJL2 = c0ov66.LJJIJL();
                    if (contextLJJIJL2 != null) {
                        C0OP7.LJIILLIIL(contextLJJIJL2, message.getCommerceAuthorityChangeToast());
                    }
                    ICommerceInfoTracer iCommerceInfoTracer4 = this.LIZIZ;
                    if (iCommerceInfoTracer4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("commerceInfoTracer");
                    } else {
                        iCommerceInfoTracer2 = iCommerceInfoTracer4;
                    }
                    iCommerceInfoTracer2.onAnchorPermissionChanged(true);
                    return true;
                }
                RoomCartIcons roomCartIcons2 = C2347221Gnd.LIZLLL;
                C2347221Gnd c2347221GndLIZIZ2 = C0OXY.LIZIZ(message);
                C0OV6 c0ov67 = this.LIZJ;
                if (c0ov67 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("roomContextController");
                } else {
                    c0ov62 = c0ov67;
                }
                C0OXY.LJFF(c2347221GndLIZIZ2, c0ov62);
                return true;
            }
        });
        if (!EComABUtils.isEnableLiveOptSlot()) {
            arrayList.add(new AbstractC2344241Gip(controller) { // from class: X.0OXS
                public final RealRoomController LIZ;
                public ICommerceInfoTracer LIZIZ;
                public C623400OQl LIZJ;
                public InterfaceC2408381J9t LIZLLL;
                public ECRoomState LJ;
                public EntryController LJFF;

                {
                    this.LIZ = controller;
                }

                @Override // X.AbstractC2344241Gip
                public final boolean LIZIZ(LiveShoppingMessageWrapper liveShoppingMessageWrapper) throws JSONException {
                    if (this.LJ != null) {
                        if (liveShoppingMessageWrapper.getMsgType() == 10) {
                            this.LJFF.LLILL(true);
                            ICommerceInfoTracer iCommerceInfoTracer = this.LIZIZ;
                            ECRoomState eCRoomState = this.LJ;
                            RoomCartIcons roomCartIcons = C2347221Gnd.LIZLLL;
                            LIZLLL(iCommerceInfoTracer, C0OXY.LIZ(eCRoomState), liveShoppingMessageWrapper);
                            return true;
                        }
                        if (liveShoppingMessageWrapper.getMsgType() == 11) {
                            this.LJFF.LLILL(false);
                            LIZLLL(this.LIZIZ, false, liveShoppingMessageWrapper);
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.AbstractC2344241Gip
                public final void LIZJ(InterfaceC625350OXy interfaceC625350OXy) {
                    this.LIZIZ = interfaceC625350OXy.LJIIL();
                    this.LIZJ = interfaceC625350OXy.LJIIJJI();
                    this.LIZLLL = interfaceC625350OXy.LIZLLL();
                    this.LJ = interfaceC625350OXy.getRoomState();
                    if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
                        this.LJFF = this.LIZ.LJJIIJZLJL();
                    } else if (interfaceC625350OXy.LIZJ().LJIL()) {
                        this.LJFF = interfaceC625350OXy.LIZJ();
                    } else {
                        this.LJFF = EntryController.LJZI(interfaceC625350OXy.roomId(), interfaceC625350OXy.roomId());
                    }
                }

                public final void LIZLLL(ICommerceInfoTracer iCommerceInfoTracer, boolean z2, LiveShoppingMessageWrapper liveShoppingMessageWrapper) throws JSONException {
                    EntranceShowStatusByRoomState entranceShowStatusByRoomState;
                    C623390OQk c623390OQk;
                    WeakReference<Dialog> weakReference;
                    Dialog dialog;
                    int msgType = liveShoppingMessageWrapper.getMsgType();
                    InterfaceC2408381J9t interfaceC2408381J9t = this.LIZLLL;
                    if (interfaceC2408381J9t != null) {
                        interfaceC2408381J9t.LIZ(z2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive msg isShowCart=");
                    sb.append(z2);
                    ECLiveEntranceMonitor.trace(StringBuilderCache.release(sb), "ShoppingBagInterceptor", false);
                    if (!this.LJ.isAnchor()) {
                        C625170OXg c625170OXgLIZ = C632020Ojt.LIZ(new C632010Ojs(this.LJ));
                        c625170OXgLIZ.LIZIZ = new C637450Ose(this.LJ);
                        c625170OXgLIZ.LIZJ = new C637470Osg(this.LJ);
                        c625170OXgLIZ.LIZIZ(ReportWhenEnter.NO);
                        c625170OXgLIZ.LJI = new C637460Osf(this.LJ);
                        c625170OXgLIZ.LJII = new C637480Osh(this.LJ);
                        c625170OXgLIZ.LIZJ(RequestLivePromotions.NO);
                        C625210OXk c625210OXk = null;
                        c625170OXgLIZ.LJIIIZ = new C637490Osi(null);
                        c625170OXgLIZ.LJIIJ = new C637500Osj(null);
                        if (z2) {
                            entranceShowStatusByRoomState = EntranceShowStatusByRoomState.YES;
                        } else {
                            entranceShowStatusByRoomState = EntranceShowStatusByRoomState.NO;
                        }
                        c625170OXgLIZ.LIZ(entranceShowStatusByRoomState);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("msgType:");
                        sb2.append(msgType);
                        c625170OXgLIZ.LJ = new C637440Osd(StringBuilderCache.release(sb2));
                        new C625290OXs(c625170OXgLIZ).LIZ();
                        TraceTimeMetric traceTimeMetric = liveShoppingMessageWrapper.getTraceTimeMetric();
                        if (traceTimeMetric != null) {
                            long j = traceTimeMetric.opTimestamp;
                            if (j > 0) {
                                long j2 = traceTimeMetric.msgSendTimestamp;
                                if (j2 > 0) {
                                    c625210OXk = new C625210OXk();
                                    c625210OXk.LIZIZ = j;
                                    c625210OXk.LIZJ = traceTimeMetric.producerDuration;
                                    c625210OXk.LIZLLL = traceTimeMetric.consumerDuration;
                                    c625210OXk.LJ = j2;
                                    c625210OXk.LJI = String.valueOf(liveShoppingMessageWrapper.getMsgType());
                                    c625210OXk.LIZIZ("shop_entrance");
                                }
                            }
                        }
                        if (iCommerceInfoTracer != null) {
                            iCommerceInfoTracer.onInfoTraced(new C2406121J1b(false, z2, true));
                        }
                        C623400OQl c623400OQl = this.LIZJ;
                        if (c623400OQl != null && !z2 && (c623390OQk = c623400OQl.LIZIZ) != null && (weakReference = c623390OQk.LIZ) != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
                            dialog.dismiss();
                        }
                        if (c625210OXk != null) {
                            c625210OXk.LIZ();
                        }
                    }
                }
            });
        }
        arrayList.add(new AbstractC2344241Gip() { // from class: X.0OXo
            public String LIZ;
            public C0OWP LIZIZ;
            public boolean LIZJ;
            public InterfaceC2408381J9t LIZLLL;

            @Override // X.AbstractC2344241Gip
            public final void LIZJ(InterfaceC625350OXy interfaceC625350OXy) {
                this.LIZ = interfaceC625350OXy.roomId();
                this.LIZIZ = interfaceC625350OXy.LJI();
                this.LIZJ = interfaceC625350OXy.LJIILIIL();
                this.LIZLLL = interfaceC625350OXy.LIZLLL();
            }

            @Override // X.AbstractC2344241Gip
            public final boolean LIZIZ(LiveShoppingMessageWrapper liveShoppingMessageWrapper) throws NumberFormatException {
                if (liveShoppingMessageWrapper.getMsgType() != 6) {
                    return false;
                }
                if (!this.LIZJ && this.LIZIZ != null) {
                    try {
                        long j = Long.parseLong(this.LIZ);
                        String ecomNotice = liveShoppingMessageWrapper.getEcomNotice();
                        if (j > 0 && !TextUtils.isEmpty(ecomNotice) && this.LIZIZ.insertLegalMessage(j, ecomNotice, false)) {
                            this.LIZLLL.LIZIZ();
                            return true;
                        }
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mes.int2.eco44", "int", "java/lang/Exception", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(e);
                        return true;
                    }
                }
                return true;
            }
        });
        arrayList.add(new C0OYK() { // from class: X.0OUb
            @Override // X.C0OYK
            public final boolean LJ() {
                return true;
            }

            @Override // X.C0OYK
            public final void LJFF(String str, boolean z2) {
            }

            @Override // X.C0OYK
            public final boolean LIZLLL(C0OTH message) {
                int i;
                String str;
                String str2;
                String typeStr;
                Intrinsics.checkNotNullParameter(message, "message");
                if (!(message instanceof ProductUpdateMessage)) {
                    return false;
                }
                ProductUpdateMessage productUpdateMessage = (ProductUpdateMessage) message;
                if (productUpdateMessage.c == 9) {
                    C622230OLy c622230OLy = new C622230OLy("livesdk_hot_atmosphere_message_received", BaseParams.INSTANCE);
                    C2335311GMs c2335311GMs = productUpdateMessage.a;
                    String str3 = "NoValue";
                    if (c2335311GMs == null || (str = c2335311GMs.LIZ) == null) {
                        str = "NoValue";
                    }
                    c622230OLy.LIZJ("message_id", str);
                    ECV2HotAtmosphere eCV2HotAtmosphere = productUpdateMessage.f6825m;
                    if (eCV2HotAtmosphere == null || (str2 = eCV2HotAtmosphere.num) == null) {
                        str2 = "NoValue";
                    }
                    c622230OLy.LIZJ("hot_sale_num", str2);
                    ECV2HotAtmosphere eCV2HotAtmosphere2 = productUpdateMessage.f6825m;
                    if (eCV2HotAtmosphere2 != null && (typeStr = eCV2HotAtmosphere2.getTypeStr()) != null) {
                        str3 = typeStr;
                    }
                    c622230OLy.LIZJ("hot_sale_type", str3);
                    c622230OLy.LIZJ("product_id", String.valueOf(productUpdateMessage.b));
                    c622230OLy.LIZJ("use_new_message", "0");
                    c622230OLy.LIZJ("handled", "0");
                    c622230OLy.LJII(null);
                }
                if ((EComABUtils.useNewProductRefreshMessage() != 1 || ((i = productUpdateMessage.c) != 1 && i != 3 && i != 6 && i != 11 && i != 12)) && (!EComABUtils.useNewProductRefreshMessageAtmosphere() || productUpdateMessage.c != 9)) {
                    C0OUY c0ouy = (C0OUY) LIZJ(C0OUY.class, productUpdateMessage);
                    if (c0ouy != null) {
                        c0ouy.LIZJ(productUpdateMessage);
                    }
                    C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, productUpdateMessage);
                    if (c0ov4 != null) {
                        c0ov4.LIZJ(productUpdateMessage);
                    }
                }
                boolean z2 = LynxAnchorPromotionListUtils.LIZ;
                try {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), productUpdateMessage);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
                    ECLiveHybridUtil.enqueueEvent("ecom.anchor.productUpdateMessage", jSONObjectAnyToJSONObject);
                    return true;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.lyn35", "senpro5ume", "org/json/JSONException", ProfileManager.VERSION);
                    ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ecom.anchor.productUpdateMessage"), String.valueOf(e.getMessage()), null, 2, null);
                    ECExceptionMonitor.ensureNotReachHere(String.valueOf(e.getMessage()));
                    return true;
                }
            }
        });
        return arrayList;
    }
}
