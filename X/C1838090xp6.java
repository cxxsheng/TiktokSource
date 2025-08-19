package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838090xp6 {
    public final InterfaceC1838150xpC LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public C1838090xp6(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = PlatformAbility.LIZIZ.getSecurityCompliance().LJIIIIZZ(activity);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImAvatarPreviewFragment$StoragePermissionTipPopupWrapper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0xpB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1838090xp6 c1838090xp6 = this.a;
                c1838090xp6.LIZJ = true;
                c1838090xp6.LIZ.LJII();
            }
        }, 300L);
    }
}
