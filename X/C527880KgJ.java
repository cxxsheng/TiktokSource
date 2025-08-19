package X;

import X.InterfaceC527890KgK;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527880KgJ<Material extends InterfaceC527890KgK> implements InterfaceC527890KgK {
    public final Material LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC527890KgK
    public final int getWeight() {
        return this.LIZ.getWeight();
    }

    public C527880KgJ(Material material, int i) {
        Intrinsics.checkNotNullParameter(material, "material");
        this.LIZ = material;
        this.LIZIZ = i;
    }
}
