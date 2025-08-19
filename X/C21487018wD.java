package X;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.RawLive;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;

@ComponentType(type = "1512")
/* renamed from: X.18wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21487018wD implements InterfaceC891803Tt {

    @SerializedName("live_room")
    public C21484718vq a;

    @SerializedName("live_action_extra")
    public String b;

    @SerializedName("raw_live")
    @JsonAdapter(JsonToStringAdapter.class)
    public String c;

    public final String LIZ() {
        return this.b;
    }

    public final C21484718vq LIZIZ() {
        return this.a;
    }

    public final String LIZLLL() {
        return this.c;
    }

    public final RawLive LIZJ() {
        return (RawLive) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), this.c, RawLive.class);
    }
}
