package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPB {
    public final AiPortraitModelListResponse LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0GPB() {
        String str = null;
        this(str, str, str, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GPB)) {
            return false;
        }
        C0GPB c0gpb = (C0GPB) obj;
        return Intrinsics.areEqual(this.LIZ, c0gpb.LIZ) && this.LIZIZ == c0gpb.LIZIZ && this.LIZJ == c0gpb.LIZJ && this.LIZLLL == c0gpb.LIZLLL && Intrinsics.areEqual(this.LJ, c0gpb.LJ) && Intrinsics.areEqual(this.LJFF, c0gpb.LJFF) && Intrinsics.areEqual(this.LJI, c0gpb.LJI) && Intrinsics.areEqual(this.LJII, c0gpb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0gpb.LJIIIIZZ);
    }

    public final int hashCode() {
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZ;
        int iHashCode = (((((((aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoraMultiPortraitManagerUISceneStates(aiPortraitModelListResp=");
        sb.append(this.LIZ);
        sb.append(", remainingTimes=");
        sb.append(this.LIZIZ);
        sb.append(", dailyRemainingTimes=");
        sb.append(this.LIZJ);
        sb.append(", enableMarginTopEvent=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", shootWay=");
        sb.append(this.LJFF);
        sb.append(", tabName=");
        sb.append(this.LJI);
        sb.append(", aiEntrance=");
        sb.append(this.LJII);
        sb.append(", aigcType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0GPB(String str, String str2, String str3, int i) {
        int i2;
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        if ((i & 2) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        this(null, i2, (i & 4) == 0 ? 0 : -1, false, null, (i & 32) != 0 ? null : str6, null, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str4);
    }

    public static C0GPB LIZ(C0GPB c0gpb, AiPortraitModelListResponse aiPortraitModelListResponse, int i, int i2, boolean z, String str, String str2, int i3) {
        String str3;
        String str4;
        String str5 = str2;
        String str6 = str;
        boolean z2 = z;
        int i4 = i2;
        int i5 = i;
        AiPortraitModelListResponse aiPortraitModelListResponse2 = aiPortraitModelListResponse;
        if ((i3 & 1) != 0) {
            aiPortraitModelListResponse2 = c0gpb.LIZ;
        }
        if ((i3 & 2) != 0) {
            i5 = c0gpb.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i4 = c0gpb.LIZJ;
        }
        if ((i3 & 8) != 0) {
            z2 = c0gpb.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            str6 = c0gpb.LJ;
        }
        String str7 = null;
        if ((i3 & 32) != 0) {
            str3 = c0gpb.LJFF;
        } else {
            str3 = null;
        }
        if ((i3 & 64) != 0) {
            str5 = c0gpb.LJI;
        }
        if ((i3 & 128) != 0) {
            str4 = c0gpb.LJII;
        } else {
            str4 = null;
        }
        if ((i3 & 256) != 0) {
            str7 = c0gpb.LJIIIIZZ;
        }
        c0gpb.getClass();
        return new C0GPB(aiPortraitModelListResponse2, i5, i4, z2, str6, str3, str5, str4, str7);
    }

    public C0GPB(AiPortraitModelListResponse aiPortraitModelListResponse, int i, int i2, boolean z, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = aiPortraitModelListResponse;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
