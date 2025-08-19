package X;

import com.bytedance.android.xr.utils.toast.ToastType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xJW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818510xJW {
    public final String LIZ;
    public final String LIZIZ;
    public final ToastType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1818510xJW) {
            return CheckNpe.checkEqual(((C1818510xJW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToastTask:%s,%s,%s", LIZ());
    }

    public C1818510xJW(String roomId, String content, ToastType type) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = roomId;
        this.LIZIZ = content;
        this.LIZJ = type;
    }
}
