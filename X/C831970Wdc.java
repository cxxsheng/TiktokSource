package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831970Wdc extends BasicPanelHeader {
    public final View LJII;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C831970Wdc(Context context, boolean z) {
        super(context, z, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, context), R.layout.__res_0x7f0d0be4, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJII = viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-1, C840620WrZ.LIZ(R.attr.__res_0x7f04053e, R.dimen.__res_0x7f070079, LIZIZ())));
        viewInflate.setBackgroundColor(0);
    }
}
