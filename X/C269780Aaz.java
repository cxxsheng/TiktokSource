package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aaz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269780Aaz implements InterfaceC269810Ab2 {
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final MusicPanel LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final Integer LJI;
    public final Boolean LJII;

    public C269780Aaz() {
        this(null, null, null, null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269780Aaz)) {
            return false;
        }
        C269780Aaz c269780Aaz = (C269780Aaz) obj;
        return Intrinsics.areEqual(this.LIZ, c269780Aaz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269780Aaz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c269780Aaz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c269780Aaz.LIZLLL) && Intrinsics.areEqual(this.LJ, c269780Aaz.LJ) && Intrinsics.areEqual(this.LJFF, c269780Aaz.LJFF) && Intrinsics.areEqual(this.LJI, c269780Aaz.LJI) && Intrinsics.areEqual(this.LJII, c269780Aaz.LJII);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        MusicPanel musicPanel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (musicPanel == null ? 0 : musicPanel.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        return iHashCode7 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentCmd(switch=");
        sb.append(this.LIZ);
        sb.append(", audienceSingEnable=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(", musicPanel=");
        sb.append(this.LIZLLL);
        sb.append(", showMainDialog=");
        sb.append(this.LJ);
        sb.append(", showMainDialogEnterFrom=");
        sb.append(this.LJFF);
        sb.append(", openSource=");
        sb.append(this.LJI);
        sb.append(", isOpenVideoChorus=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269780Aaz(Integer num, Boolean bool, String str, MusicPanel musicPanel, Boolean bool2, String str2, Integer num2, Boolean bool3, int i) {
        num = (i & 1) != 0 ? null : num;
        bool = (i & 2) != 0 ? null : bool;
        str = (i & 4) != 0 ? null : str;
        musicPanel = (i & 8) != 0 ? null : musicPanel;
        bool2 = (i & 16) != 0 ? Boolean.FALSE : bool2;
        str2 = (i & 32) != 0 ? null : str2;
        num2 = (i & 64) != 0 ? null : num2;
        bool3 = (i & 128) != 0 ? null : bool3;
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = musicPanel;
        this.LJ = bool2;
        this.LJFF = str2;
        this.LJI = num2;
        this.LJII = bool3;
    }
}
