package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681010Qgi {

    @SerializedName("emojiIcon")
    public final String LIZ;

    @SerializedName("tipText")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C681010Qgi) {
            return CheckNpe.checkEqual(((C681010Qgi) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoraCameraConfig:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C681010Qgi() {
        this("", "");
    }

    public C681010Qgi(String emojiIcon, String tipText) {
        Intrinsics.checkNotNullParameter(emojiIcon, "emojiIcon");
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        this.LIZ = emojiIcon;
        this.LIZIZ = tipText;
    }
}
