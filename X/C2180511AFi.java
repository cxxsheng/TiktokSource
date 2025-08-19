package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180511AFi<V> implements C1AFZ<V> {
    public final boolean LIZ;
    public final List<C2180501AFh<V>> LIZIZ;
    public final List<Function0<Unit>> LIZJ;
    public final List<Function0<Unit>> LIZLLL;
    public final Function4<List<? extends C2180501AFh<V>>, List<? extends Function0<Unit>>, List<? extends Function0<Unit>>, Boolean, Boolean> LJ;

    @Override // X.C1AFZ
    public final C2180511AFi clear() {
        this.LIZIZ.clear();
        this.LIZIZ.add(new C2180501AFh<>(3, 0, null, null, 0, 0, false, 236));
        return this;
    }

    public final boolean LJ(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(this, "this");
        return LIZJ(function0, null);
    }

    @Override // X.C1AFZ
    public final C2180511AFi LIZ(Object obj) {
        List items = CollectionsKt__CollectionsJVMKt.listOf(obj);
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZIZ.add(new C2180501AFh<>(2, -1, null, items, items.size(), 0, false, 228));
        return this;
    }

    public C2180511AFi(Function4 commitHandler) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Intrinsics.checkNotNullParameter(commitHandler, "commitHandler");
        this.LIZ = false;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
        this.LIZLLL = arrayList3;
        this.LJ = commitHandler;
    }

    @Override // X.C1AFZ
    public final C2180511AFi LIZIZ(int i, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZIZ.add(new C2180501AFh<>(1, i, items, null, items.size(), 0, false, 232));
        return this;
    }

    @Override // X.C1AFZ
    public final C2180511AFi delete(int i, int i2) {
        this.LIZIZ.add(new C2180501AFh<>(2, i, null, null, i2, 0, false, 236));
        return this;
    }

    @Override // X.C1AFZ
    public final boolean LIZJ(Function0<Unit> function0, Function0<Unit> function02) {
        if (this.LIZIZ.isEmpty()) {
            return false;
        }
        if (function0 != null) {
            this.LIZJ.add(function0);
        }
        if (function02 != null) {
            this.LIZLLL.add(function02);
        }
        return this.LJ.invoke(this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LIZ)).booleanValue();
    }

    @Override // X.C1AFZ
    public final C2180511AFi LIZLLL(List items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZIZ.clear();
        this.LIZIZ.add(new C2180501AFh<>(3, 0, items, null, items.size(), 0, z, 104));
        return this;
    }
}
