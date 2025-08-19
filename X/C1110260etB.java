package X;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110260etB {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final DesktopRequestData LJI;
    public final SceneStrategyData LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1110260etB() {
        String str = null;
        this(str, str, str, str, str, str, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1110260etB)) {
            return false;
        }
        C1110260etB c1110260etB = (C1110260etB) obj;
        return Intrinsics.areEqual(this.LIZ, c1110260etB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1110260etB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1110260etB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1110260etB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1110260etB.LJ) && Intrinsics.areEqual(this.LJFF, c1110260etB.LJFF) && Intrinsics.areEqual(this.LJI, c1110260etB.LJI) && Intrinsics.areEqual(this.LJII, c1110260etB.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        DesktopRequestData desktopRequestData = this.LJI;
        int iHashCode7 = (iHashCode6 + (desktopRequestData == null ? 0 : desktopRequestData.hashCode())) * 31;
        SceneStrategyData sceneStrategyData = this.LJII;
        return iHashCode7 + (sceneStrategyData != null ? sceneStrategyData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheInfo(installName=");
        sb.append(this.LIZ);
        sb.append(", installType=");
        sb.append(this.LIZIZ);
        sb.append(", popType=");
        sb.append(this.LIZJ);
        sb.append(", guideMidType=");
        sb.append(this.LIZLLL);
        sb.append(", sceneName=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", requestData=");
        sb.append(this.LJI);
        sb.append(", serverData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1110260etB(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) == 0 ? str6 : "", null, null);
    }

    public C1110260etB(String str, String str2, String str3, String str4, String str5, String str6, DesktopRequestData desktopRequestData, SceneStrategyData sceneStrategyData) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = desktopRequestData;
        this.LJII = sceneStrategyData;
    }
}
