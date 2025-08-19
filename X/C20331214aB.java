package X;

import Y.ARunnableS377S0100000_41;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringEncryptUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.Configuration;
import com.bytedance.sync.SyncSDK;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20331214aB implements C14ZZ, Handler.Callback {
    public final C14ZM a;
    public final String b;
    public final C20332414aN c;
    public final Lazy d;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJJIIZI(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    @Override // X.C14ZZ
    public final void LJJIIJ() {
        this.c.LJ.LIZ();
    }

    public final Handler LJJJIL() {
        return (Handler) this.d.getValue();
    }

    @Override // X.C14ZZ
    public final void LJLIIIL() {
        if (!QmiHandler.hasMessages2(LJJJIL(), 102)) {
            LJJJIL().obtainMessage(102).sendToTarget();
        }
    }

    public final void LJJIIZI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 101) {
            Object obj = msg.obj;
            if (obj != null) {
                C20334714ak c20334714ak = (C20334714ak) obj;
                C20332614aP.LIZLLL(this.b + "do insert upstream msg -> " + c20334714ak);
                try {
                    ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJIJI(c20334714ak);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sy.v4.upstream.PayloadSendServiceV4", "insertToUpSteamDb", "java/lang/Exception", ProfileManager.VERSION);
                    C20329214Zr.LIZJ().ensureNotReachHere(e, "execute sql failed when insertUploadPayload");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (!QmiHandler.hasMessages2(LJJJIL(), 102)) {
                    LJJJIL().obtainMessage(102).sendToTarget();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.sync.v4.presistence.table.UploadItemV4");
            }
        }
        if (msg.what == 103) {
            Object obj2 = msg.obj;
            if (obj2 != null) {
                List list = (List) obj2;
                C20332614aP.LIZLLL(this.b + "do insert upstream msg -> " + list);
                try {
                    ((InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class)).LJJIJLIJ(list);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sy.v4.upstream.PayloadSendServiceV4", "insertToUpSteamDb", "java/lang/Exception", ProfileManager.VERSION);
                    C20329214Zr.LIZJ().ensureNotReachHere(e2, "execute sql failed when insertUploadPayload");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                if (!QmiHandler.hasMessages2(LJJJIL(), 102)) {
                    LJJJIL().obtainMessage(102).sendToTarget();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.sync.v4.presistence.table.UploadItemV4>");
            }
        }
        if (msg.what == 102) {
            C20332414aN c20332414aN = this.c;
            if (((LinkedList) c20332414aN.LJ.LIZ).size() > 0) {
                C20332614aP.LIZJ(Intrinsics.stringPlus(c20332414aN.LIZJ, "there is upstream task in queue,throw current one"));
            } else {
                c20332414aN.LJ.LIZIZ(new ARunnableS377S0100000_41(c20332414aN, 2));
            }
        }
    }

    @Override // X.C14ZX
    public final void LJJZZI(final long j, final byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SyncSDK.runAfterStart(new Runnable() { // from class: X.14aO
            @Override // java.lang.Runnable
            public final void run() {
                C20331214aB this$0 = this.a;
                byte[] data2 = data;
                long j2 = j;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(data2, "$data");
                C20328414Zj deviceInfo = this$0.a.getDeviceInfo();
                if (deviceInfo != null && !TextUtils.isEmpty(deviceInfo.LIZ)) {
                    if (QmiHandler.hasMessages2(this$0.LJJJIL(), 102)) {
                        QmiHandler.removeMessages2(this$0.LJJJIL(), 102);
                    }
                    C20334714ak c20334714ak = new C20334714ak();
                    c20334714ak.LIZLLL = deviceInfo.LIZ;
                    c20334714ak.LJ = deviceInfo.LIZIZ;
                    c20334714ak.LJII = data2;
                    c20334714ak.LIZJ = j2;
                    c20334714ak.LJIIIIZZ = StringEncryptUtils.encrypt(data2.toString(), "MD5");
                    this$0.LJJJIL().obtainMessage(101, c20334714ak).sendToTarget();
                    return;
                }
                C20332614aP.LIZIZ(Intrinsics.stringPlus(this$0.b, "did is null when save upstream msg to db"));
            }
        });
    }

    public C20331214aB(Context context, Configuration configuration, C20328314Zi mAccountEventSynchronizer, C14ZJ mBusinessMgr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(mAccountEventSynchronizer, "mAccountEventSynchronizer");
        Intrinsics.checkNotNullParameter(mBusinessMgr, "mBusinessMgr");
        this.a = mAccountEventSynchronizer;
        this.b = "[PayloadSendServiceV4] ";
        this.c = new C20332414aN(context, configuration, mBusinessMgr);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 120));
    }
}
