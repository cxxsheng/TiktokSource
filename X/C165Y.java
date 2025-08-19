package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165Y, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165Y extends C207593165c {
    public final TransitionPhotoDraweeView a;
    public final DmtLoadingLayout b;
    public final /* synthetic */ C165W c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C165Y(C165W c165w, View itemView) {
        super(itemView, 0);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c165w;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_j_res_0x7f0a65fd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TransitionPhotoDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
