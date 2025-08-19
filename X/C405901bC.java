package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C405901bC {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("template_uri")
    public final String LIZ;

    @SerializedName("template_url")
    public final String LIZIZ;

    @SerializedName("source")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405901bC) {
            return CheckNpe.checkEqual(((C405901bC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SchemaData:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C405901bC(String templateUri, String templateUrl, String source) {
        Intrinsics.checkNotNullParameter(templateUri, "templateUri");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = templateUri;
        this.LIZIZ = templateUrl;
        this.LIZJ = source;
    }
}
