package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0APu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266510APu {

    @SerializedName("group_show_users")
    public List<C21241117xe> LIZ;

    @SerializedName("description_style")
    public long LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("sub_title")
    public String LIZLLL;

    @SerializedName("background_image")
    public IImageModel LJ;

    @SerializedName("group_show_scene")
    public int LJFF;

    @SerializedName("is_live_show")
    public boolean LJI;

    @SerializedName("toast_text")
    public String LJII = "";

    @IgnoreProtoFieldCheck
    public long LJIIIIZZ;
}
