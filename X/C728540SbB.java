package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728540SbB implements InterfaceC728580SbF {
    @Override // X.InterfaceC728580SbF
    public final C728730SbU create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C728730SbU c728730SbU = new C728730SbU(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c728730SbU, layoutParams);
        return c728730SbU;
    }
}
