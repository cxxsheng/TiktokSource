package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10TU, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10TU extends PopupWindow {
    public final FrameLayout LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10TU(View contentView) {
        super(contentView, -1, -1, true);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.axo);
        setClippingEnabled(false);
    }
}
