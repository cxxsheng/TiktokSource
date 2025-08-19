package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202375140k {
    public final AbstractC20205613v1 LIZ;
    public Fragment LIZIZ;
    public volatile boolean LIZJ;

    public C202375140k(AbstractC20205613v1 componentGroup) {
        Intrinsics.checkNotNullParameter(componentGroup, "componentGroup");
        this.LIZ = componentGroup;
    }

    public final <T extends IAbility> T LIZIZ(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Fragment fragment = this.LIZIZ;
        if (fragment == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        return (T) C788130Up6.LJFF(clazz, fragment);
    }

    public final void LJ(View view) {
        InterfaceC202376140l interfaceC202376140l;
        Intrinsics.checkNotNullParameter(view, "view");
        for (C0O4J c0o4j : this.LIZ.LIZ) {
            c0o4j.getClass();
            if ((c0o4j instanceof InterfaceC202376140l) && (interfaceC202376140l = (InterfaceC202376140l) c0o4j) != null) {
                interfaceC202376140l.LJLI(view);
            }
        }
    }

    public final void LIZLLL(Fragment holder, Fragment rootFragment) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(rootFragment, "rootFragment");
        this.LIZIZ = rootFragment;
        this.LIZJ = false;
        this.LIZ.LIZ(holder);
        Iterator<AbsFollowPageComponent> it = this.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(holder, rootFragment);
        }
    }

    public final void LIZ(final FollowPageState state, final Bundle bundle, final C039G c039g) {
        Intrinsics.checkNotNullParameter(state, "state");
        LJFF(LIZJ(this.LIZ.LIZ, state, false), state, false, bundle, c039g);
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.140j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ) {
                    return;
                }
                try {
                    List listLIZJ = C202375140k.LIZJ(this.a.LIZ.LIZ, state, true);
                    C202375140k c202375140k = this.a;
                    FollowPageState followPageState = state;
                    Bundle bundle2 = bundle;
                    C039G c039g2 = c039g;
                    c202375140k.getClass();
                    C202375140k.LJFF(listLIZJ, followPageState, true, bundle2, c039g2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pio.PioneerComponentDispatcher$dispatchLifeState$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static List LIZJ(List list, FollowPageState followPageState, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            AbsFollowPageComponent absFollowPageComponent = (AbsFollowPageComponent) it.next();
            Collection<C0O4K<FollowPageState>> componentMessages = absFollowPageComponent.getComponentMessages();
            if (componentMessages != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : componentMessages) {
                    C0O4K c0o4k = (C0O4K) obj;
                    if (c0o4k.LIZ == followPageState && (!z || (absFollowPageComponent instanceof C0O4H) || c0o4k.LIZLLL)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C0O4I((C0O4K) it2.next(), absFollowPageComponent));
                }
                arrayList.addAll(arrayList3);
            }
        }
        return arrayList;
    }

    public static void LJFF(List list, FollowPageState followPageState, boolean z, Bundle bundle, C039G c039g) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C0O4I c0o4i = (C0O4I) it.next();
            c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, followPageState, bundle, c039g, z);
        }
    }
}
