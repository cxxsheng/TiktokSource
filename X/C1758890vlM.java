package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758890vlM {
    public final Function0<C0GFD> LIZ;
    public final Function0<List<C1878580ysP>> LIZIZ;
    public final Function0<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758890vlM) {
            return CheckNpe.checkEqual(((C1758890vlM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingUploadResourceInput:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1758890vlM(Function0<C0GFD> config, Function0<? extends List<C1878580ysP>> toUploadItems, Function0<String> uploadScene) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(toUploadItems, "toUploadItems");
        Intrinsics.checkNotNullParameter(uploadScene, "uploadScene");
        this.LIZ = config;
        this.LIZIZ = toUploadItems;
        this.LIZJ = uploadScene;
    }
}
