package Y;

import X.AbstractC1714740uc9;
import X.AbstractC20719615vj;
import X.C0DMV;
import X.C0WZ2;
import X.C15IN;
import X.C1909180zfl;
import X.C20570115Ui;
import X.C20693215rT;
import X.C20719515vi;
import X.C207564163z;
import X.C207613165w;
import X.C21327618Rr;
import X.C2266301DgP;
import X.C330200CqF;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.ImOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.qrcode.scanner.ImageScanHandler;
import com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACallableS25S1100000_42 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS25S1100000_42 aCallableS25S1100000_42) throws Exception {
        C2266301DgP c2266301DgP = new C2266301DgP();
        C20693215rT c20693215rT = (C20693215rT) aCallableS25S1100000_42.l1;
        c2266301DgP.LIZJ = c20693215rT.LJIIIIZZ;
        c2266301DgP.LIZIZ = aCallableS25S1100000_42.s0;
        c2266301DgP.LJJJIL = c20693215rT.LJIIIZ;
        c2266301DgP.LJ = c20693215rT.LIZLLL;
        c2266301DgP.LJFF = c20693215rT.LJ;
        String isShowMask = c20693215rT.LJFF;
        Intrinsics.checkNotNullParameter(isShowMask, "isShowMask");
        c2266301DgP.LJIJJ = isShowMask;
        AwemeStatsApi.LIZJ(c2266301DgP.LIZ(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS25S1100000_42 aCallableS25S1100000_42) {
        C20570115Ui c20570115Ui = new C20570115Ui();
        String str = aCallableS25S1100000_42.s0;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20570115Ui.a = str;
        C0DMV.LIZ(c20570115Ui, (Context) aCallableS25S1100000_42.l1);
        c20570115Ui.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c20570115Ui.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c20570115Ui;
    }

    public static final Object call$3(ACallableS25S1100000_42 aCallableS25S1100000_42) {
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        PoiBundle poiBundle = ((C0WZ2) aCallableS25S1100000_42.l1).b;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle2 = ((C0WZ2) aCallableS25S1100000_42.l1).b;
        if (poiBundle2 != null) {
            str = poiBundle2.previousPage;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("position", aCallableS25S1100000_42.s0);
        eventMapBuilderNewBuilder.appendParam("user_type", ((C0WZ2) aCallableS25S1100000_42.l1).c);
        PoiBundle poiBundle3 = ((C0WZ2) aCallableS25S1100000_42.l1).b;
        if (poiBundle3 != null) {
            numValueOf = Integer.valueOf(poiBundle3.poiPicStatus);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_pic_status", numValueOf);
        PoiBundle poiBundle4 = ((C0WZ2) aCallableS25S1100000_42.l1).b;
        if (poiBundle4 != null) {
            str2 = poiBundle4.enterId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        PoiBundle poiBundle5 = ((C0WZ2) aCallableS25S1100000_42.l1).b;
        if (poiBundle5 != null) {
            str3 = poiBundle5.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        C207613165w.LIZLLL(poiBundle, "poi_more_option_click", eventMapBuilderNewBuilder);
        return null;
    }

    public static final Object call$4(ACallableS25S1100000_42 aCallableS25S1100000_42) {
        String strLIZLLL = ShareTC21ServiceImpl.LJFF().LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aCallableS25S1100000_42.s0));
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            strLIZLLL = null;
        }
        if (strLIZLLL != null) {
            Function1 function1 = (Function1) aCallableS25S1100000_42.l1;
            String str = aCallableS25S1100000_42.s0;
            CrashlyticsWrapper.log(4, "MediaQRCodeScanner", "implicit image scan success");
            function1.invoke(new C20719515vi(0, BuildConfig.VERSION_CODE, str, strLIZLLL));
        } else {
            Function1 function12 = (Function1) aCallableS25S1100000_42.l1;
            String str2 = aCallableS25S1100000_42.s0;
            CrashlyticsWrapper.log(5, "MediaQRCodeScanner", "implicit image scan failed");
            function12.invoke(C21327618Rr.LIZIZ(0, 12, str2, "scan nothing"));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS25S1100000_42 aCallableS25S1100000_42) {
        Integer numValueOf;
        C15IN c15in = ImOpenPushTipDialog.Companion;
        SessionInfo sessionInfo = (SessionInfo) aCallableS25S1100000_42.l1;
        c15in.getClass();
        boolean z = false;
        if (sessionInfo != null) {
            IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
            AbstractC1714740uc9 abstractC1714740uc9LJ = ImPreloadHelper.LJ(sessionInfo.getChatRoomId(), 0L, sessionInfo.getConversationId());
            if (abstractC1714740uc9LJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("skip by messageModel = null, ");
                sb.append(sessionInfo.toString());
                IMLog.LIZJ(StringBuilderCache.release(sb));
            } else {
                List<Message> listLIZLLL = abstractC1714740uc9LJ.LIZLLL();
                if (listLIZLLL.size() <= 20 || (listLIZLLL = listLIZLLL.subList(0, 20)) != null) {
                    for (Message message : listLIZLLL) {
                        if (!message.isRecalled() && message.getMsgType() == 1) {
                            ImOpenPushTipDialog.Companion.getClass();
                            String strLIZJ = C15IN.LIZJ(message);
                            if (IMExtensionsKt.isNonNullOrEmpty(strLIZJ) && Intrinsics.areEqual(strLIZJ, "inv")) {
                                z = true;
                            }
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("skip by need: ");
                sb2.append(z);
                sb2.append(" ?, ");
                if (listLIZLLL != null) {
                    numValueOf = Integer.valueOf(listLIZLLL.size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                if (z) {
                    C15IN c15in2 = ImOpenPushTipDialog.Companion;
                    String str = aCallableS25S1100000_42.s0;
                    c15in2.getClass();
                    C15IN.LIZIZ("show_failed", str);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS25S1100000_42 aCallableS25S1100000_42) {
        String str;
        String strLJII;
        Integer numValueOf;
        String str2;
        String str3;
        C207564163z c207564163zLIZJ;
        PoiBundle poiBundle = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).y;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle2 = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).y;
        if (poiBundle2 != null) {
            str = poiBundle2.previousPageExtra;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", str);
        eventMapBuilderNewBuilder.appendParam("option_list", aCallableS25S1100000_42.s0);
        C1909180zfl model = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).getModel();
        if (model != null && (c207564163zLIZJ = model.LIZJ()) != null) {
            strLJII = c207564163zLIZJ.LJII();
        } else {
            strLJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", strLJII);
        PoiBundle poiBundle3 = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).y;
        if (poiBundle3 != null) {
            numValueOf = Integer.valueOf(poiBundle3.poiPicStatus);
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_pic_status", numValueOf);
        PoiBundle poiBundle4 = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).y;
        if (poiBundle4 != null) {
            str2 = poiBundle4.enterId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        PoiBundle poiBundle5 = ((PoiQuickPageNavigationBar) aCallableS25S1100000_42.l1).y;
        if (poiBundle5 != null) {
            str3 = poiBundle5.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        C207613165w.LIZLLL(poiBundle, "poi_more_option_show", eventMapBuilderNewBuilder);
        return null;
    }

    public ACallableS25S1100000_42(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS25S1100000_42(String str, String str2, ImageScanHandler imageScanHandler, Function1<? super AbstractC20719615vj, Unit> function1) {
        this.$t = function1;
        this.s0 = str;
        this.l1 = imageScanHandler;
    }
}
