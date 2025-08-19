package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0298, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0298 {

    @SerializedName("anchor_url")
    public final String LIZ;

    @SerializedName("audience_url")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0298) {
            return CheckNpe.checkEqual(((AnonymousClass0298) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxCdnRepo:%s,%s", LIZ());
    }

    public AnonymousClass0298(String anchor_url, String audience_url) {
        Intrinsics.checkNotNullParameter(anchor_url, "anchor_url");
        Intrinsics.checkNotNullParameter(audience_url, "audience_url");
        this.LIZ = anchor_url;
        this.LIZIZ = audience_url;
    }
}
