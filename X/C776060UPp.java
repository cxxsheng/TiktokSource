package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776060UPp implements InterfaceC938900aQn {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("rule_name")
    public final String LIZJ;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC938900aQn
    public final String getRuleName() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C776060UPp() {
        this(false, "ad_live_landing_page", "short_convert_or_high_arpu_rule");
    }

    public C776060UPp(boolean z, String businessName, String rulesName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(rulesName, "rulesName");
        this.LIZ = z;
        this.LIZIZ = businessName;
        this.LIZJ = rulesName;
    }
}
