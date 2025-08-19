package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N38, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N38 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0N38() {
        String str = null;
        this(str, str, str, str, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0N38) {
            return CheckNpe.checkEqual(((C0N38) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveOrVideoImageXMonitorTag:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0N38(String str, String str2, String str3, String str4, int i) {
        String str5;
        String str6;
        String str7 = str4;
        String str8 = str3;
        String str9 = str2;
        String str10 = (i & 1) != 0 ? "" : str;
        str9 = (i & 2) != 0 ? "" : str9;
        str8 = (i & 4) != 0 ? "" : str8;
        str7 = (i & 8) != 0 ? "" : str7;
        if ((i & 16) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = "";
        } else {
            str6 = null;
        }
        this(str10, str9, str8, str7, str5, str6, (i & 64) == 0 ? null : "");
    }

    public C0N38(String bizTag, String coverSceneTag, String avatarSceneTag, String productTag, String redPackSceneTag, String simpleProductTag, String coverBlurSceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(coverSceneTag, "coverSceneTag");
        Intrinsics.checkNotNullParameter(avatarSceneTag, "avatarSceneTag");
        Intrinsics.checkNotNullParameter(productTag, "productTag");
        Intrinsics.checkNotNullParameter(redPackSceneTag, "redPackSceneTag");
        Intrinsics.checkNotNullParameter(simpleProductTag, "simpleProductTag");
        Intrinsics.checkNotNullParameter(coverBlurSceneTag, "coverBlurSceneTag");
        this.LIZ = bizTag;
        this.LIZIZ = coverSceneTag;
        this.LIZJ = avatarSceneTag;
        this.LIZLLL = productTag;
        this.LJ = redPackSceneTag;
        this.LJFF = simpleProductTag;
        this.LJI = coverBlurSceneTag;
    }
}
