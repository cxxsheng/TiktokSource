package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Zsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C917800Zsl {

    @SerializedName("preview_rooms")
    public List<? extends Room> LIZ;

    @SerializedName("content_category")
    public int LIZIZ;
    public boolean LIZLLL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ = "";
    public final List<Room> LJ = new ArrayList();

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<Room> LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }
}
