package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.v4.protocal.Reason;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Objects;

/* renamed from: X.14Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20327514Za implements Handler.Callback {
    public final Context a;
    public final TransmitHandler b;
    public final Configuration c = ((C14TW) C0HKM.LIZ(C14TW.class)).config();
    public C14ZN d;
    public long e;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14ZN] */
    public final void LIZJ() {
        this.d = new InterfaceC453850HkC<Void>() { // from class: X.14ZN
            @Override // X.InterfaceC453850HkC
            public final void onCall(Void r5) {
                long jLIZLLL = C20328114Zg.LIZJ(this.LIZ.a).LIZIZ().LIZLLL() * 1000;
                this.LIZ.b.sendMessageDelayed(this.LIZ.b.obtainMessage(102), jLIZLLL);
            }
        };
        ((C14ZM) C0HKM.LIZ(C14ZM.class)).LJJJZ(this.d);
        C14T1 c14t1 = (C14T1) C0HKM.LIZ(C14T1.class);
        final InterfaceC20329814Zx interfaceC20329814ZxLIZIZ = C20328114Zg.LIZJ(this.a).LIZIZ();
        if (interfaceC20329814ZxLIZIZ.LIZJ()) {
            c14t1.LJLIL(new C14ZF() { // from class: X.14Zb
                @Override // X.C14ZF
                public final void LJJIIZI(boolean z) {
                    if (interfaceC20329814ZxLIZIZ.LJI()) {
                        C20327514Za c20327514Za = this.b;
                        c20327514Za.getClass();
                        try {
                            if (z) {
                                QmiHandler.removeMessages2(c20327514Za.b, 104);
                                if (!QmiHandler.hasMessages2(c20327514Za.b, 103)) {
                                    TransmitHandler transmitHandler = c20327514Za.b;
                                    transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(103), 1000L);
                                    return;
                                }
                                return;
                            }
                            QmiHandler.removeMessages2(c20327514Za.b, 103);
                            if (!QmiHandler.hasMessages2(c20327514Za.b, 104)) {
                                TransmitHandler transmitHandler2 = c20327514Za.b;
                                transmitHandler2.sendMessage(transmitHandler2.obtainMessage(104));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sy.v4.tigger.SyncTiggerV4", "wsConnectStatusChange", "java/lang/Throwable", ProfileManager.VERSION);
                            C20332614aP.LIZIZ(Log.getStackTraceString(th));
                        }
                    }
                }
            });
        }
        this.b.sendMessage(this.b.obtainMessage(106));
        this.b.sendMessage(this.b.obtainMessage(101));
        this.b.sendMessage(this.b.obtainMessage(105));
    }

    public C20327514Za(Context context) {
        this.a = context;
        TransmitHandler transmitHandler = new TransmitHandler(((C14T0) C0HKM.LIZ(C14T0.class)).get(), this);
        QmiHandler.setName2(transmitHandler, "SyncTiggerV4_<init>_mHandler");
        this.b = transmitHandler;
    }

    public final void LIZIZ(int i) {
        if (C20328114Zg.LIZJ(this.a).LIZ()) {
            ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJJLL(i, false);
            if (!C0H7W.LJII(this.a)) {
                Configuration configuration = this.c;
                if (configuration.LJIIL && !configuration.LJIILIIL) {
                    C20332614aP.LIZJ("[SyncTiggerV4] current is non main process, config not start compensator");
                    return;
                }
            }
            ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).reset();
            ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).LJJLIIIJLLLLLLLZ();
        }
    }

    public final void LIZ(Message message) {
        if (message.what == 106) {
            try {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.a, "byte_sync_settings", 0);
                String string = sharedPreferences.getString("bd_sync_sdk_prev_version", "");
                String name = C20327514Za.class.getName();
                if (!TextUtils.isEmpty(string) && !Objects.equals(string, name)) {
                    ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJII();
                }
                sharedPreferences.edit().putString("bd_sync_sdk_prev_version", name).apply();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sy.v4.tigger.SyncTiggerV4", "chve", "java/lang/Throwable", ProfileManager.VERSION);
                C20332614aP.LIZIZ("[SyncTiggerV4] check version err:" + th);
            }
        }
        if (message.what == 101) {
            LIZIZ(Reason.Init.getValue());
        }
        if (message.what == 102) {
            LIZIZ(Reason.Switch.getValue());
        }
        if (message.what == 103) {
            try {
                if (((InterfaceC20327714Zc) C0HKM.LIZ(InterfaceC20327714Zc.class)).LJJIJIIJI() != 1 || (C20328114Zg.LIZJ(this.a).LIZIZ().LJI() && System.currentTimeMillis() - this.e > C20328114Zg.LIZJ(this.a).LIZIZ().LJIIL() * 1000)) {
                    C20332614aP.LIZJ("[SyncTiggerV4] long link is online, in order for the server to sense that the long link is online, poll package needs to be sent ");
                    ((InterfaceC20315814Un) C0HKM.LIZ(InterfaceC20315814Un.class)).LJJJJLL(Reason.ReConnect.getValue(), false);
                    this.e = System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.sy.v4.tigger.SyncTiggerV4", "wsConnect", "java/lang/Throwable", ProfileManager.VERSION);
                C20332614aP.LIZIZ(Log.getStackTraceString(th2));
            }
        }
        if (message.what == 105) {
            try {
                ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJFF(System.currentTimeMillis());
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.sy.v4.tigger.SyncTiggerV4", "clearExpireSyncLog", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
