package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListTip;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.Extra;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.16b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20846616b7 {

    @SerializedName("status_code")
    public int LIZ = -1;

    @SerializedName("anchor_list")
    public List<AnchorPublishStruct> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Extra LIZJ;

    @SerializedName("tip")
    public AnchorListTip LIZLLL;

    public final List<AnchorPublishStruct> LIZ() {
        return this.LIZIZ;
    }

    public final Extra LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final AnchorListTip LIZLLL() {
        return this.LIZLLL;
    }
}
