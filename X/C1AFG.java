package X;

import com.bytedance.ies.fluent2.cache.ChangeEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFG, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFG<V> implements C1AF4<V> {
    public final Function3<List<? extends ChangeEvent<V>>, Function0<Unit>, Function1<? super Throwable, Unit>, Unit> LIZ;
    public final List<ChangeEvent<V>> LIZIZ;

    @Override // X.C1AF4
    public final C1AF4<V> clear() {
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(4, -1, null, null, 0, 0, null, null, 236));
        return this;
    }

    @Override // X.C1AF4
    public final void LIZJ(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(this, "this");
        LJ(function0);
    }

    public final void LJ(Function0 function0) {
        this.LIZ.invoke(this.LIZIZ, function0, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1AFG(Function3<? super List<? extends ChangeEvent<V>>, ? super Function0<Unit>, ? super Function1<? super Throwable, Unit>, Unit> commitHandler) {
        Intrinsics.checkNotNullParameter(commitHandler, "commitHandler");
        this.LIZ = commitHandler;
        this.LIZIZ = new ArrayList();
    }

    @Override // X.C1AF4
    public final C1AF4<V> LIZ(V v) {
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(2, -1, null, CollectionsKt__CollectionsJVMKt.listOf(v), 1, 0, null, null, 228));
        return this;
    }

    @Override // X.C1AF4
    public final C1AF4<V> LIZLLL(List<? extends V> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(4, 0, items, null, items.size(), 0, null, null, 232));
        return this;
    }

    @Override // X.C1AF4
    public final C1AF4<V> LIZIZ(int i, List<? extends V> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(1, i, items, null, items.size(), 0, null, null, 232));
        return this;
    }

    public final C1AF4<V> LJFF(int i, V v) {
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(8, i, CollectionsKt__CollectionsJVMKt.listOf(v), null, 1, 0, null, null, 232));
        return this;
    }

    @Override // X.C1AF4
    public final C1AF4<V> delete(int i, int i2) {
        ((ArrayList) this.LIZIZ).add(new ChangeEvent(2, i, null, null, i2, 0, null, null, 236));
        return this;
    }
}
