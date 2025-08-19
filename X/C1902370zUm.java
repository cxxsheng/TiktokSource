package X;

import android.os.Handler;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.viewmodel.LiveSmallWindowViewModel;
import java.util.List;

/* renamed from: X.0zUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902370zUm implements InterfaceC1902420zUr<C0UVQ> {
    public final /* synthetic */ LiveSmallWindowViewModel LIZ;

    public C1902370zUm(LiveSmallWindowViewModel liveSmallWindowViewModel) {
        this.LIZ = liveSmallWindowViewModel;
    }

    @Override // X.InterfaceC1902420zUr
    public final void onError(Throwable th) {
        if (th == null) {
            th = new Throwable("query LiveSmallWindowInfo fail");
        }
        ECExceptionMonitor.ensureNotReachHere(th);
    }

    @Override // X.InterfaceC1902420zUr
    public final void onSuccess(C0UVQ c0uvq) {
        List<C1902320zUh> listLIZIZ;
        C0UVQ c0uvq2 = c0uvq;
        ECLogService.INSTANCE.tag("LiveSmallWindowViewModel").d(String.valueOf(c0uvq2));
        if (c0uvq2 != null && (listLIZIZ = c0uvq2.LIZIZ()) != null) {
            LiveSmallWindowViewModel liveSmallWindowViewModel = this.LIZ;
            Long lLIZ = c0uvq2.LIZ();
            if (lLIZ != null) {
                long jLongValue = lLIZ.longValue();
                if (jLongValue > 0) {
                    ((Handler) liveSmallWindowViewModel.LIZJ.getValue()).postDelayed(liveSmallWindowViewModel.LIZLLL, jLongValue * 1000);
                }
            }
            InterfaceC1902390zUo interfaceC1902390zUo = liveSmallWindowViewModel.LJ;
            if (interfaceC1902390zUo != null) {
                interfaceC1902390zUo.updateData(listLIZIZ);
            }
        }
    }
}
