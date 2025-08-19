package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoField;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User")
/* renamed from: X.09cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C2452209cT {

    @SerializedName("user_id")
    @IgnoreProtoDecode
    public long LIZ;

    @SerializedName("user_open_id")
    public String LIZIZ;

    @SerializedName("name")
    @IgnoreProtoDecode
    public String LIZJ;

    @SerializedName("avatar_url")
    @IgnoreProtoDecode
    public String LIZLLL;

    @ProtoField("avatar_thumb")
    public ImageModel LJ;
}
