package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.146B, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C146B {
    public final C202506145l LIZ;
    public Aweme LIZIZ;
    public FrameLayout LIZJ;
    public ViewGroup LIZLLL;

    public abstract int LIZ();

    public abstract int LIZIZ();

    public abstract int LIZJ();

    public void LJFF(int i) {
    }

    public void LIZLLL() {
        ViewGroup viewGroup;
        C202506145l c202506145l = this.LIZ;
        this.LIZIZ = c202506145l.LIZIZ;
        this.LIZJ = c202506145l.LJ;
        if (this.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c202506145l.LIZ), LIZJ(), this.LIZJ, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                viewGroup = null;
            }
            this.LIZLLL = viewGroup;
        }
        ViewGroup viewGroup2 = this.LIZLLL;
        if (viewGroup2 == null || viewGroup2.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(LIZIZ(), LIZ());
            ViewGroup viewGroup3 = this.LIZLLL;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                frameLayout.addView(this.LIZLLL, layoutParams);
            }
        }
    }

    public C146B(C202506145l provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    public final void LJ(int i) {
        C146A c146a = this.LIZ.LJI;
        if (c146a != null) {
            c146a.onClick();
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        C202506145l c202506145l = this.LIZ;
        Context context = c202506145l.LIZ;
        Aweme aweme = this.LIZIZ;
        C21615119bm c21615119bm = c202506145l.LJIIIIZZ;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(c202506145l.LIZJ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        iAdOpenUtilsServiceLIZ.LJJ(context, aweme, c21615119bm, i, btmSDK.createJumpSourceBtmToken("c70244.d190889", pageFinderVia, CommonAdUtilsKt.LJ(this.LIZIZ)), this.LIZ.LJII);
    }
}
