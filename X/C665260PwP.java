package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.PlayType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665260PwP extends C665270PwQ {

    @SerializedName("dress_id")
    public final String LJ;

    @SerializedName("play_type")
    public PlayType LJFF;

    @SerializedName("background_color")
    public String LJI;

    @SerializedName("style_type")
    public Integer LJII;

    @SerializedName("force_play")
    public boolean LJIIIIZZ;

    @SerializedName("target_score")
    public long LJIIIZ;

    @SerializedName("sponsor_avatar_url")
    public String LJIIJ;

    @SerializedName("hat_url")
    public String LJIIJJI;

    public final String LJI() {
        return this.LJI;
    }

    public final String LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final PlayType LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LJIIJ;
    }

    public final Integer LJIIL() {
        return this.LJII;
    }

    public final long LJIILIIL() {
        return this.LJIIIZ;
    }

    @Override // X.C665270PwQ
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeatWidgetElementInfo( ");
        sb.append(LIZ().name());
        sb.append(", forcr_play=");
        sb.append(this.LJIIIIZZ);
        sb.append(", visible = ");
        sb.append(LIZLLL());
        sb.append(", userId = ");
        sb.append(LIZJ());
        sb.append(", position = ");
        sb.append(LIZIZ());
        sb.append(", dressId=");
        sb.append(this.LJ);
        sb.append(", playType=");
        sb.append(this.LJFF);
        sb.append(", backgroundColor=");
        sb.append(this.LJI);
        sb.append(", styleType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJIILJJIL(PlayType playType) {
        this.LJFF = playType;
    }

    @Override // X.C665270PwQ
    public final boolean LJ(C665270PwQ c665270PwQ) {
        if (!super.LJ(c665270PwQ)) {
            return false;
        }
        if (this == c665270PwQ) {
            return true;
        }
        if (c665270PwQ == null || !Intrinsics.areEqual(C665260PwP.class, c665270PwQ.getClass())) {
            return false;
        }
        C665260PwP c665260PwP = (C665260PwP) c665270PwQ;
        if (!Intrinsics.areEqual(this.LJ, c665260PwP.LJ) || this.LJFF != c665260PwP.LJFF || !Intrinsics.areEqual(this.LJI, c665260PwP.LJI) || !Intrinsics.areEqual(this.LJII, c665260PwP.LJII) || this.LJIIIIZZ != c665260PwP.LJIIIIZZ || this.LJIIIZ != c665260PwP.LJIIIZ || !Intrinsics.areEqual(this.LJIIJ, c665260PwP.LJIIJ) || !Intrinsics.areEqual(this.LJIIJJI, c665260PwP.LJIIJJI)) {
            return false;
        }
        return true;
    }

    public C665260PwP(String str, PlayType playType, String str2, Integer num, boolean z, long j, String str3, String str4) {
        super(SeatItemId.UNKNOWN, 0, "", -1);
        this.LJ = str;
        this.LJFF = playType;
        this.LJI = str2;
        this.LJII = num;
        this.LJIIIIZZ = z;
        this.LJIIIZ = j;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
    }
}
