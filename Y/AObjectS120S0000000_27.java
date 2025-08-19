package Y;

import X.C1064503zE;
import X.C1IJ0;
import X.C20123113hi;
import X.C20234413zf;
import X.C438420H0z;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.bytedance.webx.precreate.PreCreateWebViewManager;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes21.dex */
public class AObjectS120S0000000_27 implements Function1 {
    public final int $t;

    public static final Object invoke$0(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        return DeepLinkImpl.lambda$handleLuckyDeeplink$6((CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            default:
                return null;
        }
    }

    public AObjectS120S0000000_27(int i) {
        this.$t = i;
    }

    public static final Object invoke$16(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        ((IExternalService) obj).configService().avsettingsConfig().enablePreUploadByUser();
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        PreCreateWebViewManager.INSTANCE.setPreCreatActive(((Boolean) obj).booleanValue());
        return null;
    }

    public static final Object invoke$1(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS35S0000000_27(5));
        return callScope.onDefault(new AObjectS35S0000000_27(6));
    }

    public static final Object invoke$10(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS35S0000000_27(14));
        return callScope.onDefault(new AObjectS35S0000000_27(15));
    }

    public static final Object invoke$11(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS35S0000000_27(16));
        return callScope.onDefault(new AObjectS35S0000000_27(17));
    }

    public static final Object invoke$12(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS35S0000000_27(19));
        return callScope.onDefault(new AObjectS35S0000000_27(20));
    }

    public static final Object invoke$13(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS35S0000000_27(23));
        return callScope.onDefault(new AObjectS35S0000000_27(24));
    }

    public static final Object invoke$14(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS35S0000000_27(21));
        return callScope.onDefault(new AObjectS35S0000000_27(22));
    }

    public static final Object invoke$17(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS164S0000000_41(7));
    }

    public static final Object invoke$18(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS35S0000000_27(27));
        return callScope.onDefault(new AObjectS35S0000000_27(28));
    }

    public static final Object invoke$19(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        ((IExternalService) obj).monitorService().provideCrashReportService().addCrashCustomTagListener(new ICrashCustomTagListener() { // from class: X.0izm
            @Override // com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener
            public final void setCustomTag(String str, String str2) {
                HashMap map = new HashMap();
                map.put(str, str2);
                Npth.addTags(map);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS35S0000000_27(7));
        return callScope.onDefault(new AObjectS35S0000000_27(8));
    }

    public static final Object invoke$20(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        ((IExternalService) obj).monitorService().provideCrashReportService().addCrashCustomTagListener(new ICrashCustomTagListener() { // from class: X.0izn
            @Override // com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener
            public final void setCustomTag(String str, String str2) {
                HashMap map = new HashMap();
                map.put(str, str2);
                Npth.addTags(map);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$22(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS155S0000000_27(88));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$4(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS35S0000000_27(9));
        return callScope.onDefault(new AObjectS35S0000000_27(10));
    }

    public static final Object invoke$5(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS35S0000000_27(12));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$6(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        int i = C20234413zf.Z;
        callScope.on(4, new ARunnableS155S0000000_27(34));
        return callScope.onDefault(new ARunnableS155S0000000_27(36));
    }

    public static final Object invoke$7(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        int i = C20234413zf.Z;
        callScope.on(4, new ARunnableS155S0000000_27(34));
        return callScope.onDefault(new ARunnableS155S0000000_27(35));
    }

    public static final Object invoke$9(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS147S0000000_10(11));
        return callScope.onDefault(new ARunnableS155S0000000_27(40));
    }

    public static final Object invoke$15(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new ARunnableS155S0000000_27(50));
        callScope.on(5, new ARunnableS155S0000000_27(51));
        callScope.on(6, new ARunnableS155S0000000_27(52));
        C1064503zE.LIZ(callScope, new Runnable() { // from class: X.039u
            @Override // java.lang.Runnable
            public final void run() {
                SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), C2252361Cz1.LIZIZ.LJI()).open();
            }
        });
        return callScope.onDefault(new ARunnableS155S0000000_27(53));
    }

    public static final Object invoke$21(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS35S0000000_27(31));
        callScope.on(6, new AObjectS35S0000000_27(32));
        return callScope.onDefault(new AObjectS35S0000000_27(33));
    }

    public static final Object invoke$3(AObjectS120S0000000_27 aObjectS120S0000000_27, Object obj) {
        Map map = (Map) obj;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        map.put("audio_value", String.valueOf(C438420H0z.LIZ(applicationContext)));
        Map<String, C1IJ0> map2 = C1IJ0.LJFF;
        map.put("font_category", C20123113hi.LIZ(applicationContext));
        return null;
    }
}
