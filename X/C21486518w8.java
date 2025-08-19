package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.bytedance.android.ad.sdk.utils.StringToJsonAdapterFactory;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.ImageInfo;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.ShareInfo;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import java.util.List;

@ComponentType(type = "1439")
/* renamed from: X.18w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21486518w8 implements InterfaceC891803Tt {

    @SerializedName("image_list")
    public List<ImageInfo> a;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public C21486418w7 b;

    @SerializedName("live_room")
    public C21484718vq c;

    @SerializedName("live_action_extra")
    public String d;

    @SerializedName("raw_live")
    @JsonAdapter(JsonToStringAdapter.class)
    public String e;

    @SerializedName("sdk_abtest_params")
    @JsonAdapter(StringToJsonAdapterFactory.class)
    public SdkAbTestParams f;

    @SerializedName("inspire_ad_info")
    public final C21486918wC g;

    @SerializedName("share")
    public ShareInfo h;

    public final List<ImageInfo> LIZ() {
        return this.a;
    }

    public final C21486918wC LIZIZ() {
        return this.g;
    }

    public final String LIZJ() {
        return this.d;
    }

    public final C21484718vq LIZLLL() {
        return this.c;
    }

    public final String LJFF() {
        return this.e;
    }

    public final SdkAbTestParams LJI() {
        return this.f;
    }

    public final ShareInfo LJII() {
        return this.h;
    }

    public final C21486418w7 LJIIIIZZ() {
        return this.b;
    }

    public final RawLive LJ() {
        return (RawLive) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), this.e, RawLive.class);
    }
}
