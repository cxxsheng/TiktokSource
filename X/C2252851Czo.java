package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.api.room.LiveTabResponse")
/* renamed from: X.1Czo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252851Czo {

    @SerializedName("data")
    public C2252841Czn LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C2252861Czp LIZIZ;

    public final C2252861Czp LIZ() {
        return this.LIZIZ;
    }

    public final C2252841Czn LIZIZ() {
        return this.LIZ;
    }
}
