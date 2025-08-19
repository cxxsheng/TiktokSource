package X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXA implements IMethodObserver, Application.ActivityLifecycleCallbacks {
    public static volatile C0HXA f;
    public final Context a;
    public final ProcessEnum b;
    public long c;
    public boolean d;
    public String e;

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String getMethodName() {
        return "startActivity";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public C0HXA() {
        Application application = C0HAY.LIZ;
        this.a = application;
        this.b = ToolUtils.LJII(application);
        ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.c = System.currentTimeMillis();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.d) {
            this.d = false;
            final String str = this.e;
            this.e = null;
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activity time cost:");
            sb.append(jCurrentTimeMillis);
            C0HTH.LIZ("AllianceCrossProcessStartActivityMethod", StringBuilderCache.release(sb));
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HBm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("time_cost", jCurrentTimeMillis);
                        jSONObject2.put(Constants.PHONE_BRAND, Build.BRAND);
                        jSONObject2.put("partner", str);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.all.pro3.cross.AllianceCrossProcessStartActivityMethod$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    PushServiceManager.get().getPushExternalService().monitorEvent("activity_wakeup_event", jSONObject2, jSONObject, null);
                }
            });
        }
    }

    public static String LIZ(Context context, Intent intent) {
        C0HTH.LIZ("AllianceCrossProcessStartActivityMethod", "[startActivityWithNextAppMode]");
        try {
            intent.putExtra("android.preload_reason", "next_app");
            intent.putExtra("android.preload_order", 1);
            Method methodLJ = C02ZK.LJ(Context.class, "startActivityAsUser", Intent.class, Bundle.class, UserHandle.class);
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.OplusBaseActivityOptions");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "setRPLaunch", Boolean.TYPE), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.oplus.util.OplusTypeCastingHelper"), "typeCasting", Class.class, Object.class), null, new Object[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, activityOptionsMakeBasic}), new Object[]{Boolean.TRUE});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.pro3.cross.AllianceCrossProcessStartActivityMethod", "startActivityWithNextAppMode", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[startActivityWithNextAppMode]exception with activityOpt,try activityOptionsExt:");
                sb.append(th.getLocalizedMessage());
                C0HTH.LJ("AllianceCrossProcessStartActivityMethod", StringBuilderCache.release(sb));
                Object obj = C02ZK.LIZLLL(ActivityOptions.class, "mActivityOptionsExt").get(activityOptionsMakeBasic);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(obj.getClass(), "setRPLaunch", Boolean.TYPE), obj, new Object[]{Boolean.TRUE});
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, context, new Object[]{intent, activityOptionsMakeBasic.toBundle(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(UserHandle.class, "of", Integer.TYPE), null, new Object[]{0})});
            return ProfileManager.VERSION;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.all.pro3.cross.AllianceCrossProcessStartActivityMethod", "startActivityWithNextAppMode", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[startActivityWithNextAppMode]field because exception:");
            sb2.append(th2.getLocalizedMessage());
            C0HTH.LJ("AllianceCrossProcessStartActivityMethod", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("field because exception:");
            sb3.append(th2.getLocalizedMessage());
            return StringBuilderCache.release(sb3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8 A[Catch: all -> 0x01a2, TryCatch #1 {all -> 0x01a2, blocks: (B:16:0x0073, B:18:0x0079, B:20:0x0081, B:21:0x0084, B:23:0x0088, B:25:0x0090, B:38:0x00d9, B:41:0x00e8, B:43:0x00f2, B:45:0x00fc, B:47:0x0102, B:49:0x012d, B:51:0x0133, B:54:0x016c, B:55:0x017e), top: B:73:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e4  */
    @Override // com.bytedance.common.process.cross.IMethodObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String onMethodCall(com.bytedance.common.model.ProcessEnum r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HXA.onMethodCall(com.bytedance.common.model.ProcessEnum, java.util.List):java.lang.String");
    }
}
