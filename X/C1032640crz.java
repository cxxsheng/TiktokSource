package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0crz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032640crz extends AbstractC1081950e9W {
    public static final /* synthetic */ int g = 0;
    public final RemoteImageView d;
    public final TextView e;
    public final TextView f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032640crz(View itemView, C1033410ctE sharePanelHeadContext) {
        super(itemView, sharePanelHeadContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x05);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x0__res_0x7f0a9cc2);
        this.e = textView;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._33p_res_0x7f0ac30a);
        h2(itemView, textView);
    }
}
