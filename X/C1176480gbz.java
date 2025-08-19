package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176480gbz implements ViewPager.OnPageChangeListener, ByteXGenericLifecycleObserver {
    public final C1176490gc0 a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        ViewPager viewPager;
        WeakReference<ViewPager> weakReference = this.a.d;
        if (weakReference != null && (viewPager = weakReference.get()) != null) {
            viewPager.removeOnPageChangeListener(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        int currentItem;
        ViewPager viewPager;
        ViewPager viewPager2;
        WeakReference<ViewPager> weakReference = this.a.d;
        if (weakReference != null && (viewPager2 = weakReference.get()) != null) {
            viewPager2.addOnPageChangeListener(this);
        }
        WeakReference<ViewPager> weakReference2 = this.a.d;
        if (weakReference2 != null && (viewPager = weakReference2.get()) != null) {
            currentItem = viewPager.getCurrentItem();
        } else {
            currentItem = -1;
        }
        LIZ(currentItem);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        LIZ(i);
    }

    public C1176480gbz(C1176490gc0 searchCustomCrashInfoHelper) {
        Intrinsics.checkNotNullParameter(searchCustomCrashInfoHelper, "searchCustomCrashInfoHelper");
        this.a = searchCustomCrashInfoHelper;
    }

    public final void LIZ(int i) {
        String str;
        TabFeedModel tabFeedModelAl1;
        TabFeedManager tabFeedManager = this.a.a;
        if (tabFeedManager == null || (tabFeedModelAl1 = tabFeedManager.al1(i)) == null || (str = tabFeedModelAl1.tabType) == null) {
            str = "";
        }
        Npth.addTag("search_tab_type", str);
        C1176490gc0.e.put("search_tab_type", str);
    }
}
