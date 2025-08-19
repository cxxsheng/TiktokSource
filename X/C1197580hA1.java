package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.videosearch.view.VideoCornerBorderBackgroundView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hA1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197580hA1 {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public final View LIZ;
    public final C1197920hAZ LIZIZ;
    public final C1197420h9l LIZJ;
    public final C1189180gwT LIZLLL;
    public final InterfaceC1198180hAz LJ;
    public boolean LJFF;
    public int LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final ImageView LJIIJJI;
    public final VideoCornerBorderBackgroundView LJIIL;
    public final View LJIILIIL;
    public final View LJIILJJIL;
    public boolean LJIILL;

    public C1197580hA1(View itemView, C1197920hAZ c1197920hAZ, C1197420h9l c1197420h9l, C1189180gwT c1189180gwT, InterfaceC1198180hAz interfaceC1198180hAz) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = c1197920hAZ;
        this.LIZJ = c1197420h9l;
        this.LIZLLL = c1189180gwT;
        this.LJ = interfaceC1198180hAz;
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        VideoCornerBorderBackgroundView videoCornerBorderBackgroundView = (VideoCornerBorderBackgroundView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
        this.LJIIL = videoCornerBorderBackgroundView;
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lv1);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ssr);
        if (videoCornerBorderBackgroundView != null) {
            videoCornerBorderBackgroundView.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(videoCornerBorderBackgroundView.getContext(), R.color.white));
        }
    }
}
