package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299820jov {
    public final MutableLiveData<Object> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1299820jov) {
            return CheckNpe.checkEqual(((C1299820jov) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DataCenterHandler$DefaultIDataSource$LifeLiveData:%s,%s", LIZ());
    }

    public C1299820jov(MutableLiveData<Object> data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
    }
}
