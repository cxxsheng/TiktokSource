package X;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.AvatarListOverlapView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WTD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTD {
    public final ViewGroup LIZ;
    public WeakReference<Animator> LIZIZ;
    public final ViewGroup LIZJ;
    public final AvatarListOverlapView LIZLLL;
    public final TextView LJ;

    public C0WTD(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.be__res_0x7f0a0db0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._4mg_res_0x7f0ac69f);
        AvatarListOverlapView avatarListOverlapView = (AvatarListOverlapView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        avatarListOverlapView.setMaxAvatarNumber(2);
        avatarListOverlapView.setAvatarBorderSize(2.0f);
        avatarListOverlapView.setAvatarSize(20.0f);
        avatarListOverlapView.setAvatarOffset(12.0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "also(...)");
        this.LIZLLL = avatarListOverlapView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._3h7_res_0x7f0abfa0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
