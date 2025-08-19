package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.api.feed.Banner.Item")
/* renamed from: X.1IFJ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IFJ implements InterfaceC264890AJo {

    @SerializedName("id")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("url_list")
    public List<String> c;

    @SerializedName("uri")
    public String d;

    @SerializedName("height")
    public int e;

    @SerializedName("width")
    public int f;

    @SerializedName("schema_url")
    public String g;

    @IgnoreProtoFieldCheck
    @SerializedName("text")
    public String h;

    @IgnoreProtoFieldCheck
    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String i;

    @SerializedName("avg_color")
    public String j;

    @SerializedName("banner_type")
    public int k;
}
