package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02B4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02B4 {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("scenes")
    public final List<String> LIZIZ;

    @SerializedName("tokens")
    public final List<String> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02B4) {
            return CheckNpe.checkEqual(((C02B4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecLinkTokenConfigSettings$SecLinkTokenConfig:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C02B4() {
        this(false, new ArrayList(), new ArrayList());
    }

    public C02B4(boolean z, List<String> allowScenes, List<String> allowTokens) {
        Intrinsics.checkNotNullParameter(allowScenes, "allowScenes");
        Intrinsics.checkNotNullParameter(allowTokens, "allowTokens");
        this.LIZ = z;
        this.LIZIZ = allowScenes;
        this.LIZJ = allowTokens;
    }
}
