package X;

import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659990Pnu implements InterfaceC660150PoA {
    public final KtvMVInfo LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C659990Pnu) {
            return CheckNpe.checkEqual(((C659990Pnu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC660150PoA
    public final void setSelected() {
        this.LIZIZ = false;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMVInfoDataType:%s,%s", LIZ());
    }

    public C659990Pnu(KtvMVInfo ktvMVInfo, boolean z) {
        Intrinsics.checkNotNullParameter(ktvMVInfo, "ktvMVInfo");
        this.LIZ = ktvMVInfo;
        this.LIZIZ = z;
    }
}
