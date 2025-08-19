package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.01dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418501dE {

    @SerializedName("webview_cache_urls")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C418501dE() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BulletOldWebSetting:%s", this.LIZ);
    }

    public C418501dE(List<String> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418501dE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C418501dE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
