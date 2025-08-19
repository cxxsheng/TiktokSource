package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307861FFd {
    public final View LIZ;
    public final View LIZIZ;
    public final ViewGroup LIZJ;
    public final DuxImageView LIZLLL;
    public final DuxImageView LJ;

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        DuxImageView duxImageView = this.LIZLLL;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        DuxImageView duxImageView2 = this.LJ;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(8);
        }
        DuxImageView duxImageView3 = this.LIZLLL;
        if (duxImageView3 != null) {
            duxImageView3.setTranslationX(0.0f);
            duxImageView3.setTranslationY(0.0f);
            duxImageView3.setAlpha(1.0f);
            duxImageView3.setScaleX(1.0f);
            duxImageView3.setScaleY(1.0f);
        }
        DuxImageView duxImageView4 = this.LJ;
        if (duxImageView4 != null) {
            duxImageView4.setTranslationX(0.0f);
            duxImageView4.setTranslationY(0.0f);
            duxImageView4.setAlpha(1.0f);
            duxImageView4.setScaleX(1.0f);
            duxImageView4.setScaleY(1.0f);
        }
    }

    public C2307861FFd(View targetView, View rootView, int i) {
        View viewInflate;
        ViewGroup viewGroup;
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = targetView;
        this.LIZIZ = rootView;
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, i);
        if (viewStub != null) {
            viewInflate = viewStub.inflate();
        } else {
            viewInflate = null;
        }
        if (viewInflate instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewInflate;
        } else {
            viewGroup = null;
        }
        this.LIZJ = viewGroup;
        if (viewGroup != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kvq);
        } else {
            duxImageView = null;
        }
        this.LIZLLL = duxImageView;
        this.LJ = viewGroup != null ? (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.kvr) : null;
    }
}
