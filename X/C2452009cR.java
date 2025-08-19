package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LuckyBoxMessage.Extra")
/* renamed from: X.09cR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2452009cR extends Extra {

    @SerializedName("all_desc")
    public Map<String, String> a;

    @SerializedName("all_image")
    public Map<String, ImageModel> b;

    @SerializedName("current_round")
    public int c;

    @SerializedName("pct")
    public int d;

    @SerializedName("round_target")
    public List<Long> e;

    @IgnoreProtoFieldCheck
    @SerializedName("rush_condition")
    public int f;
}
