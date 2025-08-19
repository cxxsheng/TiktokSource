package X;

import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801160wrX implements InterfaceC1797300wlJ {
    public final /* synthetic */ BdpPopupService LIZ;

    public C1801160wrX(BdpPopupService bdpPopupService) {
        this.LIZ = bdpPopupService;
    }

    @Override // X.InterfaceC1797300wlJ
    public final void LIZ(InterfaceC1797330wlM task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(this.LIZ.mShowingTask, task)) {
            this.LIZ.mShowingTask = null;
        }
        InterfaceC1797330wlM interfaceC1797330wlMPeek = this.LIZ.mQueue.peek();
        if (Intrinsics.areEqual(interfaceC1797330wlMPeek, task)) {
            AppBrandLogger.d("bdp.popup.service", "onDismiss Poll And Trigger Show:", interfaceC1797330wlMPeek);
            this.LIZ.mQueue.poll();
            this.LIZ.showTopTask(this.LIZ.mQueue.peek());
        } else {
            AppBrandLogger.d("bdp.popup.service", "onDismiss Remove:", task);
            this.LIZ.mQueue.remove(task);
        }
    }
}
