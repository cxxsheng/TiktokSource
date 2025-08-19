package X;

import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283770AxY implements LifecycleEventObserver {
    public final SparseArray<LiveSubMultiTabFeedFragment> a = new SparseArray<>();

    public final void LIZ(int i, String uniqueLabel) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(uniqueLabel, "uniqueLabel");
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment = this.a.get(i);
        if (liveSubMultiTabFeedFragment != null && (lifecycle = liveSubMultiTabFeedFragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.a.remove(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFragment called, total:");
        sb.append(this.a.size());
        sb.append(", key:");
        sb.append(uniqueLabel);
        sb.append(", ");
        sb.append(liveSubMultiTabFeedFragment);
        sb.append(", position:");
        sb.append(i);
        C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner owner, Lifecycle.Event event) {
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment;
        String strTV;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment2;
        String strTV2;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment3;
        String strTV3;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment4;
        String strTV4;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment5;
        String strTV5;
        LiveSubMultiTabFeedFragment liveSubMultiTabFeedFragment6;
        String strTV6;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        String str = "";
        switch (C277720Ann.LIZ[event.ordinal()]) {
            case 1:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment6 = (LiveSubMultiTabFeedFragment) owner) != null && (strTV6 = liveSubMultiTabFeedFragment6.TV()) != null) {
                    str = strTV6;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCreate called, key:");
                sb.append(str);
                sb.append(", ");
                sb.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb));
                return;
            case 2:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment5 = (LiveSubMultiTabFeedFragment) owner) != null && (strTV5 = liveSubMultiTabFeedFragment5.TV()) != null) {
                    str = strTV5;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onStart called, key:");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb2));
                return;
            case 3:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment4 = (LiveSubMultiTabFeedFragment) owner) != null && (strTV4 = liveSubMultiTabFeedFragment4.TV()) != null) {
                    str = strTV4;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onResume called, key:");
                sb3.append(str);
                sb3.append(", ");
                sb3.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb3));
                return;
            case 4:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment3 = (LiveSubMultiTabFeedFragment) owner) != null && (strTV3 = liveSubMultiTabFeedFragment3.TV()) != null) {
                    str = strTV3;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onPause called, key:");
                sb4.append(str);
                sb4.append(", ");
                sb4.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb4));
                return;
            case 5:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment2 = (LiveSubMultiTabFeedFragment) owner) != null && (strTV2 = liveSubMultiTabFeedFragment2.TV()) != null) {
                    str = strTV2;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onStop called, key:");
                sb5.append(str);
                sb5.append(", ");
                sb5.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb5));
                return;
            case 6:
                if ((owner instanceof LiveSubMultiTabFeedFragment) && (liveSubMultiTabFeedFragment = (LiveSubMultiTabFeedFragment) owner) != null && (strTV = liveSubMultiTabFeedFragment.TV()) != null) {
                    str = strTV;
                }
                owner.getLifecycle().removeObserver(this);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("onDestroy, total:");
                sb6.append(this.a.size());
                sb6.append(", key: ");
                sb6.append(str);
                sb6.append(", ");
                sb6.append(owner);
                C932530aGW.LIZ("LiveSubMultiTabPageStateManager", StringBuilderCache.release(sb6));
                return;
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
