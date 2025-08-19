package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFK extends LogicComponent<InterfaceC722110SEc> implements InterfaceC722110SEc, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final List<C1032870csM> d;
    public final C1032870csM e;
    public final Function0<Unit> f;
    public final C0SFH g;
    public final C0SFK h;
    public final Lazy i;
    public final Lazy j;

    public C0SFK() {
        throw null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC722110SEc
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Boolean> Ig() {
        return (C692300Qyv) this.i.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
        this.g.setItems(this.d);
        this.g.LIZ(this.e);
        this.b.add(this.c, (Scene) this.j.getValue(), "ToolbarScene");
    }

    @Override // X.InterfaceC722110SEc
    public final void l5(boolean z) {
        Ig().LJ(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC722110SEc
    public final void iF(boolean z) {
        if (z) {
            this.b.show((Scene) this.j.getValue());
        } else {
            this.b.hide((Scene) this.j.getValue());
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0SFH, X.0SFL] */
    public C0SFK(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, List items, Function0 function0) {
        ?? r2 = new C0SFH() { // from class: X.0SFL
            public C1032870csM LIZIZ;
            public final ArrayList<C1032870csM> LIZ = new ArrayList<>();
            public final List<C0SFM> LIZJ = new ArrayList();

            @Override // X.C0SFH
            public final List<C1032870csM> getItems() {
                return this.LIZ;
            }

            @Override // X.C0SFH
            public final void LIZJ(C0SFM callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) this.LIZJ).remove(callback);
            }

            @Override // X.C0SFH
            public final void LIZIZ(C0SFM callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!((ArrayList) this.LIZJ).contains(callback)) {
                    ((ArrayList) this.LIZJ).add(callback);
                }
            }

            public final void LIZLLL(int i2) {
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C0SFM) it.next()).LIZ();
                }
            }

            @Override // X.C0SFH
            public final void LIZ(C1032870csM c1032870csM) {
                if (Intrinsics.areEqual(this.LIZIZ, c1032870csM)) {
                    return;
                }
                this.LIZIZ = c1032870csM;
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C0SFM) it.next()).LIZIZ();
                }
            }

            @Override // X.C0SFH
            public final void setItems(List<? extends C1032870csM> items2) {
                Intrinsics.checkNotNullParameter(items2, "items");
                ArrayList arrayList = new ArrayList(this.LIZ);
                this.LIZ.clear();
                Iterator<T> it = items2.iterator();
                while (it.hasNext()) {
                    this.LIZ.add(((C1032870csM) it.next()).clone());
                }
                ArrayList<C1032870csM> arrayList2 = this.LIZ;
                HashSet hashSet = new HashSet(arrayList2);
                arrayList2.clear();
                arrayList2.addAll(hashSet);
                CollectionsKt__MutableCollectionsJVMKt.sort(arrayList2);
                Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                while (it2.hasNext()) {
                    ((C0SFM) it2.next()).LIZJ(arrayList, this.LIZ);
                }
            }
        };
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        this.d = items;
        this.e = null;
        this.f = function0;
        this.g = r2;
        this.h = this;
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(742));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 328));
        r2.LIZLLL(2);
    }
}
