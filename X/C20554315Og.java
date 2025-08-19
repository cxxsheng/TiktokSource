package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20554315Og extends MomentSyncPresenter {
    public final String n;
    public final Integer o;
    public final Integer p;
    public C20554415Oh q;

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.q = new C20554415Oh(rootView, this.o, this.p, this.n);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        User author;
        C20554415Oh c20554415Oh;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (author = aweme.getAuthor()) != null && (c20554415Oh = this.q) != null) {
            String strLIZJ = C1754620veT.LIZJ(author.getUid());
            Integer num = c20554415Oh.LIZJ;
            if (num != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20554415Oh.LIZ, num.intValue());
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c20554415Oh.LIZ, R.id.y_m);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (c20554415Oh.LJ == null) {
                    c20554415Oh.LJ = C20553215Nv.LIZIZ.LJIILLIIL();
                }
                String str = c20554415Oh.LIZIZ;
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#989898"));
                c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#989898"));
                c1849310y7C.LIZ.setIconHeight(20);
                c1849310y7C.LIZ.setIconWidth(16);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZJ, str, false, c1849310y7C.LIZ, 32);
                ViewStub viewStub = c20554415Oh.LIZLLL;
                if (viewStub != null) {
                    viewStub.setVisibility(8);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ5 = c20554415Oh.LJ;
                if (interfaceC1861020yQ5 != null) {
                    interfaceC1861020yQ5.setViewVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = c20554415Oh.LJ;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.LIZ(c15ny);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20554315Og(String location, Integer num, Integer num2) {
        super(0);
        Intrinsics.checkNotNullParameter(location, "location");
        this.n = location;
        this.o = num;
        this.p = num2;
    }
}
