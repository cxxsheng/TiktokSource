package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.ranklist.Rank.SimpleRoom")
/* renamed from: X.0ANV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANV {

    @SerializedName("id")
    public Long LIZ;

    @SerializedName("id_str")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("user_count")
    public long LIZLLL;

    @SerializedName("cover")
    public ImageModel LJ;

    @SerializedName("challenge_info")
    public String LJFF;

    @SerializedName("content_label")
    public ImageModel LJI;
}
