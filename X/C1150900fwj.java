package X;

import android.app.Activity;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* renamed from: X.0fwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150900fwj implements InterfaceC1150110fvS {
    public boolean a;
    public RedPacketModel b;
    public boolean c;
    public boolean d;

    @Override // X.InterfaceC1150110fvS
    public final void handleMsg(Message message) {
    }

    public C1150900fwj() {
        Looper looperMyLooper;
        RedPacketModel redPacketModelExtract;
        if (Looper.myLooper() == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        } else {
            looperMyLooper = Looper.myLooper();
        }
        QmiHandler.setName2(new HandlerC1150100fvR(looperMyLooper, this), "BigRedPacketManager_<init>_mMainHandler");
        C1140120ffL.LIZ.getClass();
        boolean zLIZLLL = C1150120fvT.LIZLLL();
        this.c = zLIZLLL;
        this.a = zLIZLLL;
        this.d = zLIZLLL;
        String strLIZJ = C1150310fvm.LIZ().LIZJ("key_big_red_packet_data", "");
        if (!TextUtils.isEmpty(strLIZJ) && (redPacketModelExtract = RedPacketModel.extract(strLIZJ)) != null) {
            this.b = redPacketModelExtract;
        }
    }

    public final void LIZ(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm, String str) throws JSONException {
        C1150890fwi.LIZIZ(2);
        WeakReference weakReference = new WeakReference(activity);
        if (this.b == null) {
            if (!LuckyCatConfigManager.getInstance().isForceDependBigRedPacketData()) {
                this.b = RedPacketModel.getDefaultModel();
                LIZIZ((Activity) weakReference.get(), interfaceC1150930fwm, str);
                return;
            }
            C1154750g2w c1154750g2w = C0WDG.LIZ;
            if (c1154750g2w.LJIIL) {
                this.b = RedPacketModel.getDefaultModel();
                LIZIZ((Activity) weakReference.get(), interfaceC1150930fwm, str);
                return;
            } else {
                c1154750g2w.LJIIJJI = new C1150910fwk(this, weakReference, str, interfaceC1150930fwm);
                return;
            }
        }
        LIZIZ((Activity) weakReference.get(), interfaceC1150930fwm, str);
    }

    public final void LIZIZ(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm, String str) throws JSONException {
        C1150890fwi.LIZIZ(0);
        if (activity == null) {
            if (interfaceC1150930fwm != null) {
                interfaceC1150930fwm.onFailed();
                return;
            }
            return;
        }
        if (!this.b.isPop()) {
            C1150890fwi.LIZIZ(-1);
            C1156380g5Z.LJIILIIL(str, "server_not_pop");
            if (interfaceC1150930fwm != null) {
                interfaceC1150930fwm.onFailed();
                return;
            }
            return;
        }
        if (LuckyCatConfigManager.getInstance().isLogin()) {
            C1150890fwi.LIZIZ(-2);
            C1156380g5Z.LJIILIIL(str, "is_login");
            if (interfaceC1150930fwm != null) {
                interfaceC1150930fwm.onFailed();
                return;
            }
            return;
        }
        this.b.setFrom(str);
        LuckyCatConfigManager.getInstance().getBigRedPacket(activity);
        C1150890fwi.LIZIZ(-3);
        C1156380g5Z.LJIILIIL(str, "ui_error");
        if (interfaceC1150930fwm != null) {
            interfaceC1150930fwm.onFailed();
        }
    }
}
