package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113440eyJ {

    @SerializedName("resource_key")
    public final String LIZ;

    @SerializedName("resource_id")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1113440eyJ) {
            return CheckNpe.checkEqual(((C1113440eyJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IconConfigItem:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1113440eyJ() {
        this("", "");
    }

    public C1113440eyJ(String resourceKey, String resourceId) {
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        this.LIZ = resourceKey;
        this.LIZIZ = resourceId;
    }
}
