package X;

import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M98, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M98 extends C0M99 {
    public final String LIZ;
    public final BuiltInMaterialType LIZIZ;

    @Override // X.C0M99
    public final BuiltInMaterialType LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0M99
    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0M98(String name, BuiltInMaterialType categoryType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LIZ = name;
        this.LIZIZ = categoryType;
    }
}
