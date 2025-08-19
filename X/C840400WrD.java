package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840400WrD {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C840400WrD() {
        this(false, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C840400WrD) {
            return CheckNpe.checkEqual(((C840400WrD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelShadowConfig:%s,%s,%s,%s", LIZ());
    }

    public C840400WrD(boolean z, int i) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        boolean z2;
        if ((i & 2) != 0) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
        }
        z = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZ = false;
        this.LIZIZ = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
