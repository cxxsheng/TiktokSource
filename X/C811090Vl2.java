package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811090Vl2 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public C811090Vl2() {
        this(null, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C811090Vl2) {
            return CheckNpe.checkEqual(((C811090Vl2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XgAuthConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C811090Vl2(String str, int i) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if ((i & 1) != 0) {
            str2 = "com.ss.android.article.video";
        } else {
            str2 = null;
        }
        if ((i & 2) != 0) {
            str3 = "com.ss.android.account.v2.view.XGAuthLoginActivity";
        } else {
            str3 = null;
        }
        str = (i & 4) != 0 ? "" : str;
        if ((i & 8) != 0) {
            str4 = "com.bytedance.sdk.open.ixigua.XgAuthCallActivity";
        } else {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = "aea615ab910015038f73c47e45d21466";
        } else {
            str5 = null;
        }
        String str7 = (i & 32) == 0 ? null : "";
        if ((i & 64) != 0) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = null;
        }
        String str8 = (i & 128) != 0 ? "com.bytedance.sdk.open.ixigua.XgWebAuthorizeActivity" : null;
        this.LIZ = str2;
        this.LIZIZ = str3;
        this.LIZJ = str;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str7;
        this.LJI = str6;
        this.LJII = str8;
    }
}
