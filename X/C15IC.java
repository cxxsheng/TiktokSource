package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.15IC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IC {

    @SerializedName("show_push_guide")
    public boolean LIZ;

    @SerializedName("friends_tab")
    public C15ID LIZIZ;

    @SerializedName("im_tab")
    public C15ID LIZJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C15IC() {
        this(false, new C15ID(C0FEA.LIZ(R.string.__res_0x7f114585), null, "暂不开启", "去开启"), new C15ID(C0FEA.LIZ(R.string.__res_0x7f114586), null, "暂不开启", "去开启"));
    }

    public C15IC(boolean z, C15ID c15id, C15ID c15id2) {
        this.LIZ = z;
        this.LIZIZ = c15id;
        this.LIZJ = c15id2;
    }
}
