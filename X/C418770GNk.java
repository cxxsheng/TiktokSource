package X;

import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingTopRightStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418770GNk {
    public final String LIZ;
    public final Integer LIZIZ;
    public final long LIZJ;
    public final CharSequence LIZLLL;
    public final UnifyAIGCEditLoadingState LJ;
    public final UnifyAIGCLoadingSceneDisplay LJFF;
    public final UnifyAIGCLoadingSceneType LJI;
    public final UnifyAIGCEditLoadingRetryState LJII;
    public final C416920GGh LJIIIIZZ;
    public final Integer LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final Boolean LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;
    public final C418750GNi LJIILLIIL;
    public final CharSequence LJIIZILJ;
    public final String LJIJ;
    public final int LJIJI;
    public final UnifyAIGCLoadingTopRightStatus LJIJJ;
    public final boolean LJIJJLI;
    public final int LJIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C418770GNk() {
        this(null, 0 == true ? 1 : 0, false, 8388607);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418770GNk)) {
            return false;
        }
        C418770GNk c418770GNk = (C418770GNk) obj;
        return Intrinsics.areEqual(this.LIZ, c418770GNk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c418770GNk.LIZIZ) && this.LIZJ == c418770GNk.LIZJ && Intrinsics.areEqual(this.LIZLLL, c418770GNk.LIZLLL) && this.LJ == c418770GNk.LJ && this.LJFF == c418770GNk.LJFF && this.LJI == c418770GNk.LJI && this.LJII == c418770GNk.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c418770GNk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c418770GNk.LJIIIZ) && this.LJIIJ == c418770GNk.LJIIJ && this.LJIIJJI == c418770GNk.LJIIJJI && this.LJIIL == c418770GNk.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c418770GNk.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c418770GNk.LJIILJJIL) && this.LJIILL == c418770GNk.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c418770GNk.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c418770GNk.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c418770GNk.LJIJ) && this.LJIJI == c418770GNk.LJIJI && this.LJIJJ == c418770GNk.LJIJJ && this.LJIJJLI == c418770GNk.LJIJJLI && this.LJIL == c418770GNk.LJIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        CharSequence charSequence = this.LIZLLL;
        int iHashCode3 = (i + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState = this.LJ;
        int iHashCode4 = (((iHashCode3 + (unifyAIGCEditLoadingState == null ? 0 : unifyAIGCEditLoadingState.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType = this.LJI;
        int iHashCode5 = (iHashCode4 + (unifyAIGCLoadingSceneType == null ? 0 : unifyAIGCLoadingSceneType.hashCode())) * 31;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = this.LJII;
        int iHashCode6 = (iHashCode5 + (unifyAIGCEditLoadingRetryState == null ? 0 : unifyAIGCEditLoadingRetryState.hashCode())) * 31;
        C416920GGh c416920GGh = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (c416920GGh == null ? 0 : c416920GGh.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode8 = (((((((iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        Boolean bool = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LJIILJJIL;
        int iHashCode10 = (((((((iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL.hashCode()) * 31) + this.LJIIZILJ.hashCode()) * 31;
        String str3 = this.LJIJ;
        return ((((((((iHashCode10 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIJI) * 31) + this.LJIJJ.hashCode()) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + this.LJIL;
    }

    public final String toString() {
        return "UnifyAIGCEditLoadingSceneStates(bgRes=" + this.LIZ + ", bgResAlpha=" + this.LIZIZ + ", duration=" + this.LIZJ + ", description=" + ((Object) this.LIZLLL) + ", loadingState=" + this.LJ + ", display=" + this.LJFF + ", type=" + this.LJI + ", retryBtnState=" + this.LJII + ", retryData=" + this.LJIIIIZZ + ", progress=" + this.LJIIIZ + ", enableSyncToAsync=" + this.LJIIJ + ", enableNoticeTitle=" + this.LJIIJJI + ", enableSaveDraft=" + this.LJIIL + ", noticeBtnCanClick=" + this.LJIILIIL + ", noticeBtnText=" + this.LJIILJJIL + ", isCreateRole=" + this.LJIILL + ", avatarState=" + this.LJIILLIIL + ", keywords=" + ((Object) this.LJIIZILJ) + ", bottomMsg=" + this.LJIJ + ", waitingShowNotice=" + this.LJIJI + ", topRightBtnStatus=" + this.LJIJJ + ", showBottomPanel=" + this.LJIJJLI + ", bottomMargin=" + this.LJIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C418770GNk(String str, UnifyAIGCEditLoadingState unifyAIGCEditLoadingState, boolean z, int i) {
        long j;
        UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay;
        boolean z2;
        boolean z3;
        C418750GNi c418750GNi;
        String str2;
        boolean z4 = z;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState2 = unifyAIGCEditLoadingState;
        Object[] objArr = 0;
        String str3 = (i & 1) != 0 ? null : str;
        if ((i & 4) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        unifyAIGCEditLoadingState2 = (i & 16) != 0 ? null : unifyAIGCEditLoadingState2;
        if ((i & 32) != 0) {
            unifyAIGCLoadingSceneDisplay = UnifyAIGCLoadingSceneDisplay.PROP;
        } else {
            unifyAIGCLoadingSceneDisplay = null;
        }
        Object[] objArr2 = 0;
        if ((i & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z4 = (i & 2048) != 0 ? false : z4;
        if ((i & 4096) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((65536 & i) != 0) {
            c418750GNi = new C418750GNi((boolean) (objArr2 == true ? 1 : 0), (List) (objArr == true ? 1 : 0), 7);
        } else {
            c418750GNi = null;
        }
        if ((131072 & i) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(str3, null, j, null, unifyAIGCEditLoadingState2, unifyAIGCLoadingSceneDisplay, null, null, null, null, z2, z4, z3, null, null, false, c418750GNi, str2, null, (524288 & i) != 0 ? -1 : 0, (i & 1048576) != 0 ? UnifyAIGCLoadingTopRightStatus.GONE : null, false, 0);
    }

    public C418770GNk(String str, Integer num, long j, CharSequence charSequence, UnifyAIGCEditLoadingState unifyAIGCEditLoadingState, UnifyAIGCLoadingSceneDisplay display, UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, C416920GGh c416920GGh, Integer num2, boolean z, boolean z2, boolean z3, Boolean bool, String str2, boolean z4, C418750GNi avatarState, CharSequence keywords, String str3, int i, UnifyAIGCLoadingTopRightStatus topRightBtnStatus, boolean z5, int i2) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(avatarState, "avatarState");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(topRightBtnStatus, "topRightBtnStatus");
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = j;
        this.LIZLLL = charSequence;
        this.LJ = unifyAIGCEditLoadingState;
        this.LJFF = display;
        this.LJI = unifyAIGCLoadingSceneType;
        this.LJII = unifyAIGCEditLoadingRetryState;
        this.LJIIIIZZ = c416920GGh;
        this.LJIIIZ = num2;
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        this.LJIIL = z3;
        this.LJIILIIL = bool;
        this.LJIILJJIL = str2;
        this.LJIILL = z4;
        this.LJIILLIIL = avatarState;
        this.LJIIZILJ = keywords;
        this.LJIJ = str3;
        this.LJIJI = i;
        this.LJIJJ = topRightBtnStatus;
        this.LJIJJLI = z5;
        this.LJIL = i2;
    }

    public static C418770GNk LIZ(C418770GNk c418770GNk, String str, Integer num, long j, CharSequence charSequence, UnifyAIGCEditLoadingState unifyAIGCEditLoadingState, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType, UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, C416920GGh c416920GGh, Integer num2, boolean z, boolean z2, boolean z3, Boolean bool, String str2, boolean z4, C418750GNi c418750GNi, CharSequence charSequence2, String str3, int i, UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatus, boolean z5, int i2, int i3) {
        int i4 = i2;
        UnifyAIGCLoadingTopRightStatus topRightBtnStatus = unifyAIGCLoadingTopRightStatus;
        CharSequence keywords = charSequence2;
        C418750GNi avatarState = c418750GNi;
        boolean z6 = z4;
        String str4 = str2;
        long j2 = j;
        boolean z7 = z2;
        Integer num3 = num;
        String str5 = str;
        boolean z8 = z;
        C416920GGh c416920GGh2 = c416920GGh;
        int i5 = i;
        UnifyAIGCLoadingSceneType unifyAIGCLoadingSceneType2 = unifyAIGCLoadingSceneType;
        Boolean bool2 = bool;
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState2 = unifyAIGCEditLoadingRetryState;
        UnifyAIGCLoadingSceneDisplay display = unifyAIGCLoadingSceneDisplay;
        String str6 = str3;
        boolean z9 = z3;
        CharSequence charSequence3 = charSequence;
        boolean z10 = z5;
        Integer num4 = num2;
        UnifyAIGCEditLoadingState unifyAIGCEditLoadingState2 = unifyAIGCEditLoadingState;
        if ((i3 & 1) != 0) {
            str5 = c418770GNk.LIZ;
        }
        if ((i3 & 2) != 0) {
            num3 = c418770GNk.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            j2 = c418770GNk.LIZJ;
        }
        if ((i3 & 8) != 0) {
            charSequence3 = c418770GNk.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            unifyAIGCEditLoadingState2 = c418770GNk.LJ;
        }
        if ((i3 & 32) != 0) {
            display = c418770GNk.LJFF;
        }
        if ((i3 & 64) != 0) {
            unifyAIGCLoadingSceneType2 = c418770GNk.LJI;
        }
        if ((i3 & 128) != 0) {
            unifyAIGCEditLoadingRetryState2 = c418770GNk.LJII;
        }
        if ((i3 & 256) != 0) {
            c416920GGh2 = c418770GNk.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            num4 = c418770GNk.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            z8 = c418770GNk.LJIIJ;
        }
        if ((i3 & 2048) != 0) {
            z7 = c418770GNk.LJIIJJI;
        }
        if ((i3 & 4096) != 0) {
            z9 = c418770GNk.LJIIL;
        }
        if ((i3 & 8192) != 0) {
            bool2 = c418770GNk.LJIILIIL;
        }
        if ((i3 & 16384) != 0) {
            str4 = c418770GNk.LJIILJJIL;
        }
        if ((32768 & i3) != 0) {
            z6 = c418770GNk.LJIILL;
        }
        if ((65536 & i3) != 0) {
            avatarState = c418770GNk.LJIILLIIL;
        }
        if ((131072 & i3) != 0) {
            keywords = c418770GNk.LJIIZILJ;
        }
        if ((262144 & i3) != 0) {
            str6 = c418770GNk.LJIJ;
        }
        if ((524288 & i3) != 0) {
            i5 = c418770GNk.LJIJI;
        }
        if ((1048576 & i3) != 0) {
            topRightBtnStatus = c418770GNk.LJIJJ;
        }
        if ((2097152 & i3) != 0) {
            z10 = c418770GNk.LJIJJLI;
        }
        if ((i3 & 4194304) != 0) {
            i4 = c418770GNk.LJIL;
        }
        c418770GNk.getClass();
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(avatarState, "avatarState");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(topRightBtnStatus, "topRightBtnStatus");
        UnifyAIGCLoadingTopRightStatus unifyAIGCLoadingTopRightStatus2 = topRightBtnStatus;
        boolean z11 = z10;
        int i6 = i4;
        return new C418770GNk(str5, num3, j2, charSequence3, unifyAIGCEditLoadingState2, display, unifyAIGCLoadingSceneType2, unifyAIGCEditLoadingRetryState2, c416920GGh2, num4, z8, z7, z9, bool2, str4, z6, avatarState, keywords, str6, i5, unifyAIGCLoadingTopRightStatus2, z11, i6);
    }
}
