package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.openplatform.entity.RiskLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1GKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334741GKn {

    @SerializedName("risk_level")
    public String LIZ = "0";

    @SerializedName("risk_auth_ip_address")
    public String LIZIZ;

    @SerializedName("mobile")
    public String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C2334741GKn() {
        RiskLevel riskLevel = RiskLevel.NONE;
    }

    public final RiskLevel LIZIZ() {
        for (RiskLevel riskLevel : RiskLevel.values()) {
            if (Intrinsics.areEqual(riskLevel.getLevel(), this.LIZ)) {
                return riskLevel;
            }
        }
        return RiskLevel.NONE;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(RiskLevel riskLevel) {
        if (riskLevel != null && riskLevel.ordinal() > LIZIZ().ordinal()) {
            this.LIZ = riskLevel.getLevel();
        }
    }

    public final void LJII(String str) {
        RiskLevel riskLevel;
        if (str == null) {
            return;
        }
        String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
        RiskLevel[] riskLevelArrValues = RiskLevel.values();
        int length = riskLevelArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                riskLevel = riskLevelArrValues[i];
                if (Intrinsics.areEqual(riskLevel.getLevel(), string)) {
                    break;
                } else {
                    i++;
                }
            } else {
                riskLevel = RiskLevel.NONE;
                break;
            }
        }
        if (riskLevel.ordinal() > LIZIZ().ordinal()) {
            this.LIZ = string;
        }
    }
}
