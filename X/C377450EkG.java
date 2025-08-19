package X;

import com.ss.android.ugc.aweme.localize.core.storage.memory.MemoryCacheState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377450EkG<E> implements InterfaceC377510EkM<E> {
    public final int LIZ;

    @Override // X.InterfaceC377510EkM
    public final void LIZIZ(List<? extends E> items) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // X.InterfaceC377510EkM
    public final void LIZLLL(List<? extends E> items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
    }

    @Override // X.InterfaceC377510EkM
    public final int count() {
        return 0;
    }

    @Override // X.InterfaceC377510EkM
    public final void delete(List<String> list) {
    }

    @Override // X.InterfaceC377510EkM
    public final void deleteAll() {
    }

    @Override // X.InterfaceC377510EkM
    public final E query(String str) {
        return null;
    }

    @Override // X.InterfaceC377510EkM
    public final MemoryCacheState getState() {
        return MemoryCacheState.Idle;
    }

    @Override // X.InterfaceC377510EkM
    public final Integer LIZJ() {
        return Integer.valueOf(this.LIZ);
    }

    public C377450EkG(int i) {
        this.LIZ = i;
    }
}
