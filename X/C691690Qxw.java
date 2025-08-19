package X;

import android.text.TextUtils;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691690Qxw {
    public final TextUtils.TruncateAt LIZ;
    public final C693630R2o<AVMusic> LIZIZ;
    public final JediBooleanEvent LIZJ;
    public final Boolean LIZLLL;
    public final JediBooleanEvent LJ;
    public final CharSequence LJFF;
    public final UIEvent<Boolean> LJI;
    public final UIEvent<Boolean> LJII;
    public final Boolean LJIIIIZZ;
    public final Function1<Boolean, Unit> LJIIIZ;
    public final CharSequence LJIIJ;
    public final C693630R2o<AVMusic> LJIIJJI;
    public final JediBooleanEvent LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C691690Qxw)) {
            return false;
        }
        C691690Qxw c691690Qxw = (C691690Qxw) obj;
        return this.LIZ == c691690Qxw.LIZ && Intrinsics.areEqual(this.LIZIZ, c691690Qxw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c691690Qxw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c691690Qxw.LIZLLL) && Intrinsics.areEqual(this.LJ, c691690Qxw.LJ) && Intrinsics.areEqual(this.LJFF, c691690Qxw.LJFF) && Intrinsics.areEqual(this.LJI, c691690Qxw.LJI) && Intrinsics.areEqual(this.LJII, c691690Qxw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c691690Qxw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c691690Qxw.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c691690Qxw.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c691690Qxw.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c691690Qxw.LJIIL);
    }

    public final int hashCode() {
        TextUtils.TruncateAt truncateAt = this.LIZ;
        int iHashCode = (((((truncateAt == null ? 0 : truncateAt.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        CharSequence charSequence = this.LJFF;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        UIEvent<Boolean> uIEvent = this.LJI;
        int iHashCode4 = (iHashCode3 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Boolean> uIEvent2 = this.LJII;
        int iHashCode5 = (iHashCode4 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode6 = (((iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31;
        CharSequence charSequence2 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        C693630R2o<AVMusic> c693630R2o = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.LJIIL;
        return iHashCode8 + (jediBooleanEvent != null ? jediBooleanEvent.hashCode() : 0);
    }

    public final String toString() {
        return "MusicEntranceStates(textTruncateAt=" + this.LIZ + ", music=" + this.LIZIZ + ", isLoading=" + this.LIZJ + ", needShowDeleteBtn=" + this.LIZLLL + ", needLoadingWhenStreamDownload=" + this.LJ + ", entranceText=" + ((Object) this.LJFF) + ", showDelete=" + this.LJI + ", updateDeleteStatusWithMusicCheck=" + this.LJII + ", showVolumeChangePrompt=" + this.LJIIIIZZ + ", bubbleStatus=" + this.LJIIIZ + ", applyBubbleText=" + ((Object) this.LJIIJ) + ", applyBubbleMusic=" + this.LJIIJJI + ", showMusicApplyBubble=" + this.LJIIL + ')';
    }

    public /* synthetic */ C691690Qxw(C693630R2o c693630R2o, JediBooleanEvent jediBooleanEvent, Boolean bool, JediBooleanEvent jediBooleanEvent2, CharSequence charSequence, Function1 function1, int i) {
        this(null, c693630R2o, jediBooleanEvent, (i & 8) != 0 ? Boolean.TRUE : bool, jediBooleanEvent2, (i & 32) != 0 ? null : charSequence, null, null, null, (i & 512) != 0 ? AFLambdaS371S0000000_16.get$arr$(468) : function1, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C691690Qxw(TextUtils.TruncateAt truncateAt, C693630R2o<? extends AVMusic> music, JediBooleanEvent isLoading, Boolean bool, JediBooleanEvent needLoadingWhenStreamDownload, CharSequence charSequence, UIEvent<Boolean> uIEvent, UIEvent<Boolean> uIEvent2, Boolean bool2, Function1<? super Boolean, Unit> bubbleStatus, CharSequence charSequence2, C693630R2o<? extends AVMusic> c693630R2o, JediBooleanEvent jediBooleanEvent) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        Intrinsics.checkNotNullParameter(needLoadingWhenStreamDownload, "needLoadingWhenStreamDownload");
        Intrinsics.checkNotNullParameter(bubbleStatus, "bubbleStatus");
        this.LIZ = truncateAt;
        this.LIZIZ = music;
        this.LIZJ = isLoading;
        this.LIZLLL = bool;
        this.LJ = needLoadingWhenStreamDownload;
        this.LJFF = charSequence;
        this.LJI = uIEvent;
        this.LJII = uIEvent2;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = bubbleStatus;
        this.LJIIJ = charSequence2;
        this.LJIIJJI = c693630R2o;
        this.LJIIL = jediBooleanEvent;
    }

    public static C691690Qxw LIZ(C691690Qxw c691690Qxw, TextUtils.TruncateAt truncateAt, C693630R2o c693630R2o, JediBooleanEvent jediBooleanEvent, Boolean bool, JediBooleanEvent jediBooleanEvent2, CharSequence charSequence, UIEvent uIEvent, UIEvent uIEvent2, Boolean bool2, CharSequence charSequence2, C693630R2o c693630R2o2, JediBooleanEvent jediBooleanEvent3, int i) {
        Function1<Boolean, Unit> bubbleStatus;
        JediBooleanEvent jediBooleanEvent4 = jediBooleanEvent3;
        C693630R2o c693630R2o3 = c693630R2o2;
        CharSequence charSequence3 = charSequence2;
        Boolean bool3 = bool2;
        UIEvent uIEvent3 = uIEvent2;
        UIEvent uIEvent4 = uIEvent;
        CharSequence charSequence4 = charSequence;
        JediBooleanEvent needLoadingWhenStreamDownload = jediBooleanEvent2;
        Boolean bool4 = bool;
        JediBooleanEvent isLoading = jediBooleanEvent;
        C693630R2o music = c693630R2o;
        TextUtils.TruncateAt truncateAt2 = truncateAt;
        if ((i & 1) != 0) {
            truncateAt2 = c691690Qxw.LIZ;
        }
        if ((i & 2) != 0) {
            music = c691690Qxw.LIZIZ;
        }
        if ((i & 4) != 0) {
            isLoading = c691690Qxw.LIZJ;
        }
        if ((i & 8) != 0) {
            bool4 = c691690Qxw.LIZLLL;
        }
        if ((i & 16) != 0) {
            needLoadingWhenStreamDownload = c691690Qxw.LJ;
        }
        if ((i & 32) != 0) {
            charSequence4 = c691690Qxw.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent4 = c691690Qxw.LJI;
        }
        if ((i & 128) != 0) {
            uIEvent3 = c691690Qxw.LJII;
        }
        if ((i & 256) != 0) {
            bool3 = c691690Qxw.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            bubbleStatus = c691690Qxw.LJIIIZ;
        } else {
            bubbleStatus = null;
        }
        if ((i & 1024) != 0) {
            charSequence3 = c691690Qxw.LJIIJ;
        }
        if ((i & 2048) != 0) {
            c693630R2o3 = c691690Qxw.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            jediBooleanEvent4 = c691690Qxw.LJIIL;
        }
        c691690Qxw.getClass();
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        Intrinsics.checkNotNullParameter(needLoadingWhenStreamDownload, "needLoadingWhenStreamDownload");
        Intrinsics.checkNotNullParameter(bubbleStatus, "bubbleStatus");
        return new C691690Qxw(truncateAt2, music, isLoading, bool4, needLoadingWhenStreamDownload, charSequence4, uIEvent4, uIEvent3, bool3, bubbleStatus, charSequence3, c693630R2o3, jediBooleanEvent4);
    }
}
