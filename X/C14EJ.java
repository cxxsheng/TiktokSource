package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;

/* renamed from: X.14EJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14EJ {
    public static C14EO LIZ() {
        FragmentActivity fragmentActivity;
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if (mainActivityLifecycleOwner instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner;
        } else {
            fragmentActivity = null;
        }
        C1AS2 c1as2 = C1AS2.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get mainActivityLifeCycle ");
        sb.append(fragmentActivity);
        c1as2.LIZLLL("FeedTabGuideVM", StringBuilderCache.release(sb));
        if (fragmentActivity == null) {
            return null;
        }
        return (C14EO) ViewModelProviders.of(fragmentActivity).get(C14EO.class);
    }
}
