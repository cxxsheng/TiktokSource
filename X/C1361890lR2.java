package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361890lR2 implements Application.ActivityLifecycleCallbacks {
    public boolean a;
    public final /* synthetic */ SearchBackServiceImpl b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public C1361890lR2(SearchBackServiceImpl searchBackServiceImpl) {
        this.b = searchBackServiceImpl;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C969510bEA<C1230950i1q> c969510bEA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((activity instanceof AmeActivity) || (activity instanceof FragmentActivity)) && (c969510bEA = this.b.LIZLLL) != null) {
            c969510bEA.LIZ(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0lR5, androidx.activity.OnBackPressedCallback] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResumed(final android.app.Activity r8) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1361890lR2.onActivityResumed(android.app.Activity):void");
    }
}
