package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230970i1s {
    public static Class<? extends FragmentActivity> LIZ;
    public static ViewModelStore LIZIZ;

    static {
        ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new C1230990i1u() { // from class: X.0i1t
            @Override // X.C1230990i1u, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (!(activity instanceof FragmentActivity)) {
                    return;
                }
                Class<? extends FragmentActivity> cls = C1230970i1s.LIZ;
                if (cls != null && cls.isAssignableFrom(activity.getClass())) {
                    C857520Xdj c857520Xdj = C857520Xdj.LIZ;
                    ViewModelStore viewModelStore = C1230970i1s.LIZIZ;
                    c857520Xdj.getClass();
                    C857520Xdj.LIZJ((FragmentActivity) activity, viewModelStore);
                }
                C1230970i1s.LIZ = null;
                C1230970i1s.LIZIZ = null;
            }
        });
    }

    public static void LIZ(FragmentActivity curActivity, Class launchActivity) {
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        Intrinsics.checkNotNullParameter(launchActivity, "launchActivity");
        LIZ = launchActivity;
        C857520Xdj.LIZ.getClass();
        LIZIZ = ((C817040Vud) C857520Xdj.LJ(curActivity, null, false).get("CrossActivityViewModelContainer", C817040Vud.class)).a;
    }

    public static void LIZIZ(Class launchActivity, Fragment curFragment) {
        Intrinsics.checkNotNullParameter(curFragment, "curFragment");
        Intrinsics.checkNotNullParameter(launchActivity, "launchActivity");
        LIZ = launchActivity;
        C857520Xdj.LIZ.getClass();
        LIZIZ = ((C817040Vud) C857520Xdj.LIZLLL(curFragment, null, false).get("CrossActivityViewModelContainer", C817040Vud.class)).a;
    }
}
