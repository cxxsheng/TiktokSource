package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.05Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1359505Dq {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("bg_picture")
    public ImageModel LJFF;

    @SerializedName("key")
    public String LIZIZ = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ = "";

    @SerializedName("sub_title")
    public String LIZLLL = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public List<String> LJ = new ArrayList();

    @SerializedName("schema")
    public String LJI = "";

    public final List<String> LIZ() {
        return this.LJ;
    }

    public final ImageModel LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }
}
