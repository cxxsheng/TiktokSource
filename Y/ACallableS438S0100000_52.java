package Y;

import X.C1263420isD;
import X.C1I1E;
import X.C1I1G;
import X.C2368291HgW;
import X.C2383161IAt;
import X.C2385831ILa;
import X.C2386051ILw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.preopen.MPOPreCreateCameraViewTask;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCHandler;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCLifecycle;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class ACallableS438S0100000_52 implements Callable {
    public final int $t;
    public Object l0;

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
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        return super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.getOffScreenSurface();
    }

    public static final Object call$2(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        INowPerformanceService nowPerformanceService;
        ICloseFriendsExternalService iCloseFriendsExternalService = (ICloseFriendsExternalService) ((MPOPreCreateCameraViewTask) aCallableS438S0100000_52.l0).LIZ.getValue();
        if (iCloseFriendsExternalService != null && (nowPerformanceService = iCloseFriendsExternalService.getNowPerformanceService()) != null) {
            nowPerformanceService.preCreateView();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$6(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        ((C2383161IAt) aCallableS438S0100000_52.l0).LIZIZ();
        C2383161IAt c2383161IAt = (C2383161IAt) aCallableS438S0100000_52.l0;
        CreativeMonitorExperiment.LJII(c2383161IAt.LIZ, new ALambdaS936S0100000_52(c2383161IAt, (C2383161IAt<C2383161IAt<Object>>) 149));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        C2386051ILw c2386051ILw = (C2386051ILw) aCallableS438S0100000_52.l0;
        if (c2386051ILw.LJFF == null) {
            super/*com.bytedance.velivepusher.app.CoreAppPreviewImpl*/.getOffScreenSurface();
            C2386051ILw c2386051ILw2 = (C2386051ILw) aCallableS438S0100000_52.l0;
            c2386051ILw2.LJFF = new C2385831ILa(c2386051ILw2, c2386051ILw2.LIZ, c2386051ILw2.LJJIIZ);
        }
        return ((C2386051ILw) aCallableS438S0100000_52.l0).LJFF;
    }

    public static final Object call$5(ACallableS438S0100000_52 aCallableS438S0100000_52) throws InterruptedException {
        while (true) {
            C1I1G c1i1g = (C1I1G) aCallableS438S0100000_52.l0;
            if (c1i1g.LJI) {
                try {
                    C1I1E c1i1eTake = c1i1g.LIZ.take();
                    StreamVCHandler streamVCHandler = ((C1I1G) aCallableS438S0100000_52.l0).LIZJ;
                    if (streamVCHandler != null) {
                        Intrinsics.checkNotNull(c1i1eTake);
                        streamVCHandler.LIZIZ(c1i1eTake);
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser3.voiceconversion.StreamVCManager$loopForTask$1", "cal", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            } else {
                return Unit.INSTANCE;
            }
        }
    }

    public static final Object call$4(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        ToolsLogUtil.d(streamVoiceConversion, "cancelStream-->begin");
        StreamVCLifecycle streamVCLifecycle = ((StreamVCHandler) aCallableS438S0100000_52.l0).LIZJ;
        if (streamVCLifecycle != null) {
            streamVCLifecycle.LIZ(StreamVCLifecycle.StreamVCStatus.CANCEL);
        }
        int iCancelStreamVCConnet = VEUtils.cancelStreamVCConnet(((StreamVCHandler) aCallableS438S0100000_52.l0).LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelStream-->cancelStreamVCConnet result:");
        sb.append(iCancelStreamVCConnet);
        sb.append(" handler:");
        sb.append(((StreamVCHandler) aCallableS438S0100000_52.l0).LIZ);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS438S0100000_52 aCallableS438S0100000_52) {
        C2368291HgW c2368291HgW = (C2368291HgW) aCallableS438S0100000_52.l0;
        c2368291HgW.getClass();
        HashMap map = new HashMap(20);
        String str = c2368291HgW.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("asset_name", str);
        String str3 = c2368291HgW.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        map.put("raw_res", str3);
        String str4 = c2368291HgW.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        map.put("url", str4);
        String str5 = c2368291HgW.LJ;
        if (str5 == null) {
            str5 = "";
        }
        map.put("nm", str5);
        map.put("async_draw", String.valueOf(c2368291HgW.LJII));
        map.put("sync_draw_reason", c2368291HgW.LJIIIIZZ);
        map.put("async_draw_reason", c2368291HgW.LJIIIZ);
        map.put("view_class_name", c2368291HgW.LJIIJJI);
        map.put("context", c2368291HgW.LIZ());
        String str6 = c2368291HgW.LJFF;
        if (str6 != null) {
            str2 = str6;
        }
        map.put("image_asset_folder", str2);
        map.put("render_delay", String.valueOf(c2368291HgW.LJIJI - c2368291HgW.LJIJ));
        map.put("repeat_count", String.valueOf(c2368291HgW.LJI));
        map.put("comp_width", String.valueOf(c2368291HgW.LJIIL));
        map.put("comp_height", String.valueOf(c2368291HgW.LJIILIIL));
        map.put("comp_width_dp", String.valueOf(c2368291HgW.LJIILJJIL));
        map.put("comp_height_dp", String.valueOf(c2368291HgW.LJIILL));
        map.put("layout_width", String.valueOf(c2368291HgW.LJIILLIIL));
        map.put("layout_height", String.valueOf(c2368291HgW.LJIIZILJ));
        Intrinsics.checkNotNull(map);
        map.put("id", ((C2368291HgW) aCallableS438S0100000_52.l0).LIZIZ());
        map.put("app_time", String.valueOf(C1263420isD.LIZ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lottie_info_report", map, "com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask", "com.ss.android.ugc.aweme.legoImp.task.InitLottieOptTask$Companion$reportLottieInfo$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS438S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
