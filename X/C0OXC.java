package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.EntryController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXC {
    public static final boolean LJFF;
    public static final int LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final boolean LJIIJJI;
    public static final boolean LJIIL;
    public static final boolean LJIILIIL;
    public static final boolean LJIILJJIL;
    public static boolean LJIILL;
    public static Boolean LJIILLIIL;
    public volatile ECUIPromotion LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public Function1<? super ECUIPromotion, Unit> LIZLLL;
    public C2346411GmK LJ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = false;
        Object liveSettingValue = EComABUtils.getLiveSettingValue("ecom_live_opt_card_load_2", 0);
        Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
        if (((Number) liveSettingValue).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LJFF = z;
        int iCardLoadOptV2Request = EComABUtils.cardLoadOptV2Request();
        LJI = iCardLoadOptV2Request;
        if (iCardLoadOptV2Request > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJII = z2;
        if (EComABUtils.cardLoadOptV2Bind() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJIIIIZZ = z3;
        if (EComABUtils.cardLoadOptV2Show() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJIIIZ = z4;
        if (EComABUtils.cardLoadOptV2CardDoFrame() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJIIJ = z5;
        if (EComABUtils.cardLoadOptV2PicPreLoad() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        LJIIJJI = z6;
        if (EComABUtils.cardLoadOptV2PicDoFrame() == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        LJIIL = z7;
        if (EComABUtils.cardLoadOptV2Coupon() == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        LJIILIIL = z8;
        if (z2 || z3 || z4 || z5 || z6 || z7) {
            z9 = true;
        }
        LJIILJJIL = z9;
    }

    @JvmStatic
    public static final void LIZ(String roomId, String rooUniqueKey, boolean z, ECCurrentPromotion eCCurrentPromotion) {
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        ECLivePerformanceMonitor value;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(rooUniqueKey, "rooUniqueKey");
        if (z && eCCurrentPromotion != null) {
            boolean z2 = EntryController.T1;
            final C0OXC c0oxcLJJJJJL = ControllerCenter.LJ(roomId, rooUniqueKey).LJJJJJL();
            if (c0oxcLJJJJJL != null && LJII && c0oxcLJJJJJL.LIZJ) {
                C2346411GmK c2346411GmK = c0oxcLJJJJJL.LJ;
                if (c2346411GmK != null && c2346411GmK.isCleared()) {
                    return;
                }
                C2346411GmK c2346411GmK2 = c0oxcLJJJJJL.LJ;
                if (c2346411GmK2 != null && (interfaceC1702306eoEl1 = c2346411GmK2.el1()) != null && (value = interfaceC1702306eoEl1.getValue()) != null) {
                    value.LJI();
                }
                c0oxcLJJJJJL.LIZJ = false;
                ECUIPromotion eCUIPromotionLJI = C0OP7.LJI(C0OP7.LIZJ(eCCurrentPromotion), Boolean.TRUE);
                if (eCUIPromotionLJI != null) {
                    if (LJIIJJI) {
                        OptCardUtil.debug(null, "handleResponse preload image");
                        boolean z3 = C0OXB.LJIIIZ;
                        C624820OVx.LIZ(eCUIPromotionLJI);
                    }
                } else {
                    eCUIPromotionLJI = null;
                }
                c0oxcLJJJJJL.LIZ = eCUIPromotionLJI;
                c0oxcLJJJJJL.LIZIZ = true;
                if (c0oxcLJJJJJL.LIZLLL != null) {
                    OptCardUtil.debug(null, "handleResponse post callback");
                    int i = LJI;
                    if (i > 1) {
                        UtilityKotlinExtentionsKt.LIZIZ.postAtTime(new Runnable() { // from class: X.0Otf
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0OXC c0oxc = this.a;
                                Function1<? super ECUIPromotion, Unit> function1 = c0oxc.LIZLLL;
                                if (function1 != null) {
                                    function1.invoke(c0oxc.LIZ);
                                }
                            }
                        }, i);
                        return;
                    } else {
                        AsyncStackHandler.postAtFrontOfQueue(UtilityKotlinExtentionsKt.LIZIZ, new Runnable() { // from class: X.0Ote
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                OptCardUtil.debug(null, "handleResponse invoke callback");
                                C0OXC c0oxc = this.a;
                                Function1<? super ECUIPromotion, Unit> function1 = c0oxc.LIZLLL;
                                if (function1 != null) {
                                    function1.invoke(c0oxc.LIZ);
                                }
                            }
                        });
                        return;
                    }
                }
                OptCardUtil.debug(null, "handleResponse callback is null");
            }
        }
    }

    public final void LIZIZ(Context context, C624550OUw liveRoomInfo, C2346411GmK ecContext, C0OXI c0oxi, String str) {
        boolean z;
        boolean z2;
        Context context2;
        String str2;
        WeakReference<Context> weakReference;
        Intrinsics.checkNotNullParameter(ecContext, "ecContext");
        Intrinsics.checkNotNullParameter(liveRoomInfo, "liveRoomInfo");
        if (ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD()) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveCardLoad");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload explain card, is instant = ");
        if (c0oxi != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (c0oxi != null) {
            c0oxi.LIZJ(ecContext, liveRoomInfo, str);
            return;
        }
        if (!LJFF) {
            return;
        }
        C0OXB c0oxb = C0OXB.LJIILIIL.get(liveRoomInfo.roomId());
        if (c0oxb != null && c0oxb.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && (c0oxb == null || !c0oxb.LJ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request=");
            sb2.append(LJII);
            sb2.append(" bind=");
            sb2.append(LJIIIIZZ);
            sb2.append(" show=");
            sb2.append(LJIIIZ);
            sb2.append(" CardDoFrame=");
            sb2.append(LJIIJ);
            sb2.append(" PicPreload=");
            sb2.append(LJIIJJI);
            sb2.append(" PicDoFrame=");
            sb2.append(LJIIL);
            OptCardUtil.debug(null, StringBuilderCache.release(sb2));
            ExplainCardRemoteDataSource explainCardRemoteDataSource = new ExplainCardRemoteDataSource();
            this.LIZJ = true;
            ecContext.el1().getValue().LJII();
            Disposable disposableSubscribe = explainCardRemoteDataSource.LIZIZ(liveRoomInfo, true, true, null, null).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS487S0200000_14(ecContext, this, 39), 315), new AConsumerS102S0100000_15((Function1) new ALambdaS487S0200000_14(ecContext, this, 40), 315));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C623660ORl.LIZ(disposableSubscribe, ecContext.cl1().getValue());
        }
        this.LJ = ecContext;
        if (context != null) {
            if (C0OXB.LJIIJ) {
                if (c0oxb != null && (weakReference = c0oxb.LJIIIIZZ) != null) {
                    context2 = weakReference.get();
                } else {
                    context2 = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(context2, context);
                ECLivePerformanceMonitor value = ecContext.el1().getValue();
                value.getClass();
                String str3 = ProfileManager.VERSION;
                if (!zAreEqual) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                value.LIZ("ec_perf_duration_shopping_card", "is_preload_same_activity", str2);
                String str4 = value.LJIILIIL;
                if (str4 != null) {
                    CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                    if (!zAreEqual) {
                        str3 = "0";
                    }
                    commerceMonitorManager.setCategory(str4, "is_preload_same_activity", str3);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("async layout same: ");
                sb3.append(zAreEqual);
                OptCardUtil.debug(null, StringBuilderCache.release(sb3));
                if (c0oxb == null || !c0oxb.LJII || !zAreEqual) {
                    C624830OVy.LIZ(context);
                    return;
                }
                return;
            }
            C624830OVy.LIZ(context);
        }
    }
}
