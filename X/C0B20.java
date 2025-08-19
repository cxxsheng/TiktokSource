package X;

import android.os.Bundle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B20, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B20 {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final Bundle LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0B20() {
        this(null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 1023);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, Integer.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0B20) {
            return CheckNpe.checkEqual(((C0B20) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabliveGuidePlayerData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0B20(String str, int i, String str2, String str3, String str4, String str5, String str6, Bundle bundle, int i2) {
        int i3;
        Bundle bundle2 = bundle;
        String str7 = str5;
        String str8 = str4;
        String str9 = str3;
        String str10 = str2;
        int i4 = i;
        String str11 = (i2 & 1) != 0 ? "" : str;
        i4 = (i2 & 2) != 0 ? 0 : i4;
        str10 = (i2 & 4) != 0 ? "" : str10;
        str9 = (i2 & 8) != 0 ? "" : str9;
        str8 = (i2 & 16) != 0 ? "" : str8;
        str7 = (i2 & 32) != 0 ? "" : str7;
        String str12 = (i2 & 64) == 0 ? str6 : "";
        if ((i2 & 128) != 0) {
            i3 = 16;
        } else {
            i3 = 0;
        }
        this(str11, i4, str10, str9, str8, str7, str12, i3, false, (i2 & 512) != 0 ? new Bundle() : bundle2);
    }

    public C0B20(String pageSource, int i, String guideScene, String enterFromMerge, String enterMethod, String requestId, String tabEnterMethod, int i2, boolean z, Bundle commonInsertParams) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        Intrinsics.checkNotNullParameter(guideScene, "guideScene");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(tabEnterMethod, "tabEnterMethod");
        Intrinsics.checkNotNullParameter(commonInsertParams, "commonInsertParams");
        this.LIZ = pageSource;
        this.LIZIZ = i;
        this.LIZJ = guideScene;
        this.LIZLLL = enterFromMerge;
        this.LJ = enterMethod;
        this.LJFF = requestId;
        this.LJI = tabEnterMethod;
        this.LJII = i2;
        this.LJIIIIZZ = z;
        this.LJIIIZ = commonInsertParams;
    }
}
