package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176520gc3 implements InterfaceC1178290geu, ViewPager.OnPageChangeListener, ByteXGenericLifecycleObserver {
    public final C1176490gc0 a;
    public final C1178280get b;
    public final Map<String, String> c;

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
        C1178280get c1178280get;
        Lazy<SearchLogIdListenInterceptor> lazy = SearchLogIdListenInterceptor.c;
        SearchLogIdListenInterceptor searchLogIdListenInterceptorLIZ = C1176530gc4.LIZ();
        if (searchLogIdListenInterceptorLIZ != null && (c1178280get = this.b) != null) {
            searchLogIdListenInterceptorLIZ.a.remove(c1178280get);
        }
        WeakReference<ViewPager> weakReference = this.a.d;
        if (weakReference != null && (viewPager = weakReference.get()) != null) {
            viewPager.removeOnPageChangeListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() {
        /*
            r2 = this;
            kotlin.Lazy<com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor> r0 = com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor.c
            com.ss.android.ugc.aweme.search.network.SearchLogIdListenInterceptor r0 = X.C1176530gc4.LIZ()
            if (r0 == 0) goto L11
            X.0get r1 = r2.b
            if (r1 == 0) goto L11
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<X.0geu> r0 = r0.a
            r0.add(r1)
        L11:
            X.0gc0 r0 = r2.a
            java.lang.ref.WeakReference<androidx.viewpager.widget.ViewPager> r0 = r0.d
            if (r0 == 0) goto L22
            java.lang.Object r0 = r0.get()
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            if (r0 == 0) goto L22
            r0.addOnPageChangeListener(r2)
        L22:
            X.0gc0 r0 = r2.a
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r1 = r0.a
            if (r1 == 0) goto L46
            java.lang.ref.WeakReference<androidx.viewpager.widget.ViewPager> r0 = r0.d
            if (r0 == 0) goto L44
            java.lang.Object r0 = r0.get()
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            if (r0 == 0) goto L44
            int r0 = r0.getCurrentItem()
        L38:
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r1.al1(r0)
            if (r0 == 0) goto L46
            java.lang.String r0 = r0.tabType
        L40:
            r2.LIZ(r0)
            return
        L44:
            r0 = -1
            goto L38
        L46:
            r0 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1176520gc3.onStart():void");
    }

    public C1176520gc3(C1176490gc0 searchCustomCrashInfoHelper) {
        Intrinsics.checkNotNullParameter(searchCustomCrashInfoHelper, "searchCustomCrashInfoHelper");
        this.a = searchCustomCrashInfoHelper;
        this.b = new C1178280get(this);
        this.c = new LinkedHashMap();
    }

    public final void LIZ(String str) {
        if (str == null) {
            return;
        }
        String str2 = (String) ((LinkedHashMap) this.c).get(str);
        if (str2 == null) {
            str2 = "";
        }
        Npth.addTag("search_tab_newest_log_id", str2);
        C1176490gc0.e.put("search_tab_newest_log_id", str2);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String str;
        TabFeedModel tabFeedModelAl1;
        TabFeedManager tabFeedManager = this.a.a;
        if (tabFeedManager != null && (tabFeedModelAl1 = tabFeedManager.al1(i)) != null) {
            str = tabFeedModelAl1.tabType;
        } else {
            str = null;
        }
        LIZ(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    @Override // X.InterfaceC1178290geu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResponse(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            if (r3 == 0) goto L32
            X.0gc0 r0 = r2.a
            com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager r1 = r0.a
            if (r1 == 0) goto L35
            java.lang.ref.WeakReference<androidx.viewpager.widget.ViewPager> r0 = r0.d
            if (r0 == 0) goto L33
            java.lang.Object r0 = r0.get()
            androidx.viewpager.widget.ViewPager r0 = (androidx.viewpager.widget.ViewPager) r0
            if (r0 == 0) goto L33
            int r0 = r0.getCurrentItem()
        L18:
            com.ss.android.ugc.aweme.framework.tab.TabFeedModel r0 = r1.al1(r0)
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.tabType
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L32
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.c
            if (r4 != 0) goto L2c
            java.lang.String r4 = ""
        L2c:
            r0.put(r3, r4)
            r2.LIZ(r3)
        L32:
            return
        L33:
            r0 = -1
            goto L18
        L35:
            r0 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1176520gc3.onResponse(java.lang.String, java.lang.String):void");
    }
}
