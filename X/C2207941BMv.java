package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.ui.lazy.LazyAdapterOptExperiment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207941BMv extends LazyFragmentPagerAdapter {
    public final /* synthetic */ C2207971BMy a;

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final boolean callVisibleHintWhenCurrentNull() {
        return !LazyAdapterOptExperiment.LIZ();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a.LIZJ.LIZ.LIZJ).size();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        C1BQV c1bqv;
        String strTabId;
        if (!C2250271Cve.LIZIZ.LJJII()) {
            return super.getItemId(i);
        }
        C2207911BMs c2207911BMsLIZIZ = this.a.LIZJ.LIZ.LIZIZ(i);
        C1BN7 c1bn7 = null;
        if (c2207911BMsLIZIZ != null) {
            c1bn7 = c2207911BMsLIZIZ.LJI;
        }
        if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null && (strTabId = c1bqv.tabId()) != null) {
            i = strTabId.hashCode();
        }
        return i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object fragment) {
        C1BQV c1bqv;
        WeakReference<Fragment> weakReference;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!C2250271Cve.LIZIZ.LJJII()) {
            return super.getItemPosition(fragment);
        }
        if (!(fragment instanceof Fragment)) {
            fragment = null;
        }
        if (fragment == null) {
            return -2;
        }
        int i = 0;
        for (C2207911BMs c2207911BMs : this.a.LIZJ.LIZ.LIZJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1BN7 c1bn7 = c2207911BMs.LJI;
            if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null && (weakReference = c1bqv.a.LIZJ) != null && (fragment2 = weakReference.get()) != null && Intrinsics.areEqual(fragment2, fragment)) {
                return i;
            }
            i = i2;
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2207941BMv(C2207971BMy c2207971BMy, FragmentManager fm) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = c2207971BMy;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("instantiateItem, position ");
        sb.append(i);
        sb.append(", container: ");
        sb.append(container);
        sb.append(", ");
        sb.append(objInstantiateItem);
        c1bnp.LIZLLL("CommonTabManager", StringBuilderCache.release(sb));
        return objInstantiateItem;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final Fragment getItem(int i, ViewGroup viewGroup) {
        Object obj;
        Fragment fragment;
        C2207911BMs c2207911BMsLIZIZ = this.a.LIZJ.LIZ.LIZIZ(i);
        final C1BQV c1bqv = null;
        if (c2207911BMsLIZIZ != null) {
            obj = c2207911BMsLIZIZ.LJI;
        } else {
            obj = null;
        }
        if (obj instanceof C1BQV) {
            c1bqv = (C1BQV) obj;
        }
        if (c1bqv == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("position ");
            sb.append(i);
            sb.append(", itab null.");
            ALog.e("CommonTabManager", StringBuilderCache.release(sb));
            return new Fragment();
        }
        WeakReference<Fragment> weakReference = c1bqv.a.LIZJ;
        if (weakReference != null && (fragment = weakReference.get()) != null) {
            return fragment;
        }
        final Fragment fragment2 = c1bqv.fragment();
        C2207971BMy c2207971BMy = this.a;
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("position ");
        sb2.append(i);
        sb2.append(", tabId ");
        sb2.append(c2207911BMsLIZIZ.LIZ);
        sb2.append(", create fragment: ");
        sb2.append(fragment2);
        c1bnp.LIZLLL("CommonTabManager", StringBuilderCache.release(sb2));
        c1bqv.a.LIZJ = new WeakReference<>(fragment2);
        Iterator it = ((ArrayList) c2207971BMy.LJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC2207921BMt) it.next()).LJFF(fragment2);
        }
        fragment2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1BMu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                C1BNP c1bnp2 = C1BNP.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onDestroy, ");
                sb3.append(fragment2);
                sb3.append('.');
                c1bnp2.LIZLLL("CommonTabManager", StringBuilderCache.release(sb3));
                c1bqv.a.LIZJ = null;
            }
        });
        return fragment2;
    }
}
