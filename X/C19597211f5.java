package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.11f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19597211f5 implements IParamModel {

    @SerializedName("gameId")
    public String LIZ;

    @SerializedName("gameName")
    public String LIZIZ;

    @SerializedName("gameIcon")
    public String LIZJ;

    @SerializedName("gamePoint")
    public String LIZLLL;

    @SerializedName("displayRating")
    public Integer LJ;

    @SerializedName("scoreGuidePrompt")
    public String LJFF;

    @SerializedName("contentGuidePrompt")
    public String LJI;

    @SerializedName("deviceSeries")
    public String LJII;

    @SerializedName("minNum")
    public Integer LJIIIIZZ;

    @SerializedName("toast")
    public String LJIIIZ;

    @SerializedName("needRatingToast")
    public String LJIIJ;

    @SerializedName("makeCommentGuideTagListArray")
    public List<String> LJIIJJI;

    @SerializedName("firstMakeCommentGuide")
    public C19598411fH LJIIL;

    @SerializedName("starPrompts")
    public String LJIILIIL;

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final C19598411fH LIZLLL() {
        return this.LJIIL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final List<String> LJII() {
        return this.LJIIJJI;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LJIILIIL;
    }

    public final String LJIIL() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
