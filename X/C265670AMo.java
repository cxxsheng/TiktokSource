package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.api.moment.PreviewDetail")
/* renamed from: X.0AMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265670AMo extends C265680AMp {

    @SerializedName("release_time")
    public long LIZ;

    @SerializedName("scheduled_time")
    public long LIZIZ;

    @SerializedName("video_title")
    public String LIZJ;

    @SerializedName("cover_urls")
    public List<String> LIZLLL;

    @SerializedName("play_number")
    public long LJ;

    @SerializedName("item_id")
    public long LJFF;
}
