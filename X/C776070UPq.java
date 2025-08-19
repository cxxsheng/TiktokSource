package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776070UPq implements InterfaceC938900aQn {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("business_name")
    public final String LIZIZ;

    @SerializedName("rule_name")
    public final String LIZJ;

    @SerializedName("force_shorten")
    public final boolean LIZLLL;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC938900aQn
    public final String getRuleName() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        return this.LIZ;
    }

    public C776070UPq() {
        this(false, "ad_live_landing_page", "short_convert", false);
    }

    public C776070UPq(boolean z, String businessName, String rulesName, boolean z2) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(rulesName, "rulesName");
        this.LIZ = z;
        this.LIZIZ = businessName;
        this.LIZJ = rulesName;
        this.LIZLLL = z2;
    }
}
