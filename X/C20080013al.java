package X;

import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ss.android.ugc.aweme.simreporterdt.merge.SimMergeAntiLostManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import org.json.JSONObject;

/* renamed from: X.13al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080013al implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ C20075413a1 a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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

    public C20080013al(C20075413a1 c20075413a1) {
        this.a = c20075413a1;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C20059413Tx.LJI().execute(new ARunnableS376S0100000_40(this, 31));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C20059413Tx.LJI().execute(new Runnable() { // from class: X.13aC
            @Override // java.lang.Runnable
            public final void run() {
                C20080013al c20080013al = this.a;
                c20080013al.getClass();
                if (PlayerSettingCenter.INSTANCE.getMinReportPlaySession() > 0) {
                    c20080013al.a.getClass();
                    C20075413a1.LJII();
                    return;
                }
                C20075413a1.LIZIZ().getClass();
                C20075413a1.LJIIIZ();
                SimMergeAntiLostManager simMergeAntiLostManager = C20075413a1.LIZIZ;
                for (String str : simMergeAntiLostManager.LIZJ.keySet()) {
                    JSONObject jSONObject = simMergeAntiLostManager.LIZJ.get(str);
                    if (jSONObject != null && jSONObject.length() != 0) {
                        simMergeAntiLostManager.LJFF(SimMergeAntiLostManager.EventName.OnePlay, str, jSONObject);
                    }
                }
                for (String str2 : simMergeAntiLostManager.LIZIZ.keySet()) {
                    JSONObject jSONObject2 = simMergeAntiLostManager.LIZIZ.get(str2);
                    if (jSONObject2 != null && jSONObject2.length() != 0) {
                        simMergeAntiLostManager.LJFF(SimMergeAntiLostManager.EventName.PlaySessionEvents, str2, jSONObject2);
                    }
                }
            }
        });
    }
}
