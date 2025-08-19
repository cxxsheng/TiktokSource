package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sync.v4.compensate.RotationV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Reason;
import java.util.List;

/* renamed from: X.14b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20336414b1 extends RotationV4 {
    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final int LIZJ() {
        return 1;
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.LIZIZ.LIZIZ(new Object[0]), this.LJI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("cancelSync");
        C20332614aP.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append("start send poll init");
        C20332614aP.LIZ(StringBuilderCache.release(sb));
        this.LIZJ.LJJJJLL(Reason.Init.getValue(), false);
    }

    @Override // com.bytedance.sync.v4.compensate.RotationV4
    public final boolean LIZLLL(BsyncProtocol bsyncProtocol) {
        List<BsyncTopic> list = bsyncProtocol.topics;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public C20336414b1(InterfaceC20312414Tf interfaceC20312414Tf, InterfaceC20315814Un interfaceC20315814Un, C14T7 c14t7, C20336814b5 c20336814b5) {
        super(interfaceC20312414Tf, interfaceC20315814Un, c14t7, c20336814b5);
    }
}
