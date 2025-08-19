package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396410FZk extends ExViewStub {
    public DmtTextView a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1be5;
    }

    public C396410FZk(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.y1j);
    }
}
