package X;

import Y.ACListenerS16S0200000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2307108uA extends LandscapeFragmentBasePresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307108uA(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        C2302508tQ value;
        Aweme aweme;
        if (z && (value = LLJZIJLIL().v1.getValue()) != null && value.LIZ == 1) {
            LLJZIJLIL().H = true;
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            C09CE.LJJIFFI(aweme, LLJZ().g1);
        }
    }

    public final void LLLIILIL(boolean z) {
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(300L);
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.03qx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(0.0f);
            ViewExtensionsKt.makeGone(getView());
        }
    }

    public final void LLLIL(boolean z) {
        ViewExtensionsKt.LJIIIIZZ(getView());
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
            viewPropertyAnimatorAlpha.setDuration(300L);
            viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator()).start();
        } else {
            getView().animate().cancel();
            getView().setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C1047903wY c1047903wY;
        Aweme aweme;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        UrlModel cover = null;
        if ((view instanceof C1047903wY) && (c1047903wY = (C1047903wY) view) != null) {
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
                if (aweme != null && (video = aweme.getVideo()) != null) {
                    cover = video.getCover();
                }
            } else {
                aweme = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
            lightenImageRequestBuilderLoad.into(c1047903wY.a);
            lightenImageRequestBuilderLoad.display();
            TextView textView = c1047903wY.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1694890u68.LJI(aweme));
            sb.append((char) 38598);
            textView.setText(StringBuilderCache.release(sb));
            c1047903wY.b.measure(0, 0);
            Log log = Log.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("width = ");
            sb2.append(c1047903wY.b.getMeasuredWidth());
            log.d("LandscapeMixCoverIconView", StringBuilderCache.release(sb2));
            ViewGroup.LayoutParams layoutParams = c1047903wY.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart((int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - ((c1047903wY.b.getMeasuredWidth() * 2.0f) / 3)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1047903wY.b, marginLayoutParams);
        }
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C954203hR(new ALambdaS888S0100000_4(this, 395)));
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C954203hR(new ALambdaS888S0100000_4(this, 396)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C954203hR(new ALambdaS888S0100000_4(this, 397)));
        View view2 = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, this, 746));
    }
}
