package X;

import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.privacy.av.universal.observer.PrivacyDetectBackgroundObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0nqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454360nqB {
    public static final /* synthetic */ int LJ = 0;
    public C1454370nqC LIZ;
    public C1454390nqE LIZIZ;
    public PrivacyDetectBackgroundObserver LIZJ;
    public FragmentActivity LIZLLL;

    public final void LIZIZ() {
        Unit unit;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Application applicationLIZ;
        try {
            C1454370nqC c1454370nqC = this.LIZ;
            if (c1454370nqC != null && (applicationLIZ = C442650HHg.LIZ()) != null) {
                applicationLIZ.unregisterActivityLifecycleCallbacks(c1454370nqC.LIZIZ);
            }
            C1454390nqE c1454390nqE = this.LIZIZ;
            if (c1454390nqE != null && (fragmentActivity = this.LIZLLL) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                supportFragmentManager.unregisterFragmentLifecycleCallbacks(c1454390nqE);
            }
            PrivacyDetectBackgroundObserver privacyDetectBackgroundObserver = this.LIZJ;
            if (privacyDetectBackgroundObserver != null) {
                Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
                C1887107Ko.LIZ().LIZIZ((InterfaceC1269100j1N) privacyDetectBackgroundObserver.LIZIZ.getValue());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.pri15", "stoandrel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0nqE, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks, java.lang.Object] */
    public final void LIZ(FragmentActivity fragmentActivity) {
        FragmentManager supportFragmentManager;
        try {
            this.LIZLLL = fragmentActivity;
            PrivacyDetectBackgroundObserver privacyDetectBackgroundObserver = new PrivacyDetectBackgroundObserver();
            if (!privacyDetectBackgroundObserver.LIZ) {
                privacyDetectBackgroundObserver.LIZ = true;
                Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
                C1887107Ko.LIZ().LIZ((InterfaceC1269100j1N) privacyDetectBackgroundObserver.LIZIZ.getValue());
            }
            this.LIZJ = privacyDetectBackgroundObserver;
            C1454370nqC c1454370nqC = new C1454370nqC();
            if (!c1454370nqC.LIZ) {
                c1454370nqC.LIZ = true;
                Application applicationLIZ = C442650HHg.LIZ();
                if (applicationLIZ != null) {
                    applicationLIZ.registerActivityLifecycleCallbacks(c1454370nqC.LIZIZ);
                }
            }
            this.LIZ = c1454370nqC;
            ?? r1 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0nqE
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentResumed(FragmentManager fm, final Fragment fragment) throws JSONException {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    super.onFragmentResumed(fm, fragment);
                    View view = fragment.getView();
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0nqF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1454620nqb.LIZ(fragment, "rule_tag_new_fragment_appear");
                            }
                        });
                    }
                    if (!Intrinsics.areEqual("com.bytedance.ies.sdk.widgets.WidgetManager", fragment.getTag())) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", "resume");
                        jSONObject.put("fragment_name", fragment.getClass().getName());
                        jSONObject.put("privacy_tag", "AudioAndVideoPrivacy");
                        String tag = fragment.getTag();
                        if (tag != null) {
                            jSONObject.put("fragment_tag", tag);
                        }
                        C299160BhH.LIZ("fragment_appear", jSONObject);
                    }
                }

                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentCreated(FragmentManager fm, Fragment fragment, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(fm, "fm");
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    super.onFragmentCreated(fm, fragment, bundle);
                    C1454620nqb.LIZ(fragment, "rule_tag_live_end_broadcast");
                }
            };
            if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != 0) {
                supportFragmentManager.registerFragmentLifecycleCallbacks(r1, true);
            }
            this.LIZIZ = r1;
            Result.m1866constructorimpl(r1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pri.av.uni1.pri15", "st", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
