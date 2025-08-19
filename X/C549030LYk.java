package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.detect.DetectScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549030LYk {
    public final DetectScene LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<String> LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549030LYk)) {
            return false;
        }
        C549030LYk c549030LYk = (C549030LYk) obj;
        return this.LIZ == c549030LYk.LIZ && Intrinsics.areEqual(this.LIZIZ, c549030LYk.LIZIZ) && this.LIZJ == c549030LYk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c549030LYk.LIZLLL) && Intrinsics.areEqual(this.LJ, c549030LYk.LJ) && Intrinsics.areEqual(this.LJFF, c549030LYk.LJFF) && Intrinsics.areEqual(this.LJI, c549030LYk.LJI) && Intrinsics.areEqual(this.LJII, c549030LYk.LJII) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.LJII;
        return (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", imageList=");
        sb.append(this.LIZIZ);
        sb.append(", needDownload=");
        sb.append(this.LIZJ);
        sb.append(", algEffectId=");
        sb.append(this.LIZLLL);
        sb.append(", algorithmJsonFile=");
        sb.append(this.LJ);
        sb.append(", algorithmJsonConfig=");
        sb.append(this.LJFF);
        sb.append(", algorithmModels=");
        sb.append(this.LJI);
        sb.append(", algEffectRootPath=");
        sb.append(this.LJII);
        sb.append(", detectMobConfig=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C549030LYk(DetectScene detectScene, List list, boolean z, String str, String str2, String str3, int i) {
        this(detectScene, list, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, null, null, (i & 128) == 0 ? str3 : null);
    }

    public C549030LYk(DetectScene scene, List imageList, boolean z, String str, String str2, String str3, List list, String str4) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        this.LIZ = scene;
        this.LIZIZ = imageList;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = list;
        this.LJII = str4;
    }
}
