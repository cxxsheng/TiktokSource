package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.luckybox.RushLuckyBoxResponse.ResponseData")
/* renamed from: X.0ASX, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASX {

    @SerializedName("succeed")
    public boolean LIZ;

    @SerializedName("expired")
    public boolean LIZIZ;

    @SerializedName("image")
    public ImageModel LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    @SerializedName("diamond_count")
    public int LJ;

    @SerializedName("cash_count")
    public int LJFF;

    @SerializedName("box_type")
    public int LJI;

    @SerializedName("gift_id")
    public long LJII;

    @SerializedName("gift_name")
    public String LJIIIIZZ;

    @SerializedName("gift_guide")
    public C0ASZ LJIIIZ;
}
