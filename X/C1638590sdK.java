package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0sdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638590sdK implements IParamModel {

    @SerializedName("type")
    public Integer LIZ;

    @SerializedName("senderAvatars")
    public List<String> LIZIZ;

    @SerializedName("giftID")
    public Integer LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("describe")
    public String LJ;

    @SerializedName("comboCount")
    public Integer LJFF;

    @SerializedName("backgroundImage")
    public String LJI;

    @SerializedName("iconImage")
    public String LJII;

    @SerializedName("duration")
    public Integer LJIIIIZZ;

    @SerializedName("giftPrice")
    public Integer LJIIIZ;

    @SerializedName("userID")
    public String LJIIJ;

    @SerializedName("secUserID")
    public String LJIIJJI;

    public final String LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final List<String> LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
