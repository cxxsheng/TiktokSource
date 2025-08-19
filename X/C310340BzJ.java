package X;

import com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310340BzJ {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public long LJ;
    public String LJFF;
    public int LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public IMessageBoardInfo LJIIJ;
    public long LJIIJJI;
    public long LJIIL;

    public C310340BzJ() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C310340BzJ)) {
            return false;
        }
        C310340BzJ c310340BzJ = (C310340BzJ) obj;
        return this.LIZ == c310340BzJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c310340BzJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c310340BzJ.LIZJ) && this.LIZLLL == c310340BzJ.LIZLLL && this.LJ == c310340BzJ.LJ && Intrinsics.areEqual(this.LJFF, c310340BzJ.LJFF) && this.LJI == c310340BzJ.LJI && this.LJII == c310340BzJ.LJII && this.LJIIIIZZ == c310340BzJ.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c310340BzJ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c310340BzJ.LJIIJ) && this.LJIIJJI == c310340BzJ.LJIIJJI && this.LJIIL == c310340BzJ.LJIIL;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        int i = this.LJII ? 1231 : 1237;
        long j2 = this.LJIIIIZZ;
        int iHashCode3 = (((((iHashCode2 + i) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIIZ.hashCode()) * 31;
        IMessageBoardInfo iMessageBoardInfo = this.LJIIJ;
        int iHashCode4 = iMessageBoardInfo == null ? 0 : iMessageBoardInfo.hashCode();
        long j3 = this.LJIIJJI;
        int i2 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIL;
        return i2 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "AudienceLogParams(isAutoApproved=" + this.LIZ + ", connectionType=" + this.LIZIZ + ", fromUserId=" + this.LIZJ + ", applySource=" + this.LIZLLL + ", roomId=" + this.LJ + ", anchorId=" + this.LJFF + ", initLinkType=" + this.LJI + ", isLinkMicQuickInvite=" + this.LJII + ", talkDuration=" + this.LJIIIIZZ + ", rechargeParam=" + this.LJIIIZ + ", messageBoardInfo=" + this.LJIIJ + ", waitTime=" + this.LJIIJJI + ", watchDuration=" + this.LJIIL + ')';
    }

    public C310340BzJ(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = false;
        this.LIZIZ = "apply";
        this.LIZJ = "0";
        this.LIZLLL = 0;
        this.LJ = 0L;
        this.LJFF = "0";
        this.LJI = 2;
        this.LJII = false;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = linkedHashMap;
        this.LJIIJ = null;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
    }
}
