package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFE extends AbstractProcess {
    public final String LIZJ;

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZJ() {
    }

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZLLL(AbstractProcess.Action action) {
        if (!C0HCX.LJFF(this.LIZ.LIZ.getApplicationContext())) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d(this.LIZJ, "device not support shortcut");
            }
            LIZIZ(ResultType.DEVICE_UNSUPPORTED, ProfileManager.VERSION);
            return;
        }
        C441290HCa c441290HCaLIZLLL = C0HCX.LIZLLL(this.LIZ.LIZ.getApplicationContext(), this.LIZ.LIZIZ.getShortcutEntity());
        if (action == AbstractProcess.Action.CHECK_STATE) {
            LIZIZ(ResultType.PROCESS_FINISH, c441290HCaLIZLLL);
            return;
        }
        AbstractProcess.Action action2 = null;
        if (c441290HCaLIZLLL.LIZ) {
            if (!c441290HCaLIZLLL.LIZIZ) {
                BdpLogger.i(this.LIZJ, "update shortcut exist");
                LIZIZ(ResultType.SAME_SHORTCUT, null);
                return;
            }
            action2 = AbstractProcess.Action.UPDATE_ONLY;
        }
        LIZ(action2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HFE(C0HFQ chain, C0HFB c0hfb) {
        super(chain, c0hfb);
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.LIZJ = "ProcessCheck";
    }
}
