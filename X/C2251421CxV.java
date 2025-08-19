package X;

import android.app.Activity;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogTrigger;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

@PopViewBusiness(business = "UG-激励中台")
@PopViewOwner(owner = "pengweitao@bytedance.com")
@PopViewDescription(description = "激励SDK里面的活动弹窗，适配端上的冷起弹窗队列")
/* renamed from: X.1CxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251421CxV implements InterfaceC19821612aB {
    public static IDialogRequest LIZIZ;
    public static final C2251421CxV LIZ = new C2251421CxV();
    public static long LIZJ = -1;

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "LuckyDialogRegistryNew";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return 303;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return C19822912aO.LIZJ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return LuckyDogTrigger.LIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return new C2251451CxY();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ() {
        String simpleName;
        Activity topActivity = ActivityStack.getTopActivity();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryTrigger() 延迟后开始触发，activity = ");
        if (topActivity != 0) {
            simpleName = topActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb));
        if (topActivity != 0 && !topActivity.isDestroyed() && (topActivity instanceof LifecycleOwner)) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "tryTrigger() 触发trigger");
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, topActivity, (LifecycleOwner) topActivity), LuckyDogTrigger.LIZ);
            return;
        }
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "tryTrigger() activity不满足，继续延迟触发");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "LuckyDialogRegistryNew_tryTrigger");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1CxW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2251421CxV.LIZJ();
            }
        }, 5000L);
    }

    public static void LIZ(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        if (str2 == null) {
            str2 = "";
        }
        try {
            jSONObject.put("pop_id", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("pop_key", str3);
            jSONObject.put("err_msg", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("luckydog_dialog_show_fail", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "onDialogFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "onDialogFailed() luckydog_dialog_show_fail, params = " + jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc9", "odifai", "java/lang/Throwable", ProfileManager.VERSION);
            C1147990fs2.LIZIZ("LuckyDialogRegistryNew", th.getLocalizedMessage());
        }
    }
}
