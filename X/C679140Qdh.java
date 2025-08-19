package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679140Qdh {
    public final FrameLayout LIZ;
    public View LIZIZ;
    public TextView LIZJ;

    public C679140Qdh(FrameLayout containerView) throws Throwable {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(containerView.getContext()), R.layout.__res_0x7f0d20ca, containerView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        TextView textView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wu2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.LIZIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view = null;
        }
        int iLJIIIZ = (C706770RhA.LJIIIZ(view.getContext()) * 16) / 9;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video Height: ");
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        sb.append(aVScreenAdaptPresenter.LIZ());
        sb.append("video width: ");
        View view2 = this.LIZIZ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view2 = null;
        }
        sb.append(C706770RhA.LJIIIZ(view2.getContext()));
        sb.append("expireSurfaceHeight: ");
        sb.append(iLJIIIZ);
        sb.append("  screenHeight: ");
        View view3 = this.LIZIZ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view3 = null;
        }
        sb.append(C706770RhA.LIZJ(view3.getContext()));
        sb.append("textHeight: ");
        TextView textView2 = this.LIZJ;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
            textView2 = null;
        }
        sb.append(textView2.getHeight());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hasStatusBar: ");
        sb2.append(aVScreenAdaptPresenter.LJ());
        sb2.append("  statusBarHeight: ");
        View view4 = this.LIZIZ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view4 = null;
        }
        sb2.append(C706770RhA.LJIILIIL(view4.getContext()));
        StringBuilderCache.release(sb2);
        View view5 = this.LIZIZ;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCurView");
            view5 = null;
        }
        int iLIZJ = C706770RhA.LIZJ(view5.getContext());
        int iLIZ = (int) ((aVScreenAdaptPresenter.LIZ() * 0.54f) + aVScreenAdaptPresenter.LIZLLL());
        int iLIZIZ = C427150GiE.LIZIZ(containerView.getContext(), 256);
        int iLIZIZ2 = C427150GiE.LIZIZ(containerView.getContext(), 15);
        TextView textView3 = this.LIZJ;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
            textView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = (((iLIZJ - iLIZ) + iLIZIZ) - iLIZIZ2) / 2;
        TextView textView4 = this.LIZJ;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hintTextView");
        } else {
            textView = textView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
    }
}
