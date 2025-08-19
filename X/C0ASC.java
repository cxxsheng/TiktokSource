package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.luckybox.RushedListResponse.ResponseData")
/* renamed from: X.0ASC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASC {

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

    @SerializedName("rushed_list")
    public List<C0ASE> LJFF;
}
