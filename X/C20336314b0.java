package X;

import O.O;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.compensate.RotationV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Reason;
import java.util.List;

/* renamed from: X.14b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20336314b0 extends RotationV4 {
    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final int LIZJ() {
        return 2;
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZIZ.LIZIZ(new Object[0]), this.LJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("cancelPoll");
        C20332614aP.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final void LIZIZ() {
        Reason reason;
        try {
            new StringBuilder();
            C20332614aP.LIZ(O.C(this.LIZLLL, "start send poll"));
            InterfaceC20315814Un interfaceC20315814Un = this.LIZJ;
            if (this.LJFF) {
                reason = Reason.Ping;
            } else {
                reason = Reason.BackgroundPing;
            }
            interfaceC20315814Un.LJJJJLL(reason.getValue(), false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.compensate.PollRotationV4", "executeOnce", "java/lang/Throwable", ProfileManager.VERSION);
            C20332614aP.LIZIZ(O.C("pollRotation executeOnce error: ", Log.getStackTraceString(th)));
        }
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final boolean LIZLLL(BsyncProtocol bsyncProtocol) {
        List<BsyncTopic> list = bsyncProtocol.topics;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public C20336314b0(InterfaceC20312414Tf interfaceC20312414Tf, InterfaceC20315814Un interfaceC20315814Un, C14T7 c14t7, C20336814b5 c20336814b5) {
        super(interfaceC20312414Tf, interfaceC20315814Un, c14t7, c20336814b5);
    }
}
