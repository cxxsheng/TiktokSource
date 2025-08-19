package X;

import android.bluetooth.BluetoothAdapter;
import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC450210HeK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AudioManager a;
    public final /* synthetic */ RunnableC450270HeQ b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        if (!this.b.d.LJJIIJZLJL()) {
            C0HZA.LIZIZ("HeadSetReporterAdapter", "[reportSignalNow]do nothing because  initHeadSetStatusExtraConfig failed");
            return;
        }
        RunnableC450270HeQ runnableC450270HeQ = this.b;
        if (!((ArrayList) runnableC450270HeQ.d.e.LIZJ).contains(runnableC450270HeQ.a)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[reportSignalNow]not report because mHeadSetStatusExtraConfig.listenTypeList not contains ");
            sb.append(this.b.a);
            C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb));
            return;
        }
        C450190HeI c450190HeI = this.b.d;
        AudioManager audioManager = this.a;
        c450190HeI.getClass();
        if (audioManager.isWiredHeadsetOn()) {
            str = "wired";
        } else {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            str = "unknown";
            if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 2);
                int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 1);
                int iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState(defaultAdapter, 3);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[getHeadSetType]a2dp:");
                sb2.append(iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState);
                sb2.append(" headset:");
                sb2.append(iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2);
                sb2.append(" health:");
                sb2.append(iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3);
                C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb2));
                if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState == 2) {
                    str = "wireless_a2dp";
                } else if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState2 == 2) {
                    str = "wireless_headset";
                } else if (iCom_ss_android_ugc_aweme_lancet_BluetoothTarget34Lancet_getProfileConnectionState3 == 2) {
                    str = "wireless_health";
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        RunnableC450270HeQ runnableC450270HeQ2 = this.b;
        runnableC450270HeQ2.d.add(jSONObject, "action_type", runnableC450270HeQ2.a);
        this.b.d.add(jSONObject, "headset_type", str);
        InterfaceC449980Hdx iSignalReporter = C0HZ3.LJIJJLI.LJIILL().getISignalReporter();
        C450190HeI c450190HeI2 = this.b.d;
        C450090He8 c450090He8 = c450190HeI2.a;
        c450190HeI2.getClass();
        ((C449950Hdu) iSignalReporter).LJJI(c450090He8, "headset_status", this.b.b, jSONObject, new InterfaceC449970Hdw() { // from class: X.0HeP
            @Override // X.InterfaceC449970Hdw
            public final void LIZ(String str2, boolean z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[reportSignalNow]finished report signal,actionType:");
                sb3.append(this.LIZ.b.a);
                sb3.append(" result :");
                sb3.append(z);
                sb3.append(" msg:");
                sb3.append(str2);
                sb3.append(" needKillSelfAfterSignalReport:");
                sb3.append(this.LIZ.b.c);
                sb3.append(" reportingSignalCnt:");
                sb3.append(this.LIZ.b.d.g);
                C0HZA.LIZIZ("HeadSetReporterAdapter", StringBuilderCache.release(sb3));
                RunnableC450270HeQ runnableC450270HeQ3 = this.LIZ.b;
                if (runnableC450270HeQ3.c) {
                    synchronized (runnableC450270HeQ3.d) {
                        C450190HeI c450190HeI3 = this.LIZ.b.d;
                        c450190HeI3.g--;
                        if (this.LIZ.b.d.g == 0) {
                            ToolUtils.LJJIJ();
                        }
                    }
                }
            }
        });
    }

    public RunnableC450210HeK(RunnableC450270HeQ runnableC450270HeQ, AudioManager audioManager) {
        this.b = runnableC450270HeQ;
        this.a = audioManager;
    }
}
