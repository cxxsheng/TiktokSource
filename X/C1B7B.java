package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1B7B, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7B implements C1B7E {
    public final KClass<? extends ElementPacker> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1B7B) {
            return CheckNpe.checkEqual(((C1B7B) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PackState$Patch:%s,%s", LIZ());
    }

    public C1B7B(KClass<? extends ElementPacker> key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = i;
    }
}
