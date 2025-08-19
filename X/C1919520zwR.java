package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919520zwR {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919520zwR) {
            return CheckNpe.checkEqual(((C1919520zwR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcUgcFusionRefAlbumBottomTextConfig$TextConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1919520zwR() {
        this(true, "请确保上传内容为您原创，不包含侵犯第三方权益的内容");
    }

    public C1919520zwR(boolean z, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = z;
        this.LIZIZ = text;
    }
}
