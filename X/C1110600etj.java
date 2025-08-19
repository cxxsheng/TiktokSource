package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0etj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1110600etj extends C1110520etb {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public String LIZLLL = "";

    @SerializedName("guide_resource")
    public String LJ = "";

    @SerializedName("guide_pic")
    public String LJFF = "";

    @SerializedName("left_button_text")
    public String LJI = "";

    @SerializedName("right_button_text")
    public String LJII = "";

    @SerializedName("right_button_icon")
    public String LJIIIIZZ = "";

    @SerializedName("right_button_badges")
    public String LJIIIZ = "";

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final void LJIILL() {
        this.LJI = "取消";
    }

    public final InterfaceC20076613aD LJII() {
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        simDataBuilder.setSourceID(this.LJ);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        c20121713hUCreatePlayItem.LIZIZ(this.LJ);
        c20121713hUCreatePlayItem.LIZJ = 0;
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
        return playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
    }

    @Override // X.C1110520etb
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HalfScreenDesktopGuideData(title=");
        sb.append(this.LIZJ);
        sb.append(", description=");
        sb.append(this.LIZLLL);
        sb.append(", guideResource=");
        sb.append(this.LJ);
        sb.append(", leftButtonText=");
        sb.append(this.LJI);
        sb.append(", rightButtonText=");
        sb.append(this.LJII);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    public final void LJIIL(String str) {
        this.LIZLLL = str;
    }

    public final void LJIILIIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJ = str;
    }

    public final void LJIILLIIL(String str) {
        this.LJII = str;
    }

    public final void LJIIZILJ(String str) {
        this.LIZJ = str;
    }
}
