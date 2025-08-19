package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315260kDp {

    @SerializedName("appeal_schema")
    public final String LIZ;

    @SerializedName("u14_appeal_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1315260kDp)) {
            return false;
        }
        C1315260kDp c1315260kDp = (C1315260kDp) obj;
        return Intrinsics.areEqual(this.LIZ, c1315260kDp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1315260kDp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenComplianceFEConfig(appealSchema=");
        sb.append(this.LIZ);
        sb.append(", u14AppealSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1315260kDp() {
        this("aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Ffalcon%2Frn%2Fteen_protection_appeal%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_teen_protection_appeal%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1", "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fgoofy%2Fdouyin%2Fprotection_tools&should_full_screen=1&hybrid_sdk_version=bullet&hide_nav_bar=1");
    }

    public C1315260kDp(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
