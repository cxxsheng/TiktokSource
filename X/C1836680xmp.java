package X;

import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import java.lang.ref.WeakReference;

/* renamed from: X.0xmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836680xmp implements InterfaceC2246191Cp4 {
    public WeakReference<DuxPopover> LIZ;

    @Override // X.InterfaceC2246191Cp4
    public final void onInnerPushDismiss() {
    }

    @Override // X.InterfaceC2246191Cp4
    public final void onInnerPushShow() {
        DuxPopover duxPopover;
        WeakReference<DuxPopover> weakReference = this.LIZ;
        if (weakReference != null && (duxPopover = weakReference.get()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }
}
