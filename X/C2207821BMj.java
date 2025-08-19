package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.tab.ab.HomePageTabDefaultDataChangeExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2207821BMj extends C1BQV {
    public final C2207411BKu c;

    @Override // X.C1BQV, X.C1BN7
    public void LIZ(Bundle bundle) {
    }

    @Override // X.C1BQV
    public final boolean LJJJJLI() {
        return true;
    }

    @Override // X.C1BQV, X.C1BN7
    public Fragment fragment() {
        C2207841BMl c2207841BMl = new C2207841BMl();
        LJJLIIIIJ(c2207841BMl);
        return c2207841BMl;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        C1BN7 c1bn7;
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null && (c1bn7 = c2207911BMsLIZ.LJI) != null) {
            return c1bn7.isDarkMode();
        }
        return true;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean l3() {
        C1BN7 c1bn7;
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null && (c1bn7 = c2207911BMsLIZ.LJI) != null) {
            return c1bn7.l3();
        }
        return isDarkMode();
    }

    @Override // X.C1BQV
    public void LJJJLL(Bundle bundle) {
        this.c.LIZ.destroy();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        C1BN7 c1bn7;
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null && (c1bn7 = c2207911BMsLIZ.LJI) != null) {
            c1bn7.LJIILL(bundle);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        C1BN7 c1bn7;
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null && (c1bn7 = c2207911BMsLIZ.LJI) != null) {
            c1bn7.LJIJ(bundle);
        }
    }

    @Override // X.C1BQV
    public final void LJJJJJ(int i) {
        super.LJJJJJ(i);
        if (HomePageTabDefaultDataChangeExp.LIZ()) {
            LJJLI(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2207821BMj(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = new C2207411BKu(new C2207911BMs(tabId()));
    }

    public final void LJJLIIIIJ(C2207841BMl fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Bundle arguments = fragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("tab_id", tabId());
        fragment.setArguments(arguments);
        C2207411BKu tabManager = this.c;
        Intrinsics.checkNotNullParameter(tabManager, "tabManager");
        fragment.f4605m = tabManager;
        C2207851BMm tabChangeListener = fragment.s;
        tabManager.getClass();
        Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
        tabManager.LIZ.LJFF(tabChangeListener);
    }

    public final void LJJLI(Bundle bundle) {
        C1BNU c1bnuLJIILIIL;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ;
        C1BNU c1bnuLJIILIIL2;
        C1BNV c1bnvLIZJ2;
        List<C2208231BNy> listLIZ2;
        C1BQV c1bqv;
        boolean z = false;
        if (HomePageTabDefaultDataChangeExp.LIZ()) {
            C2208461BOv c2208461BOv = C2208461BOv.LIZ;
            C2208231BNy c2208231BNyLJIIJJI = C2208461BOv.LIZIZ().LJIIJJI(tabId());
            if (c2208231BNyLJIIJJI != null && (c1bnuLJIILIIL2 = c2208231BNyLJIIJJI.LJIILIIL()) != null && (c1bnvLIZJ2 = c1bnuLJIILIIL2.LIZJ()) != null && (listLIZ2 = c1bnvLIZJ2.LIZ()) != null) {
                List<C2207911BMs> list = this.c.LIZIZ().LIZJ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C2207911BMs) it.next()).LIZ);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                Iterator<T> it2 = listLIZ2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C1BNK) it2.next()).LIZLLL());
                }
                if (arrayList.size() == arrayList2.size()) {
                    Iterator it3 = arrayList.iterator();
                    int i = 0;
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (!Intrinsics.areEqual(next, arrayList2.get(i))) {
                            z = true;
                        }
                        i = i2;
                    }
                    if (!z) {
                        return;
                    }
                }
                C2207911BMs c2207911BMs = this.c.LIZIZ().LIZLLL;
                String str = null;
                if (c2207911BMs != null) {
                    str = c2207911BMs.LIZ;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.c.LIZIZ().LIZJ);
                C2207911BMs c2207911BMsLIZIZ = this.c.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XContainerHomeTab");
                sb.append("_bindChildNodeNew");
                c2207911BMsLIZIZ.LJ(StringBuilderCache.release(sb));
                for (C1BNK c1bnk : listLIZ2) {
                    String strLIZLLL = c1bnk.LIZLLL();
                    if (strLIZLLL != null) {
                        C2207911BMs c2207911BMsLIZ = C2207831BMk.LIZ(strLIZLLL, arrayList3);
                        if (c2207911BMsLIZ != null) {
                            C2207911BMs.LIZ(this.c.LIZIZ(), c2207911BMsLIZ);
                        } else {
                            C2207411BKu c2207411BKu = this.c;
                            Context context = this.a.LIZIZ;
                            Intrinsics.checkNotNull(context);
                            Class<C1BQV> clsLIZIZ = C8385039g.LIZIZ(c1bnk.LJFF());
                            if (clsLIZIZ == null) {
                                clsLIZIZ = C1BQV.class;
                            }
                            Intrinsics.checkNotNull(clsLIZIZ, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.api.tab.IHomeTab>");
                            C2207951BMw c2207951BMw = new C2207951BMw(clsLIZIZ);
                            c2207951BMw.LJIIJJI(c1bnk.LJFF());
                            c2207951BMw.LJIIIZ(c1bnk.LIZLLL());
                            c2207951BMw.LJIIJ(c1bnk.LJ());
                            c2207411BKu.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            c2207411BKu.LIZ.LJI(context, c2207951BMw, bundle);
                        }
                    }
                }
                Iterator it4 = CollectionsKt___CollectionsKt.subtract(arrayList3, this.c.LIZIZ().LIZJ).iterator();
                while (it4.hasNext()) {
                    C1BN7 c1bn7 = ((C2207911BMs) it4.next()).LJI;
                    if ((c1bn7 instanceof C1BQV) && (c1bqv = (C1BQV) c1bn7) != null) {
                        C1BQV.LJJIJIL(c1bqv);
                    }
                }
                this.c.LIZ.LJJZ(str);
                return;
            }
            return;
        }
        List<C2207911BMs> list2 = this.c.LIZIZ().LIZJ;
        if (list2 == null || ((ArrayList) list2).isEmpty()) {
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            C2208231BNy c2208231BNyLJIIJJI2 = C2208461BOv.LIZIZ().LJIIJJI(tabId());
            if (c2208231BNyLJIIJJI2 != null && (c1bnuLJIILIIL = c2208231BNyLJIIJJI2.LJIILIIL()) != null && (c1bnvLIZJ = c1bnuLJIILIIL.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                ArrayList arrayList4 = new ArrayList();
                for (C2208231BNy c2208231BNy : listLIZ) {
                    Class<C1BQV> clsLIZIZ2 = C8385039g.LIZIZ(c2208231BNy.LJFF());
                    if (clsLIZIZ2 == null) {
                        clsLIZIZ2 = C1BQV.class;
                    }
                    Intrinsics.checkNotNull(clsLIZIZ2, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.api.tab.IHomeTab>");
                    C2207951BMw c2207951BMw2 = new C2207951BMw(clsLIZIZ2);
                    c2207951BMw2.LJIIJJI(c2208231BNy.LJFF());
                    c2207951BMw2.LJIIIZ(c2208231BNy.LIZLLL());
                    c2207951BMw2.LJIIJ(c2208231BNy.LJ());
                    arrayList4.add(c2207951BMw2);
                }
                C2207411BKu c2207411BKu2 = this.c;
                Context context2 = this.a.LIZIZ;
                Intrinsics.checkNotNull(context2);
                c2207411BKu2.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                c2207411BKu2.LIZ.LIZIZ(context2, arrayList4, bundle);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        String str;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLeave, exitType: ");
        sb.append(exitType);
        sb.append(", tab: ");
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1btg.LIZLLL("XContainerHomeTab", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null && (c1bn7 = c2207911BMsLIZ2.LJI) != null) {
            c1bn7.LJJ(bundle, exitType);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public void LIZLLL(final String enterType, final Map params) {
        String str;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BKX.LIZIZ(params, enterType);
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterMob, enterType: ");
        sb.append(enterType);
        sb.append(", tab: ");
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1btg.LIZLLL("XContainerHomeTab", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null && (c1bn7 = c2207911BMsLIZ2.LJI) != null) {
            c1bn7.LIZLLL(enterType, params);
        } else {
            LJJIL().post(new Runnable() { // from class: X.1BMe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BN7 c1bn72;
                    C2207911BMs c2207911BMsLIZ3 = this.a.c.LIZ();
                    if (c2207911BMsLIZ3 != null && (c1bn72 = c2207911BMsLIZ3.LJI) != null) {
                        c1bn72.LIZLLL(enterType, params);
                    }
                }
            });
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public void LJI(final Bundle bundle, final String enterType) {
        String str;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnter, enterType: ");
        sb.append(enterType);
        sb.append(", tab: ");
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1btg.LIZLLL("XContainerHomeTab", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null && (c1bn7 = c2207911BMsLIZ2.LJI) != null) {
            c1bn7.LJI(bundle, enterType);
        } else {
            LJJIL().post(new Runnable() { // from class: X.1BMf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1BN7 c1bn72;
                    C2207911BMs c2207911BMsLIZ3 = this.a.c.LIZ();
                    if (c2207911BMsLIZ3 != null && (c1bn72 = c2207911BMsLIZ3.LJI) != null) {
                        c1bn72.LJI(bundle, enterType);
                    }
                }
            });
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public void LJIILIIL(String exitType, Map params) {
        String str;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BKX.LIZJ(params, exitType);
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExitMob, exitType: ");
        sb.append(exitType);
        sb.append(", tab: ");
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1btg.LIZLLL("XContainerHomeTab", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null && (c1bn7 = c2207911BMsLIZ2.LJI) != null) {
            c1bn7.LJIILIIL(exitType, params);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public void LLLILZLLLI(String refreshType, Map params) {
        String str;
        C1BN7 c1bn7;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        C1BKX.LIZLLL(params, refreshType);
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshMob, enterType: ");
        sb.append(refreshType);
        sb.append(", tab: ");
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        c1btg.LIZLLL("XContainerHomeTab", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null && (c1bn7 = c2207911BMsLIZ2.LJI) != null) {
            c1bn7.LLLILZLLLI(refreshType, params);
        }
    }
}
