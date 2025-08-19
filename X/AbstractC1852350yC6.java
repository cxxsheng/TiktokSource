package X;

import X.InterfaceC1852290yC0;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1852350yC6<S extends InterfaceC1852290yC0> {
    public boolean LIZ = true;
    public Context LIZIZ;
    public S LIZJ;
    public HViewHolder LIZLLL;
    public View LJ;
    public C1852360yC7 LJFF;
    public InterfaceC1852320yC3 LJI;
    public ViewGroup LJII;
    public boolean LJIIIIZZ;
    public C1852400yCB LJIIIZ;

    public void LJJJLIIL() {
    }

    public void LJJJLZIJ() {
    }

    public boolean LJJLI() {
        return false;
    }

    public void LJJLIIIJILLIZJL(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    /* renamed from: LJJLIIIJJI */
    public void LJJZZIII(S state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
    }

    public void LJJLIIIJJIZ() {
    }

    public void LJJLIIIJLJLI(C0BII c0bii) {
    }

    public void LJJLIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    public void LJJLIL(C0BII c0bii) {
    }

    public void LJJLJ() {
    }

    public abstract boolean LJJLL(C0BII c0bii);

    public abstract S LJJZ(C0BII c0bii);

    public final Context LJJL() {
        Context context = this.LIZIZ;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final View LJJLIIIIJ() {
        View view = this.LJ;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }

    public final int LJJLIIIJ() {
        HViewHolder hViewHolder = this.LIZLLL;
        if (hViewHolder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("holder");
            hViewHolder = null;
        }
        return hViewHolder.getAdapterPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends InterfaceC1401750mTK> T LJJJZ(Class<T> cls) {
        T t2;
        C1852360yC7 c1852360yC7 = this.LJFF;
        if (c1852360yC7 != null) {
            Object obj = ((LinkedHashMap) c1852360yC7.LIZ).get(cls);
            if ((obj instanceof InterfaceC1401750mTK) && (t2 = (T) obj) != 0) {
                if ((t2 instanceof AbstractC1852350yC6) && !((AbstractC1852350yC6) t2).LJIIIIZZ) {
                    return null;
                }
                return t2;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLL(UpdateStateFrom from) {
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!(this instanceof InterfaceC1401750mTK)) {
            return;
        }
        if (from == UpdateStateFrom.REFRESH) {
            z = true;
        } else {
            z = false;
        }
        try {
            Iterable<Class<?>> iterableLIZ = C1853220yDV.LIZ(getClass());
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls : iterableLIZ) {
                if (InterfaceC1401750mTK.class.isAssignableFrom(cls)) {
                    arrayList.add(cls);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Class<? extends InterfaceC1401750mTK> cls2 = (Class) it.next();
                C1852360yC7 c1852360yC7 = this.LJFF;
                if (c1852360yC7 != null) {
                    Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.vh.IHAbility>");
                    InterfaceC1401750mTK ability = (InterfaceC1401750mTK) this;
                    Intrinsics.checkNotNullParameter(ability, "ability");
                    if (cls2 != null) {
                        if (((LinkedHashMap) c1852360yC7.LIZ).get(cls2) != null && !z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(cls2);
                            sb.append(" has been bound, from ");
                            sb.append(ability);
                            String msg = StringBuilderCache.release(sb);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        } else {
                            c1852360yC7.LIZ.put(cls2, ability);
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vh.hc", "biabi1", "java/lang/Exception", ProfileManager.VERSION);
            String msg2 = "bindAbility error " + e.getMessage();
            Intrinsics.checkNotNullParameter(msg2, "msg");
        }
    }

    public final void LJJLIIIJL(C0BII model, UpdateStateFrom from) {
        S s;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LJIIIIZZ && (s = (S) LJJZ(model)) != null) {
            if (LJJLI() || !Intrinsics.areEqual(this.LIZJ, s)) {
                LJJZZIII(s, from);
                this.LIZJ = s;
            }
        }
    }

    public final void LJJLJLI(C1852440yCF groudId, String from) {
        Intrinsics.checkNotNullParameter(groudId, "groudId");
        Intrinsics.checkNotNullParameter(from, "from");
        HViewHolder hViewHolder = this.LIZLLL;
        if (hViewHolder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("holder");
            hViewHolder = null;
        }
        UpdateStateFrom from2 = UpdateStateFrom.REFRESH;
        hViewHolder.getClass();
        Intrinsics.checkNotNullParameter(from2, "from");
        if (!C963210b40.LIZ) {
            hViewHolder.i2(CollectionsKt__CollectionsJVMKt.listOf(groudId), from2);
        } else {
            hViewHolder.k2(CollectionsKt__CollectionsJVMKt.listOf(groudId), from2);
        }
    }

    public void LJJLIIIJLLLLLLLZ(ViewGroup parent, View itemView, HViewHolder holder, C1852360yC7 abilityManager, InterfaceC1852320yC3 outerProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(abilityManager, "abilityManager");
        Intrinsics.checkNotNullParameter(outerProvider, "outerProvider");
        this.LJII = parent;
        this.LJ = itemView;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZIZ = context;
        this.LIZLLL = holder;
        this.LJFF = abilityManager;
        this.LJI = outerProvider;
        if (!C963210b40.LIZ) {
            LJJLIIIJJIZ();
        }
    }
}
