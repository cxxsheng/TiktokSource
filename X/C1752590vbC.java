package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752590vbC {
    public final String LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public long LJFF;
    public final Boolean LJI;
    public final boolean LJII;
    public final String LJIIIIZZ;
    public final BaseControllerListener<ImageInfo> LJIIIZ;
    public boolean LJIIJ;

    public C1752590vbC() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1752590vbC)) {
            return false;
        }
        C1752590vbC c1752590vbC = (C1752590vbC) obj;
        return Intrinsics.areEqual(this.LIZ, c1752590vbC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1752590vbC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1752590vbC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1752590vbC.LIZLLL) && this.LJ == c1752590vbC.LJ && this.LJFF == c1752590vbC.LJFF && Intrinsics.areEqual(this.LJI, c1752590vbC.LJI) && this.LJII == c1752590vbC.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1752590vbC.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1752590vbC.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        int i = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        int i2 = (((iHashCode4 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode5 = (((i2 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        BaseControllerListener<ImageInfo> baseControllerListener = this.LJIIIZ;
        return iHashCode6 + (baseControllerListener != null ? baseControllerListener.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorParams(scene=");
        sb.append(this.LIZ);
        sb.append(", emojiType=");
        sb.append(this.LIZIZ);
        sb.append(", isLocalRes=");
        sb.append(this.LIZJ);
        sb.append(", imageType=");
        sb.append(this.LIZLLL);
        sb.append(", isClickSend=");
        sb.append(this.LJ);
        sb.append(", startTime=");
        sb.append(this.LJFF);
        sb.append(", isSelectPage=");
        sb.append(this.LJI);
        sb.append(", monitorPanelEmojiLoad=");
        sb.append(this.LJII);
        sb.append(", emojiTypeKey=");
        sb.append(this.LJIIIIZZ);
        sb.append(", originListener=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1752590vbC(String scene, String str, Boolean bool, String str2, boolean z, Boolean bool2, boolean z2, String str3, BaseControllerListener baseControllerListener, int i) {
        z = (i & 16) != 0 ? false : z;
        bool2 = (i & 64) != 0 ? null : bool2;
        z2 = (i & 128) != 0 ? false : z2;
        str3 = (i & 256) != 0 ? null : str3;
        baseControllerListener = (i & 512) != 0 ? null : baseControllerListener;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = str2;
        this.LJ = z;
        this.LJFF = 0L;
        this.LJI = bool2;
        this.LJII = z2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = baseControllerListener;
    }
}
