package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841190WsU extends AbstractC841160WsR {
    public final View LJII;
    public final View LJIIIIZZ;
    public final DuxImageView LJIIIZ;
    public final DuxImageView LJIIJ;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841190WsU(Context context) {
        super(context, false, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d2786, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LJII = viewInflate;
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s8k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s8m);
        this.LJIIIZ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s8l);
        this.LJIIJ = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.s7__res_0x7f0a7e40);
    }
}
