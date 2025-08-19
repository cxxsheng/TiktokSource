package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310230k5i extends AbstractC1310200k5f {
    public final View d;
    public final C1310450k64 e;
    public final C1310400k5z f;
    public final /* synthetic */ C1310220k5h g;

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return null;
    }

    @Override // X.InterfaceC1310180k5d
    public final View getVideoPlayerView() {
        return null;
    }

    @Override // X.AbstractC1310200k5f, X.InterfaceC1310180k5d
    public final InterfaceC1309980k5J W() {
        return this.f;
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        C2224908gu.LJI(this.d);
    }

    @Override // X.AbstractC1310200k5f
    public final void j2(View view) {
        TeenSearchGeneralFeedOpenHelper teenSearchGeneralFeedOpenHelperLIZ;
        C1310450k64 c1310450k64 = this.e;
        if (c1310450k64 != null && (teenSearchGeneralFeedOpenHelperLIZ = C1310010k5M.LIZ(c1310450k64)) != null) {
            teenSearchGeneralFeedOpenHelperLIZ.LJIIIIZZ(view, this.a, Integer.valueOf(this.g.c), 0);
        }
    }

    @Override // X.AbstractC1310200k5f
    public final void k2(int i) {
        GeneralSearchAutoPlayController generalSearchAutoPlayControllerLIZ;
        C1310450k64 c1310450k64 = this.e;
        if (c1310450k64 != null && (generalSearchAutoPlayControllerLIZ = C1310000k5L.LIZ(c1310450k64)) != null) {
            generalSearchAutoPlayControllerLIZ.LJFF(i, this.b, this.a, false);
        }
    }

    @Override // X.AbstractC1310200k5f
    public final void h2(int i, int i2, Aweme aweme) {
        LIZIZ(i2, aweme);
        this.f.h = i;
        super.h2(i, i2, aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0k5E, X.0k5z] */
    public C1310230k5i(C1310220k5h c1310220k5h, final View v, C1310450k64 c1310450k64) {
        super(c1310220k5h, v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.g = c1310220k5h;
        this.d = v;
        this.e = c1310450k64;
        ?? r0 = new SearchVideoPlayerViewHelper(v) { // from class: X.0k5z
            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final LongPressLayout LJIIJJI() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final SmartImageView LJIIIIZZ() {
                return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o.d, R.id.z_a_res_0x7f0aaacf);
            }

            @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper
            public final FrameLayout LJIIL() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.o.d, R.id.z_d_res_0x7f0aaad2);
            }
        };
        r0.b = c1310450k64;
        this.f = r0;
        r0.LIZLLL();
        v.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0k5p
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
                getClass();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
                C1310230k5i c1310230k5i = this.a;
                c1310230k5i.f.LJIJI(c1310230k5i.a);
                LIZJ();
            }
        });
        UiExtKt.LIZJ(UnitUtils.dp2px(8), v);
    }
}
