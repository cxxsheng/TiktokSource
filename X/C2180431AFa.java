package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2180431AFa<Item> implements InterfaceC2180441AFb<Item> {
    public final InterfaceC2180461AFd<Item> LIZ;
    public final Object LIZIZ;

    @Override // X.InterfaceC2180441AFb
    public final List<Item> get() {
        return this.LIZ.get();
    }

    @Override // X.InterfaceC2180441AFb
    public final int indexOf(Item item) {
        return this.LIZ.indexOf(item);
    }

    @Override // X.InterfaceC2180441AFb
    public final int size() {
        return this.LIZ.size();
    }

    public C2180431AFa(InterfaceC2180461AFd<Item> cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = cache;
        this.LIZIZ = new Object();
    }
}
