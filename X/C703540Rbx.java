package X;

import com.bytedance.ilasdk.jni.Asset;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703540Rbx {
    public final Asset LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C703540Rbx) {
            return CheckNpe.checkEqual(((C703540Rbx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesThemeVideoServiceImpl$AssetValid:%s,%s", LIZ());
    }

    public C703540Rbx(Asset asset, boolean z) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.LIZ = asset;
        this.LIZIZ = z;
    }
}
