package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.gamora.recorder.toolbar.refactory.ToolbarScene;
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
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RDB extends LogicComponent<InterfaceC685340Qnh> implements InterfaceC685340Qnh, InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final List<C685330Qng> d;
    public final C685330Qng e;
    public final Function0<Unit> f;
    public final C0RDA g;
    public final InterfaceC684500QmL h;
    public final C0RDB i;
    public final MutableLiveData<Unit> j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2064m;

    public C0RDB() {
        throw null;
    }

    @Override // X.InterfaceC685340Qnh
    public final void Ku0(C685460Qnt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC685340Qnh
    public void L7(boolean z) {
    }

    @Override // X.InterfaceC685340Qnh
    public final /* bridge */ /* synthetic */ C689040Qtf l7() {
        return null;
    }

    @Override // X.InterfaceC685340Qnh
    public void o9() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC685340Qnh
    public final MutableLiveData vM() {
        return this.j;
    }

    @Override // X.InterfaceC685340Qnh
    public final int bh() {
        return this.g.bh();
    }

    @Override // X.InterfaceC685340Qnh
    public final List<C685330Qng> getItems() {
        return this.g.getItems();
    }

    public final ToolbarScene s0() {
        return (ToolbarScene) this.l.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
        this.g.setItems(this.d);
        this.g.dh(this.e);
        this.a.add(this.c, s0(), "ToolbarScene");
        this.h.yH().observe(this, new AObjectS286S0100000_16(this, 49));
        this.h.RP().observe(this, new AObjectS286S0100000_16(this, 50));
    }

    @Override // X.InterfaceC685340Qnh
    public final void id(int i) {
        this.g.id(6);
    }

    @Override // X.InterfaceC685340Qnh
    public final void ue(C685330Qng item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.g.ue(item);
    }

    @Override // X.InterfaceC685340Qnh
    public final void Jd1(List<? extends C685330Qng> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList(this.g.getItems());
        arrayList.addAll(items);
        this.g.setItems(arrayList);
    }

    @Override // X.InterfaceC685340Qnh
    public final void CV(List<? extends C685330Qng> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList(this.g.getItems());
        Iterator<? extends C685330Qng> it = items.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        this.g.setItems(arrayList);
    }

    @Override // X.InterfaceC685340Qnh
    public final void gq(boolean z, boolean z2) {
        if (C0GY5.LIZ(this.a) == null) {
            return;
        }
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.a);
        Intrinsics.checkNotNull(navigationSceneLIZ);
        if (z) {
            if (s0().isVisible()) {
                this.a.hide(s0());
            }
            if (!C703150RbK.LIZ(navigationSceneLIZ, (Scene) this.f2064m.getValue())) {
                Scene scene = (Scene) this.f2064m.getValue();
                C2268861DkX c2268861DkX = new C2268861DkX();
                c2268861DkX.LIZ = true;
                c2268861DkX.LIZJ = new C08I5();
                navigationSceneLIZ.LLLILZLLLI(scene, c2268861DkX.LIZ());
                return;
            }
            return;
        }
        if (s0().isVisible()) {
            return;
        }
        this.a.show(s0());
    }

    public C0RDB(AbstractC2274651Dts parentScene, ObjectContainer diContainer, List items, C685330Qng c685330Qng, Function0 function0) {
        C0RDA c0rda = new C0RDA() { // from class: X.0RDC
            public C685330Qng LIZIZ;
            public final ArrayList<C685330Qng> LIZ = new ArrayList<>();
            public final List<C0RDD> LIZJ = new ArrayList();
            public int LIZLLL = UserPublishActiveness.INVALID_VALUE;

            @Override // X.C0RDA
            public final int bh() {
                return this.LIZLLL;
            }

            @Override // X.C0RDA
            public final C685330Qng eh() {
                return this.LIZIZ;
            }

            @Override // X.C0RDA
            public final List<C685330Qng> getItems() {
                return this.LIZ;
            }

            @Override // X.C0RDA
            public final void fh(C0RDD callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) this.LIZJ).remove(callback);
            }

            @Override // X.C0RDA
            public final void ch(C0RDD callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!((ArrayList) this.LIZJ).contains(callback)) {
                    ((ArrayList) this.LIZJ).add(callback);
                }
            }

            @Override // X.C0RDA
            public final void id(int i) {
                this.LIZLLL = i;
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C0RDD) it.next()).LIZ();
                }
            }

            @Override // X.C0RDA
            public final void dh(C685330Qng c685330Qng2) {
                if (Intrinsics.areEqual(this.LIZIZ, c685330Qng2)) {
                    return;
                }
                this.LIZIZ = c685330Qng2;
                Iterator it = ((ArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C0RDD) it.next()).LIZIZ();
                }
            }

            @Override // X.C0RDA
            public final void setItems(List<? extends C685330Qng> items2) {
                Intrinsics.checkNotNullParameter(items2, "items");
                ArrayList arrayList = new ArrayList(this.LIZ);
                this.LIZ.clear();
                Iterator<T> it = items2.iterator();
                while (it.hasNext()) {
                    this.LIZ.add(((C685330Qng) it.next()).clone());
                }
                ArrayList<C685330Qng> arrayList2 = this.LIZ;
                HashSet hashSet = new HashSet(arrayList2);
                arrayList2.clear();
                arrayList2.addAll(hashSet);
                CollectionsKt__MutableCollectionsJVMKt.sort(arrayList2);
                Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                while (it2.hasNext()) {
                    ((C0RDD) it2.next()).LIZJ(arrayList, this.LIZ);
                }
            }

            @Override // X.C0RDA
            public final void ue(C685330Qng item) {
                Intrinsics.checkNotNullParameter(item, "item");
                Iterator<C685330Qng> it = this.LIZ.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().a == item.a) {
                        if (i >= 0) {
                            this.LIZ.get(i).f2042t = true;
                            this.LIZ.set(i, item.clone());
                            Iterator it2 = ((ArrayList) this.LIZJ).iterator();
                            while (it2.hasNext()) {
                                ((C0RDD) it2.next()).LIZLLL(item);
                            }
                            return;
                        }
                        return;
                    }
                    i++;
                }
            }
        };
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.voj;
        this.d = items;
        this.e = c685330Qng;
        this.f = function0;
        this.g = c0rda;
        this.h = (InterfaceC684500QmL) diContainer.LJII(null, InterfaceC684500QmL.class);
        this.i = this;
        this.j = new MutableLiveData<>();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(173));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 275));
        this.f2064m = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 274));
        c0rda.id(6);
    }
}
