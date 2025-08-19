package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UOZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOZ {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UOZ) {
            return CheckNpe.checkEqual(((C0UOZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmuEmojiUploadKey:%s,%s", LIZ());
    }

    public C0UOZ(String text, String styleId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        this.LIZ = text;
        this.LIZIZ = styleId;
    }
}
