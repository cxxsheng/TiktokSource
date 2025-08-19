package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1385505Nq extends AbstractC841160WsR {
    public final View LJII;
    public final TextView LJIIIIZZ;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1385505Nq(Context context) {
        super(context, false, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(BasicPanelHeader.LIZ(this, context), R.layout.__res_0x7f0d0623, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJII = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewInflate.setBackgroundColor(0);
    }
}
