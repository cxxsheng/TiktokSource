package X;

import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903430ZPm {
    public boolean LIZ;
    public final NextLiveData<Boolean> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C903430ZPm) {
            return CheckNpe.checkEqual(((C903430ZPm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreLoadingConfig:%s,%s", LIZ());
    }

    public C903430ZPm() {
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        this.LIZ = false;
        this.LIZIZ = nextLiveData;
    }
}
