package X;

import android.content.res.Configuration;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import java.lang.ref.WeakReference;

/* renamed from: X.10Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19299610Vr implements InterfaceC1303110juE {
    public WeakReference<DuxPopover> LIZ;

    @Override // X.InterfaceC1303110juE
    public final void onConfigChange(Configuration configuration) {
        WeakReference<DuxPopover> weakReference;
        DuxPopover duxPopover;
        if (configuration != null) {
            if ((configuration.orientation == 2 || configuration.orientation == 1) && (weakReference = this.LIZ) != null && (duxPopover = weakReference.get()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
        }
    }
}
