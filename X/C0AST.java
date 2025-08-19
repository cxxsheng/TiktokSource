package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.battle.RivalsRecommendResponse.TopTip")
/* renamed from: X.0AST, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AST {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZ;

    @SerializedName("img")
    public ImageModel LIZIZ;

    @SerializedName("top_tip_type")
    public long LIZJ;

    @SerializedName("scheme_url")
    public String LIZLLL;
}
