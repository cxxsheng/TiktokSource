package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.15IB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IB {

    @SerializedName("push_view_guide")
    public C15IC LIZ;

    @SerializedName("setting_center")
    public C13332053n LIZIZ;

    public final C15IC LIZ() {
        return this.LIZ;
    }

    public final C13332053n LIZIZ() {
        return this.LIZIZ;
    }

    public C15IB() {
        this(new C15IC(false, new C15ID(C0FEA.LIZ(R.string.__res_0x7f114585), null, "暂不开启", "去开启"), new C15ID(C0FEA.LIZ(R.string.__res_0x7f114586), null, "暂不开启", "去开启")), new C13332053n("仅接受互关朋友的通知", "接受推送通知", "仅接受互关朋友的通知", "关闭推送通知"));
    }

    public C15IB(C15IC c15ic, C13332053n c13332053n) {
        this.LIZ = c15ic;
        this.LIZIZ = c13332053n;
    }
}
