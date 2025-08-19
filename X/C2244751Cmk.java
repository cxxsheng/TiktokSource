package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244751Cmk {
    public final AbstractC2244771Cmm LIZ;
    public Fragment LIZIZ;
    public final List<AbstractC786000Ulf<TabPageState>> LIZJ;

    public C2244751Cmk(AbstractC2244771Cmm componentGroup) {
        Intrinsics.checkNotNullParameter(componentGroup, "componentGroup");
        this.LIZ = componentGroup;
        this.LIZJ = CollectionsKt__CollectionsKt.mutableListOf(new C785830UlO());
    }

    public final void LIZ(final TabPageState state, final Bundle bundle, final C039G c039g) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZLLL(LIZIZ(this.LIZ.LIZ, state, false), state, false, bundle, c039g);
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.1Cml
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                try {
                    C2244751Cmk c2244751Cmk = this.a;
                    List<C0O4I<TabPageState>> listLIZIZ = c2244751Cmk.LIZIZ(c2244751Cmk.LIZ.LIZ, state, true);
                    C2244751Cmk c2244751Cmk2 = this.a;
                    TabPageState tabPageState = state;
                    Bundle bundle2 = bundle;
                    C039G c039g2 = c039g;
                    c2244751Cmk2.getClass();
                    C2244751Cmk.LIZLLL(listLIZIZ, tabPageState, true, bundle2, c039g2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.com3.ComponentDispatcher$dispatchLifeState$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void LIZJ(Fragment hostFragment, Fragment rootFragment, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        Intrinsics.checkNotNullParameter(rootFragment, "rootFragment");
        this.LIZIZ = hostFragment;
        this.LIZ.LIZ(hostFragment);
        List<AbsTabComponent> list = this.LIZ.LIZ;
        if (list != null) {
            Iterator<AbsTabComponent> it = list.iterator();
            while (it.hasNext()) {
                it.next().LJI(hostFragment, rootFragment, interfaceC2262671DaY);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List<X.0O4I<com.ss.android.ugc.aweme.profile.tab.TabPageState>>] */
    public final List<C0O4I<TabPageState>> LIZIZ(List<? extends AbsTabComponent> list, TabPageState tabPageState, boolean z) {
        List<AbstractC786000Ulf<TabPageState>> list2;
        FireFoxAwemeListFragment fireFoxAwemeListFragment;
        ?? arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbsTabComponent absTabComponent = (AbsTabComponent) it.next();
            Collection<C0O4K<TabPageState>> componentMessages = absTabComponent.getComponentMessages();
            if (componentMessages != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : componentMessages) {
                    C0O4K c0o4k = (C0O4K) obj;
                    if (c0o4k.LIZ == tabPageState) {
                        if (z) {
                            if ((absTabComponent instanceof C0O4H) || c0o4k.LIZLLL) {
                                arrayList2.add(obj);
                            }
                        } else if (!(absTabComponent instanceof C0O4H) && !c0o4k.LIZLLL) {
                            arrayList2.add(obj);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C0O4I((C0O4K) it2.next(), absTabComponent));
                }
                arrayList.addAll(arrayList3);
            }
        }
        Fragment fragment = this.LIZIZ;
        if (((fragment instanceof PostTabFragment2) || ((fragment instanceof FireFoxAwemeListFragment) && (fireFoxAwemeListFragment = (FireFoxAwemeListFragment) fragment) != null && fireFoxAwemeListFragment.OV())) && (list2 = this.LIZJ) != null && !list2.isEmpty()) {
            for (AbstractC786000Ulf<TabPageState> abstractC786000Ulf : this.LIZJ) {
                TabPageState tabPageState2 = abstractC786000Ulf.LIZ;
                if (tabPageState2 == tabPageState || tabPageState2 == null) {
                    arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) abstractC786000Ulf.LIZ(arrayList));
                }
            }
        }
        return arrayList;
    }

    public static void LIZLLL(List list, TabPageState tabPageState, boolean z, Bundle bundle, C039G c039g) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0O4I c0o4i = (C0O4I) it.next();
            c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, tabPageState, bundle, c039g, z);
        }
    }
}
