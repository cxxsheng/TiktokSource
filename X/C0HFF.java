package X;

import com.bytedance.bdp.appbase.service.protocol.shortcut.ShortcutService;
import com.bytedance.bdp.appbase.service.shortcut.entity.ResultType;
import com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess;
import com.bytedance.bdp.appbase.util.RomUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFF extends AbstractProcess {
    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZJ() {
    }

    @Override // com.bytedance.bdp.appbase.service.shortcut.processer.AbstractProcess
    public final void LIZLLL(AbstractProcess.Action action) {
        if (!((ShortcutService) this.LIZ.LIZ.getService(ShortcutService.class)).isSupported()) {
            LIZIZ(ResultType.FEATURE_UNSUPPORTED, null);
            return;
        }
        this.LIZ.LJI = RomUtil.getRomEntity();
        LIZ(action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HFF(C0HFQ chain, AbstractProcess abstractProcess) {
        super(chain, abstractProcess);
        Intrinsics.checkNotNullParameter(chain, "chain");
    }
}
