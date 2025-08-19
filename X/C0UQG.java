package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQG {

    @SerializedName("larger_icon_url")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQG) {
            return CheckNpe.checkEqual(((C0UQG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServiceRecordGuidanceConfig:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0UQG() {
        this("https://lf3-unity.bytetos.com/obj/unity/images/CD42759010A0F41EC4A4C14FA0E4F3ED.webp", "aweme://lynxview?surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fprofile_service_order%2Fpages%2Fhome%2Ftemplate.js&dynamic=1&hide_nav_bar=1&should_full_screen=1&hide_nav_bar=1&enable_font_scale=1&enable_view_zoom=1&open_animate=1&channel=profile_service_order&bundle=pages%2Fhome%2Ftemplate.js&show_page=landing_page");
    }

    public C0UQG(String url, String schema) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = url;
        this.LIZIZ = schema;
    }
}
