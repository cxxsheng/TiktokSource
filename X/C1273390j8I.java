package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273390j8I implements InterfaceC1273440j8N {
    public final InterfaceC1273430j8M LIZIZ;
    public volatile C1273400j8J LIZLLL;
    public final ConcurrentHashMap<Integer, C1273400j8J> LIZJ = new ConcurrentHashMap<>();
    public WeakReference<Activity> LJ = new WeakReference<>(null);

    public final void LIZJ(int i) {
        C1273400j8J c1273400j8J = this.LIZLLL;
        if (c1273400j8J != null) {
            c1273400j8J.LJII = i;
        }
    }

    public C1273390j8I(InterfaceC1273430j8M interfaceC1273430j8M) {
        this.LIZIZ = interfaceC1273430j8M;
    }

    public final void LIZIZ(Activity activity, Fragment fragment) {
        C1273400j8J c1273400j8J;
        if ((activity == null && (activity = this.LJ.get()) == null) || (c1273400j8J = this.LIZJ.get(Integer.valueOf(activity.hashCode()))) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1273420j8L c1273420j8L = c1273400j8J.LJI;
        if (c1273420j8L != null) {
            c1273420j8L.LIZ(true);
        }
        ArrayList arrayList = new ArrayList();
        for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
            arrayList.add(0, parentFragment);
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "#", null, null, 0, null, new ALambdaS911S0100000_27(c1273400j8J, 6), 30, null);
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "#", null, null, 0, null, new ALambdaS911S0100000_27(c1273400j8J, 7), 30, null);
        C1273420j8L c1273420j8L2 = (C1273420j8L) ((ConcurrentHashMap) c1273400j8J.LJFF).get(Integer.valueOf(fragment.hashCode()));
        if (c1273420j8L2 == null) {
            c1273420j8L2 = new C1273420j8L("", "", c1273400j8J.LIZLLL);
        }
        Intrinsics.checkNotNullParameter(strJoinToString$default, "<set-?>");
        c1273420j8L2.LIZIZ = strJoinToString$default;
        Intrinsics.checkNotNullParameter(strJoinToString$default2, "<set-?>");
        c1273420j8L2.LIZJ = strJoinToString$default2;
        c1273420j8L2.LIZ(false);
        c1273400j8J.LJI = c1273420j8L2;
        String msg = Intrinsics.stringPlus("onFragmentChanged cost time: ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void LIZ(int i, int i2, String fullName, String simpleName) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        C1273400j8J c1273400j8J = this.LIZLLL;
        if (c1273400j8J != null) {
            if (i2 == 0) {
                if (!c1273400j8J.LJIIIIZZ.containsKey(Integer.valueOf(c1273400j8J.hashCode()))) {
                    c1273400j8J.LJIIIIZZ.put(Integer.valueOf(i), new C1273410j8K(fullName, simpleName, c1273400j8J.LIZLLL));
                }
                C1273410j8K c1273410j8K = c1273400j8J.LJIIIIZZ.get(Integer.valueOf(i));
                if (c1273410j8K != null) {
                    c1273410j8K.LIZ(false);
                }
                c1273400j8J.LJIIJ++;
            } else {
                C1273410j8K c1273410j8K2 = c1273400j8J.LJIIIIZZ.get(Integer.valueOf(i));
                if (c1273410j8K2 != null) {
                    c1273410j8K2.LIZ(true);
                }
                c1273400j8J.LJIIJ--;
            }
            Set<Map.Entry<Integer, C1273410j8K>> setEntrySet = c1273400j8J.LJIIIIZZ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "dialogSceneMap.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!((C1273460j8P) entry.getValue()).LIZ) {
                    c1273400j8J.LJIIIZ = (C1273410j8K) entry.getValue();
                }
            }
            if (c1273400j8J.LJIIJ == 0) {
                c1273400j8J.LJIIIZ = null;
            }
        }
    }
}
