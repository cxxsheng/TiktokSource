package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.luckybox.RushLuckyBoxResponse.GiftGuide")
/* renamed from: X.0ASZ, reason: invalid class name */
/* loaded from: classes51.dex */
public class C0ASZ {

    @SerializedName("gift_id")
    public long LIZ;

    @SerializedName("prop_def_id")
    public long LIZIZ;

    @SerializedName("gift_count")
    public long LIZJ;

    @SerializedName("gift_image")
    public ImageModel LIZLLL;

    @SerializedName("gift_name")
    public String LJ;

    @SerializedName("coin_animation")
    public ImageModel LJFF;
}
