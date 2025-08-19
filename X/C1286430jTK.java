package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.apm.agent.tracing.AutoPageTraceHelper;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* renamed from: X.0jTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286430jTK implements IActivityLifeObserver {
    public long a = -1;
    public String b;
    public ViewTreeObserverOnGlobalLayoutListenerC1286420jTJ c;
    public RunnableC1286440jTL d;
    public final TransmitHandler e;
    public long f;
    public boolean g;

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
    }

    public C1286430jTK() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PageTimeMonitor_<init>_mMainHandler");
        this.e = transmitHandler;
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
        this.a = 0L;
        try {
            if (this.c != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), this.c);
                this.c = null;
            }
            RunnableC1286440jTL runnableC1286440jTL = this.d;
            if (runnableC1286440jTL != null) {
                QmiHandler.removeCallbacks2(this.e, runnableC1286440jTL);
                this.d = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.tra2.PageTimeMonitor", "onActivityPause", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0jTJ] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0jTL, java.lang.Runnable] */
    public final void LIZ(Activity activity) {
        this.a = System.currentTimeMillis();
        String canonicalName = activity.getClass().getCanonicalName();
        this.b = canonicalName;
        final Integer numLIZ = C0CY5.LIZ(canonicalName);
        if (numLIZ == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
        this.c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0jTJ
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                ViewTreeObserverOnGlobalLayoutListenerC1286420jTJ viewTreeObserverOnGlobalLayoutListenerC1286420jTJ;
                if (weakReference.get() != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) weakReference.get(), numLIZ.intValue())) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth() > 0) {
                    ViewTreeObserver viewTreeObserver = ((View) weakReference.get()).getViewTreeObserver();
                    if (viewTreeObserver.isAlive() && (viewTreeObserverOnGlobalLayoutListenerC1286420jTJ = this.c.c) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC1286420jTJ);
                    }
                    C1286430jTK c1286430jTK = this.c;
                    RunnableC1286440jTL runnableC1286440jTL = c1286430jTK.d;
                    if (runnableC1286440jTL != null) {
                        QmiHandler.removeCallbacks2(c1286430jTK.e, runnableC1286440jTL);
                        this.c.d = null;
                    }
                    C1286430jTK c1286430jTK2 = this.c;
                    c1286430jTK2.c = null;
                    if (c1286430jTK2.a > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1286430jTK c1286430jTK3 = this.c;
                        long j = jCurrentTimeMillis - c1286430jTK3.a;
                        c1286430jTK3.a = 0L;
                        if (j < c1286430jTK3.f && j > 0) {
                            String str = c1286430jTK3.b;
                            C1286380jTF c1286380jTFPeek = AutoPageTraceHelper.LIZJ.peek();
                            if (c1286380jTFPeek != null && TextUtils.equals(str, c1286380jTFPeek.LIZ)) {
                                c1286380jTFPeek.LJI = jCurrentTimeMillis;
                                AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTI
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        AutoPageTraceHelper.LIZ();
                                    }
                                });
                            }
                            AsyncEventManager.getInstance().post(new RunnableC439470H5a("activityOnCreateToViewShow", j, this.c.b));
                        }
                    }
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) weakReference.get()).getViewTreeObserver(), this.c);
        ?? r3 = new Runnable() { // from class: X.0jTL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.c != null && weakReference.get() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) weakReference.get()).getViewTreeObserver(), this.b.c);
                }
            }
        };
        this.d = r3;
        this.e.postDelayed(r3, this.f);
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (!(activity instanceof MainActivity) && this.g) {
            try {
                LIZ(activity);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.tra2.PageTimeMonitor", "com_bytedance_apm_trace_PageTimeMonitor__onActivityCreated$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
