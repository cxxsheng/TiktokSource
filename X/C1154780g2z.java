package X;

import android.text.TextUtils;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import org.json.JSONException;

/* renamed from: X.0g2z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154780g2z implements InterfaceC1150950fwo {
    public final /* synthetic */ InterfaceC1154820g33 LIZ;

    public C1154780g2z(InterfaceC1154820g33 interfaceC1154820g33) {
        this.LIZ = interfaceC1154820g33;
    }

    @Override // X.InterfaceC1150950fwo
    public final void LIZ(RedPacketModel redPacketModel) throws JSONException {
        C1156380g5Z.LJII("red_packet_activity", true);
        InterfaceC1154820g33 interfaceC1154820g33 = this.LIZ;
        if (interfaceC1154820g33 != null) {
            interfaceC1154820g33.i3(redPacketModel);
        }
        if (redPacketModel != null && !TextUtils.isEmpty(redPacketModel.getConfirmUrl())) {
            C1144150flq c1144150flq = new C1144150flq();
            c1144150flq.LIZ = redPacketModel.getRewardAmount();
            RunnableC436420GxB.LIZ(new RunnableC1154850g36(redPacketModel.getConfirmUrl(), new C1154830g34(this, c1144150flq)));
        }
    }

    @Override // X.InterfaceC1150950fwo
    public final void onFailed(int i, String str) throws JSONException {
        C1156380g5Z.LJI(i, str, "red_packet_activity");
        InterfaceC1154820g33 interfaceC1154820g33 = this.LIZ;
        if (interfaceC1154820g33 != null) {
            interfaceC1154820g33.v0(i);
        }
    }
}
