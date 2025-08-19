package X;

import O.O;
import android.R;
import android.app.Activity;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0fL3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127540fL3 extends EmptyLifecycleCallback {
    public static final C1127540fL3 a = new C1127540fL3();
    public static C1102740eh3 b;
    public static long c;
    public static boolean d;
    public static final ArrayList<C1127460fKv> e;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AwemeLuckyDogPendantManager_<clinit>_mHandle");
        e = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJIJI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIJJLI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "";
        }
        return (String) callScope.getCallResult().value;
    }

    public static boolean LJIL() {
        List<String> listLIZ;
        List<String> listLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPlayletScene() scenes are $");
        InterfaceC1222240hnn interfaceC1222240hnn = (InterfaceC1222240hnn) C1127650fLE.LIZ(InterfaceC1222240hnn.class);
        if (interfaceC1222240hnn != null) {
            listLIZ = interfaceC1222240hnn.LIZ();
        } else {
            listLIZ = null;
        }
        sb.append(listLIZ);
        C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", StringBuilderCache.release(sb));
        InterfaceC1222240hnn interfaceC1222240hnn2 = (InterfaceC1222240hnn) C1127650fLE.LIZ(InterfaceC1222240hnn.class);
        if (interfaceC1222240hnn2 != null && (listLIZ2 = interfaceC1222240hnn2.LIZ()) != null && listLIZ2.contains("homepage_playlet_stream")) {
            return true;
        }
        return false;
    }

    public final FrameLayout LJIJJ(Activity activity) {
        try {
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.awe1.pen1.awe19", "gacroo", "java/lang/Exception", ProfileManager.VERSION);
            String localizedMessage = e2.getLocalizedMessage();
            Intrinsics.checkNotNullExpressionValue(localizedMessage, "getLocalizedMessage(...)");
            LJJ("getActivityRoot", localizedMessage);
            return null;
        }
    }

    @Subscribe
    public final void onPlaletSkyModeChange(C0UST event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJIL()) {
            return;
        }
        if (event.LIZ) {
            LJJI(false);
            return;
        }
        C1102740eh3 c1102740eh3 = b;
        if (c1102740eh3 != null) {
            C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", "短剧天窗隐藏，尝试计时");
            a.getClass();
            LJIJ(c1102740eh3, true);
            return;
        }
        C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", "短剧天窗隐藏，尝试计时，但是playStatus为空了");
    }

    public static void LJJI(boolean z) {
        LuckyDogSDK.stopTimer("scene_video");
        LuckyDogSDK.stopTaskTimer(UGCMonitor.TYPE_VIDEO);
        InterfaceC1153560g11 interfaceC1153560g11 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
        if (interfaceC1153560g11 != null) {
            interfaceC1153560g11.LIZJ(LJIJI());
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopTimerAndHide 尝试隐藏挂件，activity = ");
                sb.append(currentActivity.getLocalClassName());
                C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", StringBuilderCache.release(sb));
                LuckyDogSDK.hidePendant(currentActivity);
                InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
                if (interfaceC1153320g0d != null) {
                    C1127540fL3 c1127540fL3 = a;
                    interfaceC1153320g0d.LIZ(c1127540fL3.LJIJJLI(), new C1222370ho0(c1127540fL3.LJIJJ(currentActivity), null, 6));
                }
                d = false;
                FrameLayout frameLayoutLJIJJ = a.LJIJJ(currentActivity);
                if (frameLayoutLJIJJ != null) {
                    LuckyDogSDK.hideTimerTaskPendant(UGCMonitor.TYPE_VIDEO, frameLayoutLJIJJ);
                    return;
                }
                return;
            }
            return;
        }
        LJJ("stopTimerAndHide", "activity is null; hidePendant");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", "onEnterBackground() 进入后台，stopTimer 停止直播计时");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            LuckyDogSDK.stopTimer("scene_feed_live");
            LuckyDogSDK.stopTimer("scene_video");
            InterfaceC1153560g11 interfaceC1153560g11 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g11 != null) {
                interfaceC1153560g11.LIZJ(LJIJI());
            }
            InterfaceC1153560g11 interfaceC1153560g112 = (InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class);
            if (interfaceC1153560g112 != null) {
                interfaceC1153560g112.LIZJ(LJIJI());
            }
        }
    }

    public static void LJJ(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("msg", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_dog_pendant_exception", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.pendant.AwemeLuckyDogPendantManager", "com.ss.android.ugc.aweme.aweme_luckydog_impl.pendant.AwemeLuckyDogPendantManager", "onExceptionEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            C1147990fs2.LIZLLL("AwemeLuckyDogPendantManager", O.C("onExceptionEvent() ", str, " : ", str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.pen1.awe19", "oexce", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(X.C1102740eh3 r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1127540fL3.LJIJ(X.0eh3, boolean):void");
    }
}
