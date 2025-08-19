package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207604165n extends C207607165q {
    public final Boolean a;
    public final Integer b;
    public final Integer c;
    public final TransitionPhotoDraweeView d;
    public final DmtLoadingLayout e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C207604165n(final View itemView, Boolean bool, Integer num, Integer num2) {
        new TransitionViewHolder(itemView) { // from class: X.165q
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "view");
            }
        };
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = bool;
        this.b = num;
        this.c = num2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_j_res_0x7f0a65fd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TransitionPhotoDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (DmtLoadingLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
