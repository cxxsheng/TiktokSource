package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O4F, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O4F {
    public final List<MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt>> LIZ;
    public final Map<String, C0O4J<MallPageState>> LIZIZ;
    public final List<C0O4J<MallPageState>> LIZJ;
    public Object LIZLLL;
    public volatile boolean LJ;

    public final void LJ() {
        this.LIZ.clear();
        ((ArrayList) this.LIZJ).clear();
        ((LinkedHashMap) this.LIZIZ).clear();
        this.LJ = true;
    }

    public C0O4F(List<MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt>> componentGroupList) {
        Intrinsics.checkNotNullParameter(componentGroupList, "componentGroupList");
        this.LIZ = componentGroupList;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new ArrayList();
    }

    public final void LIZLLL(View view) {
        MallBaseViewComponent mallBaseViewComponent;
        Intrinsics.checkNotNullParameter(view, "view");
        for (C0O4J<MallPageState> c0o4j : this.LIZJ) {
            if ((c0o4j instanceof MallBaseViewComponent) && (mallBaseViewComponent = (MallBaseViewComponent) c0o4j) != null) {
                mallBaseViewComponent.LJLI(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Object holder, String holderName) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(holderName, "holderName");
        this.LIZLLL = holder;
        this.LJ = false;
        Iterator<MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().init(holder);
        }
        Iterator<MallBaseComponentGroup<? extends ViewModel, ? extends C582920Mmt>> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            List<C0O4J<T>> list = it2.next().a;
            if (!list.isEmpty()) {
                Iterator it3 = ((ArrayList) list).iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    this.LIZIZ.put(next.getClass().getSimpleName(), next);
                    ((ArrayList) this.LIZJ).add(next);
                }
            }
        }
    }

    public final List<C0O4I<MallPageState>> LIZJ(MallPageState mallPageState, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            C0O4J c0o4j = (C0O4J) it.next();
            Collection componentMessages = c0o4j.getComponentMessages();
            if (componentMessages != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : componentMessages) {
                    C0O4K c0o4k = (C0O4K) obj;
                    if (c0o4k.LIZ == mallPageState) {
                        if (z) {
                            if ((c0o4j instanceof C0O4H) || c0o4k.LIZLLL) {
                                arrayList2.add(obj);
                            }
                        } else if (!(c0o4j instanceof C0O4H) && !c0o4k.LIZLLL) {
                            arrayList2.add(obj);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C0O4I((C0O4K) it2.next(), c0o4j));
                }
                arrayList.addAll(arrayList3);
            }
        }
        return arrayList;
    }

    public final void LIZIZ(final MallPageState state, final Bundle bundle, final C039G c039g) {
        Intrinsics.checkNotNullParameter(state, "state");
        LJFF(LIZJ(state, false), state, false, bundle, c039g);
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.0O4G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJ) {
                    return;
                }
                try {
                    List<C0O4I<MallPageState>> listLIZJ = this.a.LIZJ(state, true);
                    C0O4F c0o4f = this.a;
                    MallPageState mallPageState = state;
                    Bundle bundle2 = bundle;
                    C039G c039g2 = c039g;
                    c0o4f.getClass();
                    C0O4F.LJFF(listLIZJ, mallPageState, true, bundle2, c039g2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.abs5.MallComponentDispatcher$dispatchLifeState$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void LJFF(List list, MallPageState mallPageState, boolean z, Bundle bundle, C039G c039g) {
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C0O4I c0o4i = (C0O4I) it.next();
            c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, mallPageState, bundle, c039g, z);
        }
    }
}
