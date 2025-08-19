package X;

import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchTopOneFoldStatusAbnormalExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Irl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2400741Irl extends AbstractC2400731Irk {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2400741Irl(InterfaceC2400791Irq iFoldStatusManager) {
        super(iFoldStatusManager);
        Intrinsics.checkNotNullParameter(iFoldStatusManager, "iFoldStatusManager");
    }

    @Override // X.AbstractC2400731Irk
    public final void LIZ(int i) {
        if (i == 0) {
            if (SearchTopOneFoldStatusAbnormalExp.LIZ()) {
                InterfaceC2400791Irq interfaceC2400791Irq = this.LIZ;
                interfaceC2400791Irq.LIZIZ(new C2400781Irp(interfaceC2400791Irq));
            }
            this.LIZ.resetData();
            if (!SearchTopOneFoldStatusAbnormalExp.LIZ()) {
                InterfaceC2400791Irq interfaceC2400791Irq2 = this.LIZ;
                interfaceC2400791Irq2.LIZIZ(new C2400781Irp(interfaceC2400791Irq2));
            }
        }
    }
}
