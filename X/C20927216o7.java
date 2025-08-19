package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16o7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20927216o7 {
    public final PkBaseDataContext.PKModType LIZ;
    public final long LIZIZ;
    public final C20927316o8 LIZJ;
    public final C1758210vkG LIZLLL;
    public final C20927716oC LJ;
    public final C20927916oE LJFF;
    public final IBattleShellConfig LJI;
    public final ISpecifyGiftConfig LJII;
    public final AnonymousClass1744 LJIIIIZZ;
    public final long LJIIIZ;
    public final AnonymousClass1743 LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20927216o7)) {
            return false;
        }
        C20927216o7 c20927216o7 = (C20927216o7) obj;
        return this.LIZ == c20927216o7.LIZ && this.LIZIZ == c20927216o7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20927216o7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20927216o7.LIZLLL) && Intrinsics.areEqual(this.LJ, c20927216o7.LJ) && Intrinsics.areEqual(this.LJFF, c20927216o7.LJFF) && Intrinsics.areEqual(this.LJI, c20927216o7.LJI) && Intrinsics.areEqual(this.LJII, c20927216o7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c20927216o7.LJIIIIZZ) && this.LJIIIZ == c20927216o7.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c20927216o7.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        C20927316o8 c20927316o8 = this.LIZJ;
        int iHashCode2 = (i + (c20927316o8 == null ? 0 : c20927316o8.hashCode())) * 31;
        C1758210vkG c1758210vkG = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (c1758210vkG == null ? 0 : c1758210vkG.hashCode())) * 31;
        C20927716oC c20927716oC = this.LJ;
        int iHashCode4 = (iHashCode3 + (c20927716oC == null ? 0 : c20927716oC.hashCode())) * 31;
        C20927916oE c20927916oE = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c20927916oE == null ? 0 : c20927916oE.hashCode())) * 31;
        IBattleShellConfig iBattleShellConfig = this.LJI;
        int iHashCode6 = (iHashCode5 + (iBattleShellConfig == null ? 0 : iBattleShellConfig.hashCode())) * 31;
        ISpecifyGiftConfig iSpecifyGiftConfig = this.LJII;
        int iHashCode7 = (((iHashCode6 + (iSpecifyGiftConfig != null ? iSpecifyGiftConfig.hashCode() : 0)) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        long j2 = this.LJIIIZ;
        return ((iHashCode7 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "MultiBattleDataContext(type=" + this.LIZ + ", duration=" + this.LIZIZ + ", firstPkData=" + this.LIZJ + ", inviteData=" + this.LIZLLL + ", voteOpenData=" + this.LJ + ", customPKData=" + this.LJFF + ", shellConfig=" + this.LJI + ", specifyGiftConfig=" + this.LJII + ", multiPlayMode=" + this.LJIIIIZZ + ", decideDuration=" + this.LJIIIZ + ", pageSource=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C20927216o7(PkBaseDataContext.PKModType pKModType, long j, C20927316o8 c20927316o8, C1758210vkG c1758210vkG, C20927716oC c20927716oC, C20927916oE c20927916oE, IBattleShellConfig iBattleShellConfig, AnonymousClass1744 anonymousClass1744, long j2, AnonymousClass1743 anonymousClass1743) {
        this(pKModType, j, c20927316o8, c1758210vkG, c20927716oC, c20927916oE, iBattleShellConfig, null, anonymousClass1744, j2, anonymousClass1743);
    }

    public C20927216o7(PkBaseDataContext.PKModType type, long j, C20927316o8 c20927316o8, C1758210vkG c1758210vkG, C20927716oC c20927716oC, C20927916oE c20927916oE, IBattleShellConfig iBattleShellConfig, ISpecifyGiftConfig iSpecifyGiftConfig, AnonymousClass1744 multiPlayMode, long j2, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(multiPlayMode, "multiPlayMode");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.LIZ = type;
        this.LIZIZ = j;
        this.LIZJ = c20927316o8;
        this.LIZLLL = c1758210vkG;
        this.LJ = c20927716oC;
        this.LJFF = c20927916oE;
        this.LJI = iBattleShellConfig;
        this.LJII = iSpecifyGiftConfig;
        this.LJIIIIZZ = multiPlayMode;
        this.LJIIIZ = j2;
        this.LJIIJ = pageSource;
    }
}
