package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.0hb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1214370hb6 implements InterfaceC1214450hbE {
    public final /* synthetic */ C1196760h8h LIZ;
    public final /* synthetic */ InterfaceC1214530hbM LIZIZ;
    public final /* synthetic */ C1214360hb5 LIZJ;

    @Override // X.InterfaceC1214450hbE
    public final void onFail() {
        InterfaceC1214530hbM interfaceC1214530hbM = this.LIZIZ;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LJFF(false, null, -1, "网络请求出错");
        }
    }

    @Override // X.InterfaceC1214450hbE
    public final void LIZ(C1214500hbJ c1214500hbJ) {
        C1214490hbI c1214490hbI;
        C1214360hb5 c1214360hb5 = this.LIZJ;
        if (c1214360hb5.LIZLLL == null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ADFeelGoodManager$1_onSuccess");
            c1214360hb5.LIZLLL = transmitHandler;
        }
        if (c1214500hbJ != null && (c1214490hbI = c1214500hbJ.LIZJ) != null) {
            List<String> list = c1214490hbI.LIZ;
            if (list != null && list.size() > 0) {
                String str = c1214500hbJ.LIZJ.LIZ.get(0);
                this.LIZ.LJFF = str;
                if (c1214500hbJ.LIZJ.LIZJ.containsKey(str)) {
                    try {
                        this.LIZ.LJI = JSONObjectProtectorUtils.getJSONObject(c1214500hbJ.LIZJ.LIZJ.get(str), "survey_task");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fee63.ADFeelGoodManager$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                this.LIZJ.LIZIZ(this.LIZIZ, this.LIZ);
            } else {
                List<String> list2 = c1214500hbJ.LIZJ.LIZIZ;
                if (list2 != null && list2.size() > 0) {
                    String str2 = c1214500hbJ.LIZJ.LIZIZ.get(0);
                    C1196760h8h c1196760h8h = this.LIZ;
                    c1196760h8h.LJFF = str2;
                    c1196760h8h.LIZJ = -1.0d;
                    if (c1214500hbJ.LIZJ.LIZJ.containsKey(str2)) {
                        try {
                            this.LIZ.LJI = JSONObjectProtectorUtils.getJSONObject(c1214500hbJ.LIZJ.LIZJ.get(str2), "survey_task");
                            this.LIZJ.LIZLLL.postDelayed(new Runnable() { // from class: X.0hb9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1214370hb6 c1214370hb6 = this.a;
                                    c1214370hb6.LIZJ.LIZIZ(c1214370hb6.LIZIZ, c1214370hb6.LIZ);
                                }
                            }, JSONObjectProtectorUtils.getInt(r8, "delay_duration") * 1000);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.fee63.ADFeelGoodManager$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
            }
        }
        InterfaceC1214530hbM interfaceC1214530hbM = this.LIZIZ;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LJFF(true, c1214500hbJ, CameraPositionSearchWaitTime.DEFAULT, "success");
        }
    }

    public C1214370hb6(C1214360hb5 c1214360hb5, InterfaceC1214530hbM interfaceC1214530hbM, C1196760h8h c1196760h8h) {
        this.LIZJ = c1214360hb5;
        this.LIZ = c1196760h8h;
        this.LIZIZ = interfaceC1214530hbM;
    }
}
