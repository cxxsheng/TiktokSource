package X;

import Y.AObjectS487S0100000_4;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.experiment.VideoDetailLazyDelayAB;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.TDViewHelper;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EYU, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EYU<T, V> extends AbstractC1674020tYT implements C1EYY<T, V>, C1EYJ, C1EYI {
    public final C2287301EYb a;
    public final Context b;
    public final int c;
    public int f;
    public InterfaceC1232190i3q h;
    public final SparseArray<C1EYW<T, V>> d = new SparseArray<>();
    public boolean e = true;
    public boolean g = false;

    @Override // X.C1EYJ
    public final void LJIIJJI() {
        this.g = false;
    }

    @Override // X.C1EYJ
    public final void LJIJI() {
        this.g = true;
    }

    public abstract boolean LJJIIJ(int i, View view);

    public abstract int LJJIIZ(View view);

    public abstract View LJJIJIIJI(int i, int i2, View view, ViewGroup viewGroup);

    public boolean LJJIJIIJIL() {
        return false;
    }

    public void LJJIJIL(View view) {
    }

    public void LJJIJL(Object obj) {
    }

    public abstract int getItemViewType(int i);

    public void unbindView(View view) {
    }

    public final void LJJIII() {
        C2287301EYb c2287301EYb = this.a;
        int i = 0;
        while (true) {
            LinkedList<Object>[] linkedListArr = c2287301EYb.LIZIZ;
            if (i >= linkedListArr.length) {
                break;
            }
            LinkedList<Object> linkedList = linkedListArr[i];
            if (linkedList != null && !linkedList.isEmpty()) {
                Iterator<Object> it = linkedList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next != null) {
                        c2287301EYb.LJ(i, next, true);
                    }
                }
                linkedList.clear();
            }
            i++;
        }
        c2287301EYb.LIZLLL.clear();
        if (c2287301EYb.LJIIIIZZ != null) {
            c2287301EYb.LJ(c2287301EYb.LJIIIZ, c2287301EYb.LJIIIIZZ, true);
        }
        c2287301EYb.LJIIIIZZ = null;
        c2287301EYb.LJIIIZ = -1;
        c2287301EYb.LJIIJ.clear();
    }

    public final void LJJIJLIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause cancelLazyPreload count: ");
        sb.append(this.d.size());
        CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb));
        this.e = false;
        for (int i = 0; i < this.d.size(); i++) {
            C1EYW<T, V> c1eywValueAt = this.d.valueAt(i);
            c1eywValueAt.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lazy cancelPreload: ");
            sb2.append(c1eywValueAt.LIZ);
            CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb2));
            TimonTransmit.android_view_View_removeCallbacks(c1eywValueAt.LIZLLL, c1eywValueAt.LJIIJ);
            c1eywValueAt.LJIIIIZZ = false;
            c1eywValueAt.LJIIIZ = false;
        }
    }

    @Override // X.C1EYI
    public final void LJIIL(C2236171CXk c2236171CXk) {
        this.h = c2236171CXk;
    }

    public final int LJJIIZI(Object obj) {
        if (((AbstractFeedAdapter) this).C && (obj instanceof C1EYW)) {
            return ((C1EYW) obj).LIZIZ;
        }
        return LJJIIZ((View) obj);
    }

    public int LJJIJ(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType >= 0 && itemViewType < this.c) {
            return itemViewType;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemViewType must return a number which is form 0 to ");
        sb.append(this.c - 1);
        CrashlyticsWrapper.catchException(new Exception(StringBuilderCache.release(sb)));
        return 0;
    }

    public final void LJJIZ(View view) {
        if (view == null) {
            return;
        }
        int iLJJIIZI = LJJIIZI(view);
        C2287301EYb c2287301EYb = this.a;
        LinkedList<View> linkedList = c2287301EYb.LJIIJJI.get(iLJJIIZI);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            c2287301EYb.LJIIJJI.put(iLJJIIZI, linkedList);
        }
        linkedList.add(view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractFeedAdapter abstractFeedAdapter = (AbstractFeedAdapter) this;
        if (abstractFeedAdapter.C) {
            if (C216100lg.LIZ) {
                int i = 1;
                int size = this.d.size() - 1;
                while (size >= 0) {
                    C1EYW<T, V> c1eywValueAt = this.d.valueAt(size);
                    if (c1eywValueAt.LJIIIIZZ && this.e) {
                        Lazy lazy = VideoDetailLazyDelayAB.LIZ;
                        c1eywValueAt.LIZLLL(i * ((Number) VideoDetailLazyDelayAB.LIZ.getValue()).longValue(), viewGroup);
                    }
                    c1eywValueAt.LJIIIIZZ = false;
                    size--;
                    i++;
                }
            } else {
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    this.d.valueAt(i2).LIZLLL(abstractFeedAdapter.D, viewGroup);
                }
            }
        }
        C2287301EYb c2287301EYb = this.a;
        for (int i3 = 0; i3 < c2287301EYb.LJIIJJI.size(); i3++) {
            LinkedList<View> linkedListValueAt = c2287301EYb.LJIIJJI.valueAt(i3);
            if (linkedListValueAt != null && !linkedListValueAt.isEmpty()) {
                Iterator<View> it = linkedListValueAt.iterator();
                while (it.hasNext()) {
                    View next = it.next();
                    if (next != null) {
                        boolean z = TDViewHelper.LIZ;
                        try {
                            Method value = TDViewHelper.LIZIZ.getValue();
                            if (value != null) {
                                value.invoke(next, new Object[0]);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.td", "dis2det2fwi", "java/lang/Exception", ProfileManager.VERSION);
                            TDViewHelper.LIZ = false;
                        }
                        c2287301EYb.LIZJ(c2287301EYb.LJIIJJI.keyAt(i3), next);
                    }
                }
                linkedListValueAt.clear();
            }
        }
    }

    @Override // X.C1EYY
    public final void LJ(View view, ViewGroup viewGroup) {
        C1700920uFr.LIZ("destroyItem removeView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
    }

    @Override // X.C1EYY
    public final void LJII(int i, View view) {
        LJJIJIL(view);
        this.d.remove(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        if (((AbstractFeedAdapter) this).C) {
            if (((C1EYW) obj).LIZLLL == view) {
                return true;
            }
            return false;
        }
        if (view == obj) {
            return true;
        }
        return false;
    }

    public static void LJJIFFI(View view, ViewGroup viewGroup) {
        if (view.getParent() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view.getParent(), view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.mul20", "avtcon4", "java/lang/Exception", ProfileManager.VERSION);
                C1700910uFq c1700910uFq = C1700910uFq.LIZ;
                AObjectS487S0100000_4 aObjectS487S0100000_4 = new AObjectS487S0100000_4(e, 3);
                c1700910uFq.getClass();
                C1700910uFq.LIZ(aObjectS487S0100000_4);
                ExceptionMonitor.ensureNotReachHere(e);
                CrashlyticsWrapper.catchException(e);
            }
        }
        if (view.getParent() != viewGroup) {
            viewGroup.addView(view);
        }
    }

    public final void LJJIL(Object obj, boolean z) {
        if (z) {
            int iLJJIIZI = LJJIIZI(obj);
            C2287301EYb c2287301EYb = this.a;
            if (c2287301EYb.LJIIIIZZ != null) {
                c2287301EYb.LIZJ(c2287301EYb.LJIIIZ, c2287301EYb.LJIIIIZZ);
            }
            c2287301EYb.LJIIIIZZ = obj;
            c2287301EYb.LJIIIZ = iLJJIIZI;
            return;
        }
        this.a.LIZJ(LJJIIZI(obj), obj);
    }

    public final void LJJII(int i, VerticalViewPager verticalViewPager) {
        C1EYW<T, V> c1eyw = this.d.get(i);
        if (c1eyw != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1eyw.LIZIZ(verticalViewPager);
            c1eyw.LIZ = i;
            c1eyw.LIZJ.LJIJJ(c1eyw);
            LJJIJIL(c1eyw.LIZ());
            this.d.remove(i);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkWhetherNeedAttach() isSyncLoad, position: ");
            sb.append(i);
            CrashlyticsWrapper.log(4, "LazyItem", StringBuilderCache.release(sb));
            ((AbstractFeedAdapter) this).LIZLLL(i, jCurrentTimeMillis2 - jCurrentTimeMillis, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object instantiateItem(android.view.ViewGroup r12, int r13) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1EYU.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    public C1EYU(Context context, int i, String str) {
        this.b = context;
        this.c = i;
        C2287301EYb c2287301EYb = new C2287301EYb(i, str);
        this.a = c2287301EYb;
        c2287301EYb.LJ = new InterfaceC2287331EYe() { // from class: X.1EYZ
            @Override // X.InterfaceC2287331EYe
            public final void LIZ(Object obj) {
                this.LIZ.LJJIJL(obj);
            }
        };
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup container, int i, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            FeedCommonLogger.LIZ.i("MultiTypePagerAdapter", "destroyItem() " + i + " object=" + obj.hashCode());
            boolean z = true;
            if (((AbstractFeedAdapter) this).C) {
                C1EYW c1eyw = (C1EYW) obj;
                Intrinsics.checkNotNullParameter(container, "container");
                c1eyw.LIZ = -1;
                c1eyw.LIZJ.LJ(c1eyw.LIZLLL, container);
                TimonTransmit.android_view_View_removeCallbacks(container, c1eyw.LJIIJ);
                if (this.d.get(i) == obj) {
                    this.d.remove(i);
                    CrashlyticsWrapper.log(4, "MultiTypePagerAdapter", "destroyItem(): destroy unattached lazy item " + i);
                } else {
                    unbindView(c1eyw.LIZ());
                    CrashlyticsWrapper.log(4, "MultiTypePagerAdapter", "destroyItem(): destroy lazy item " + i);
                }
                if (i != this.f) {
                    z = false;
                }
                LJJIL(obj, z);
                return;
            }
            if (LJJIJIIJIL() && TDViewHelper.LIZ((View) obj, container)) {
                unbindView((View) obj);
                LJJIZ((View) obj);
                return;
            }
            View view = (View) obj;
            LJ(view, container);
            unbindView(view);
            if (i != this.f) {
                z = false;
            }
            LJJIL(obj, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.mul20", "desit", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.f = i;
        if (((AbstractFeedAdapter) this).C && obj != null && this.d.get(i) == obj) {
            C1EYW<T, V> c1eyw = (C1EYW) obj;
            try {
                CrashlyticsWrapper.log(4, "LazyItem", "setPrimaryItem(): instantiate lazy=" + i + " type=" + c1eyw.LIZIZ);
                c1eyw.LIZIZ(viewGroup);
                c1eyw.LIZ = i;
                c1eyw.LIZJ.LJIJJ(c1eyw);
                LJJIJIL(c1eyw.LIZ());
                this.d.remove(i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.mul20", "sepri5it", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "LazyItem", "position=" + i + ", itemType=" + c1eyw.LIZIZ + ", containerChildCount=" + c1eyw.LIZLLL.getChildCount());
                CrashlyticsWrapper.logException(th);
                throw th;
            }
        }
    }
}
