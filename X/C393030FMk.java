package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.GlobalProxyLancet;

/* renamed from: X.0FMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C393030FMk implements InterfaceC393010FMi {
    @Override // X.InterfaceC393010FMi
    public void LIZ(int i, int i2, View view) {
    }

    @Override // X.InterfaceC393010FMi
    public final void LIZJ(Rect rect, View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
    }

    @Override // X.InterfaceC393010FMi
    public final void LIZIZ(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        windowManager.updateViewLayout(view, layoutParams);
    }
}
