package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032630cry extends AbstractC1081950e9W {
    public static final /* synthetic */ int f = 0;
    public final DuxTextView d;
    public final SimpleDraweeView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1032630cry(View itemView, C1033410ctE sharePanelHeadContext) {
        super(itemView, sharePanelHeadContext);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(sharePanelHeadContext, "sharePanelHeadContext");
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x4y);
        this.d = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x4w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        h2(itemView, duxTextView);
    }
}
