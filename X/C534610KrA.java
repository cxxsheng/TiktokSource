package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534610KrA {

    @SerializedName("format_type")
    public final String LIZ;

    @SerializedName("format")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C534610KrA) {
            return CheckNpe.checkEqual(((C534610KrA) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKTemplateServerFormatApi$FormatInput:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C534610KrA(String formatType, String format) {
        Intrinsics.checkNotNullParameter(formatType, "formatType");
        Intrinsics.checkNotNullParameter(format, "format");
        this.LIZ = formatType;
        this.LIZIZ = format;
    }
}
