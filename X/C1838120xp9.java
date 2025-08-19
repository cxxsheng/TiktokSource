package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarDetailActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838120xp9 {
    public final InterfaceC1838150xpC LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public C1838120xp9(GroupAvatarDetailActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = PlatformAbility.LIZIZ.getSecurityCompliance().LJIIIIZZ(activity);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StoragePermissionTipPopupWrapper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0xpA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1838120xp9 c1838120xp9 = this.a;
                c1838120xp9.LIZJ = true;
                c1838120xp9.LIZ.LJII();
            }
        }, 300L);
    }
}
