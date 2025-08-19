package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01GZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GZ {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("enToZHMap")
    public final Map<String, String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GZ) {
            return CheckNpe.checkEqual(((C01GZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendDraftFileInfo:%s,%s", LIZ());
    }

    public C01GZ() {
        this("", MapsKt__MapsKt.emptyMap());
    }

    public C01GZ(String id, Map<String, String> enToZHMap) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(enToZHMap, "enToZHMap");
        this.LIZ = id;
        this.LIZIZ = enToZHMap;
    }
}
