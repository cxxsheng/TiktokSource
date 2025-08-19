package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919440zwJ {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("schema")
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919440zwJ) {
            return CheckNpe.checkEqual(((C1919440zwJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OfficialNoticeMenuStruct:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1919440zwJ(String text, String schema) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = text;
        this.LIZIZ = schema;
    }
}
