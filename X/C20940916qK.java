package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20940916qK {
    public final List<IBattleRivalTag> LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final IBattleConfigSetting LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final IClientAttachedInfo LJIIJ;
    public final String LJIIJJI;
    public final HashMap<String, String> LJIIL;

    public C20940916qK() {
        this(null, null, 0, null, 0, null, null, 0, 0L, null, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20940916qK)) {
            return false;
        }
        C20940916qK c20940916qK = (C20940916qK) obj;
        return Intrinsics.areEqual(this.LIZ, c20940916qK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20940916qK.LIZIZ) && this.LIZJ == c20940916qK.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20940916qK.LIZLLL) && this.LJ == c20940916qK.LJ && this.LJFF == c20940916qK.LJFF && Intrinsics.areEqual(this.LJI, c20940916qK.LJI) && Intrinsics.areEqual(this.LJII, c20940916qK.LJII) && this.LJIIIIZZ == c20940916qK.LJIIIIZZ && this.LJIIIZ == c20940916qK.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c20940916qK.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c20940916qK.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c20940916qK.LJIIL);
    }

    public final int hashCode() {
        List<IBattleRivalTag> list = this.LIZ;
        int iHashCode = (((((((((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        IBattleConfigSetting iBattleConfigSetting = this.LJI;
        int iHashCode2 = (iHashCode + (iBattleConfigSetting == null ? 0 : iBattleConfigSetting.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        long j = this.LJIIIZ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LJIIJ;
        int iHashCode4 = (i + (iClientAttachedInfo == null ? 0 : iClientAttachedInfo.hashCode())) * 31;
        String str2 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap<String, String> map = this.LJIIL;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "PkInviteParams(rivalTag=" + this.LIZ + ", theme=" + this.LIZIZ + ", duration=" + this.LIZJ + ", activityName=" + this.LIZLLL + ", inviteSource=" + this.LJ + ", multiPkMode=" + this.LJFF + ", battleConfigSetting=" + this.LJI + ", battleAttachedInfo=" + this.LJII + ", inviteIndex=" + this.LJIIIIZZ + ", decideDuration=" + this.LJIIIZ + ", clientAttachedInfo=" + this.LJIIJ + ", gameId=" + this.LJIIJJI + ", logMap=" + this.LJIIL + ')';
    }

    public C20940916qK(List list, String str, int i, String str2, int i2, IBattleConfigSetting iBattleConfigSetting, String str3, int i3, long j, IClientAttachedInfo iClientAttachedInfo, String str4, HashMap map, int i4) {
        String theme = str;
        int iLJII = i;
        String activityName = str2;
        int i5 = i2;
        IBattleConfigSetting iBattleConfigSetting2 = iBattleConfigSetting;
        int i6 = i3;
        long j2 = j;
        IClientAttachedInfo iClientAttachedInfo2 = iClientAttachedInfo;
        String str5 = str4;
        List list2 = (i4 & 1) != 0 ? null : list;
        theme = (i4 & 2) != 0 ? AnonymousClass1768.LJIIJ() : theme;
        iLJII = (i4 & 4) != 0 ? AnonymousClass1768.LJII() : iLJII;
        activityName = (i4 & 8) != 0 ? "" : activityName;
        i5 = (i4 & 16) != 0 ? 0 : i5;
        iBattleConfigSetting2 = (i4 & 64) != 0 ? null : iBattleConfigSetting2;
        String str6 = (i4 & 128) == 0 ? str3 : "";
        i6 = (i4 & 256) != 0 ? 0 : i6;
        j2 = (i4 & 512) != 0 ? 0L : j2;
        iClientAttachedInfo2 = (i4 & 1024) != 0 ? null : iClientAttachedInfo2;
        str5 = (i4 & 2048) != 0 ? null : str5;
        HashMap map2 = (i4 & 4096) == 0 ? map : null;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.LIZ = list2;
        this.LIZIZ = theme;
        this.LIZJ = iLJII;
        this.LIZLLL = activityName;
        this.LJ = i5;
        this.LJFF = 0;
        this.LJI = iBattleConfigSetting2;
        this.LJII = str6;
        this.LJIIIIZZ = i6;
        this.LJIIIZ = j2;
        this.LJIIJ = iClientAttachedInfo2;
        this.LJIIJJI = str5;
        this.LJIIL = map2;
    }
}
