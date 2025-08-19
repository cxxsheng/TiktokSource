package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537920KwV {

    @SerializedName("md5_key")
    public final String LIZ;

    @SerializedName("short_notice")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C537920KwV) {
            return CheckNpe.checkEqual(((C537920KwV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetBubble:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C537920KwV() {
        this("", "");
    }

    public C537920KwV(String md5Key, String shortNotice) {
        Intrinsics.checkNotNullParameter(md5Key, "md5Key");
        Intrinsics.checkNotNullParameter(shortNotice, "shortNotice");
        this.LIZ = md5Key;
        this.LIZIZ = shortNotice;
    }
}
