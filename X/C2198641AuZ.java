package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SentenceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198641AuZ extends AbstractC2198771Aum {
    public final Sentence LJ;
    public final SentenceType LJFF;
    public final Sentence LJI;
    public final NetLyricsLanguage LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public Boolean LJIIJ;
    public long LJIIJJI;

    @Override // X.AbstractC2198771Aum
    public final AbstractC2198771Aum LIZLLL() {
        return new C2198641AuZ(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI);
    }

    @Override // X.AbstractC2198871Auw, X.InterfaceC2198881Aux
    public final Object LIZ(InterfaceC2198881Aux oldData) {
        Boolean boolValueOf;
        Boolean bool;
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        if (!(oldData instanceof C2198641AuZ)) {
            return Boolean.FALSE;
        }
        C2198641AuZ c2198641AuZ = (C2198641AuZ) oldData;
        boolean z = c2198641AuZ.LJIIIIZZ;
        boolean z2 = this.LJIIIIZZ;
        Long lValueOf = null;
        if (z != z2) {
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(c2198641AuZ.LJIIJ, this.LJIIJ)) {
            bool = this.LJIIJ;
        } else {
            bool = null;
        }
        long j = c2198641AuZ.LJIIJJI;
        long j2 = this.LJIIJJI;
        if (j != j2) {
            lValueOf = Long.valueOf(j2);
        }
        return new C2198821Aur(lValueOf, boolValueOf, bool);
    }

    @Override // X.AbstractC2198871Auw, X.InterfaceC2198881Aux
    public final boolean LIZIZ(InterfaceC2198881Aux oldData) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        if (!(oldData instanceof C2198641AuZ)) {
            return false;
        }
        C2198641AuZ c2198641AuZ = (C2198641AuZ) oldData;
        if (c2198641AuZ.LJIIIIZZ != this.LJIIIIZZ || !Intrinsics.areEqual(c2198641AuZ.LJIIJ, this.LJIIJ) || c2198641AuZ.LJIIJJI != this.LJIIJJI) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2198871Auw, X.InterfaceC2198881Aux
    public final boolean LIZJ(InterfaceC2198881Aux oldData) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        if (!(oldData instanceof C2198641AuZ)) {
            return false;
        }
        C2198641AuZ c2198641AuZ = (C2198641AuZ) oldData;
        if (c2198641AuZ.LIZIZ != this.LIZIZ || c2198641AuZ.LIZLLL != this.LIZLLL || !Intrinsics.areEqual(c2198641AuZ.LJ, this.LJ) || !Intrinsics.areEqual(c2198641AuZ.LJI, this.LJI)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198641AuZ(LyricViewType viewType, int i, int i2, Sentence sentence, SentenceType sentenceType, Sentence sentence2, NetLyricsLanguage netLyricsLanguage, boolean z, int i3, Boolean bool, long j) {
        super(viewType, i, i2);
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        Intrinsics.checkNotNullParameter(sentenceType, "sentenceType");
        this.LJ = sentence;
        this.LJFF = sentenceType;
        this.LJI = sentence2;
        this.LJII = netLyricsLanguage;
        this.LJIIIIZZ = z;
        this.LJIIIZ = i3;
        this.LJIIJ = bool;
        this.LJIIJJI = j;
    }
}
