package X;

import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.wschannel.ChannelInfo;
import com.bytedance.common.wschannel.WsChannel;
import com.bytedance.common.wschannel.WsChannelSdk2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* renamed from: X.0Hd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449470Hd8 implements InterfaceC449160Hcd {
    public static volatile C449470Hd8 LJ;
    public C449460Hd7 LIZ;
    public final Context LIZIZ;
    public WsChannel LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC449160Hcd
    public final void LIZ() {
        WsChannel wsChannel = this.LIZJ;
        if (wsChannel != null) {
            wsChannel.unregister();
        }
    }

    @Override // X.InterfaceC449160Hcd
    public final synchronized void LIZIZ(C449430Hd4 c449430Hd4) {
        C449460Hd7 c449460Hd7 = this.LIZ;
        if (c449460Hd7 != null) {
            ChannelInfo channelInfoLIZJ = LIZJ(c449460Hd7);
            if (channelInfoLIZJ != null) {
                WsChannel wsChannel = this.LIZJ;
                if (wsChannel != null) {
                    wsChannel.onParamChanged(channelInfoLIZJ);
                } else {
                    this.LIZJ = WsChannelSdk2.registerChannel(this.LIZIZ, channelInfoLIZJ, c449430Hd4);
                }
            }
        } else {
            InterfaceC449540HdF interfaceC449540HdFLIZIZ = C449510HdC.LIZ().LIZIZ();
            if (interfaceC449540HdFLIZIZ == null) {
                return;
            }
            final Context context = this.LIZIZ;
            final C449500HdB c449500HdB = new C449500HdB(this, c449430Hd4);
            final C449520HdD c449520HdD = (C449520HdD) interfaceC449540HdFLIZIZ;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0Hd9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c449520HdD.LIZ.LIZJ(context, c449500HdB);
                    }
                });
            } else {
                c449520HdD.LIZ.LIZJ(context, c449500HdB);
            }
        }
    }

    public final ChannelInfo LIZJ(C449460Hd7 c449460Hd7) {
        if (c449460Hd7 != null && c449460Hd7.LIZ()) {
            this.LIZ = c449460Hd7;
            HashMap map = new HashMap();
            C0HZB.LIZIZ().getClass();
            C441120HBj.LIZIZ().LIZJ(map);
            String str = (String) map.get("install_id");
            String str2 = (String) map.get("device_id");
            C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
            if (c447790HaQLIZJ == null) {
                return null;
            }
            try {
                ChannelInfo.Builder builderCreate = ChannelInfo.Builder.create(10006);
                builderCreate.setAid(c449460Hd7.LIZ);
                builderCreate.setDeviceId(str2);
                builderCreate.setInstallId(str);
                builderCreate.setFPID(c449460Hd7.LIZIZ);
                builderCreate.setAppKey(c449460Hd7.LIZJ);
                builderCreate.setAppVersion(30917);
                builderCreate.urls(c449460Hd7.LIZLLL);
                builderCreate.extra("host_aid", String.valueOf(c447790HaQLIZJ.LIZIZ));
                builderCreate.extra("host_version", String.valueOf(c447790HaQLIZJ.LIZJ));
                builderCreate.extra("sid", this.LIZLLL);
                return builderCreate.builder();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.fro.wsc4.WsChannelManager", "buildChannelInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public C449470Hd8(Context context, String str) {
        this.LIZIZ = context;
        this.LIZLLL = str;
    }
}
