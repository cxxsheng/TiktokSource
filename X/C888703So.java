package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C888703So extends C889203St {
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C888703So) {
            return CheckNpe.checkEqual(((C888703So) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PitayaFeatureConfig:%s,%s", LIZJ());
    }

    @Override // X.C889203St
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.C889203St
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C888703So(String key) {
        super(key, 2);
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ = key;
        this.LIZLLL = "pitaya_feature";
    }
}
