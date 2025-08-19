package X;

import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ueK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716090ueK extends C1715430udG {
    public final View LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716090ueK(PopupWindow popupWindow) {
        super(popupWindow);
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popupWindow.getContentView(), R.id.cy4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
