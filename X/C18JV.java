package X;

import com.bytedance.android.annie.bridge.method.abs.IParamModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.18JV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18JV implements IParamModel {

    @SerializedName("identifier")
    public String LIZ;

    @SerializedName("startDate")
    public Long LIZIZ;

    @SerializedName("endDate")
    public Long LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL;

    @SerializedName("notes")
    public String LJ;

    @SerializedName("url")
    public String LJFF;

    @SerializedName("location")
    public String LJI;

    @SerializedName("alarmOffset")
    public Integer LJII;

    @SerializedName("allDay")
    public Boolean LJIIIIZZ;

    @SerializedName("repeatFrequency")
    public String LJIIIZ;

    @SerializedName("repeatInterval")
    public Integer LJIIJ;

    @SerializedName("repeatCount")
    public Integer LJIIJJI;

    public final Integer LIZ() {
        return this.LJII;
    }

    public final Boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final Integer LJI() {
        return this.LJIIJJI;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final Long LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.IParamModel
    public final String empty() {
        return IParamModel.DefaultImpls.empty(this);
    }
}
