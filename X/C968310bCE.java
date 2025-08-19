package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968310bCE {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968310bCE) {
            return CheckNpe.checkEqual(((C968310bCE) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SuperDiscountVO:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C968310bCE(String icon, String text, String url) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = icon;
        this.LIZIZ = text;
        this.LIZJ = url;
    }
}
