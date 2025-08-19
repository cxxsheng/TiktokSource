package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMColorEmotionItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857620yKb extends C1857660yKf {

    @SerializedName("roleTagStyle")
    public final int LJIJJLI;

    @SerializedName("showBlueVTag")
    public final boolean LJIL;

    @SerializedName("showYellowVTag")
    public final boolean LJJ;

    @SerializedName("userVerifyIconResId")
    public final Integer LJJI;

    @SerializedName("relationLabelTxt")
    public final String LJJIFFI;

    @SerializedName("missingCallResId")
    public final Integer LJJII;
    public final transient boolean LJJIII;

    @SerializedName("emotionState")
    public final IMColorEmotionItem LJJIIJ;

    @SerializedName("imColorRingShouldShow")
    public final int LJJIIJZLJL;

    @SerializedName("imColorRingFriendShow")
    public final Integer LJJIIZ;

    @SerializedName("incentiveChatState")
    public final C1860800yPj LJJIIZI;

    @Override // X.C1857660yKf
    public final boolean LJIIJJI() {
        return this.LJJIII;
    }

    public final IMColorEmotionItem LJIIL() {
        return this.LJJIIJ;
    }

    public final Integer LJIILIIL() {
        return this.LJJIIZ;
    }

    public final int LJIILJJIL() {
        return this.LJJIIJZLJL;
    }

    public final C1860800yPj LJIILL() {
        return this.LJJIIZI;
    }

    public final Integer LJIILLIIL() {
        return this.LJJII;
    }

    public final String LJIIZILJ() {
        return this.LJJIFFI;
    }

    public final int LJIJ() {
        return this.LJIJJLI;
    }

    public final boolean LJIJI() {
        return this.LJIL;
    }

    public final boolean LJIJJ() {
        return this.LJJ;
    }

    public final Integer LJIJJLI() {
        return this.LJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857620yKb(int i, boolean z, boolean z2, Integer num, String str, Integer num2, boolean z3, IMColorEmotionItem iMColorEmotionItem, int i2, Integer num3, C1860800yPj c1860800yPj, C1857660yKf delegate) {
        super(delegate.getId(), delegate.getType(), delegate.getTitle(), delegate.getAvatar(), delegate.getContent(), delegate.LJFF(), delegate.LIZIZ(), delegate.LJ(), delegate.LJII(), delegate.LJIIIZ, delegate.LJIIIZ(), delegate.LJIIJ(), delegate.LJIIIIZZ(), delegate.LJI(), delegate.LJIIJJI(), delegate.LJIILL, delegate.LJIILLIIL, delegate.LJIIZILJ, delegate.LJIJ, delegate.LJIJI, delegate.LJIJJ);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LJIJJLI = i;
        this.LJIL = z;
        this.LJJ = z2;
        this.LJJI = num;
        this.LJJIFFI = str;
        this.LJJII = num2;
        this.LJJIII = z3;
        this.LJJIIJ = iMColorEmotionItem;
        this.LJJIIJZLJL = i2;
        this.LJJIIZ = num3;
        this.LJJIIZI = c1860800yPj;
    }
}
