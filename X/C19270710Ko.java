package X;

import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19270710Ko extends AbstractC1331410kds<C0WDV> {
    public final DmtTextView f;
    public final LinearLayout g;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19270710Ko(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._287_res_0x7f0abd97);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xgd);
    }
}
