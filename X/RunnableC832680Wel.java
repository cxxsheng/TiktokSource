package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* renamed from: X.0Wel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC832680Wel implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Fragment a;

    public RunnableC832680Wel(Fragment fragment) {
        this.a = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set<Map.Entry<View, Integer>> setEntrySet;
        List listSortedWith;
        WeakHashMap<View, Integer> weakHashMap = C832690Wem.LIZJ.get(this.a);
        if (weakHashMap != null && (setEntrySet = weakHashMap.entrySet()) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: X.02CE
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Map.Entry) t2).getValue(), (Integer) ((Map.Entry) t3).getValue());
            }
        })) != null) {
            Iterator it = listSortedWith.iterator();
            while (it.hasNext()) {
                try {
                    ((View) ((Map.Entry) it.next()).getKey()).requestLayout();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.LayoutObserver$requestLayout$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
