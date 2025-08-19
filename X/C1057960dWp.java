package X;

import Y.ACListenerS42S0100000_4;
import Y.ATListenerS630S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGsTouchPrefetchV2;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import kotlin.jvm.internal.ALambdaS497S0200000_24;

/* renamed from: X.0dWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057960dWp extends C1225190hsY {
    public FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f2866t;
    public int u;
    public int v;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        FragmentActivity activity;
        InterfaceC1057950dWo searchEntranceAbility;
        FrameLayout frameLayout;
        super.LJJJJJL(qModel);
        this.s = (FrameLayout) LJJJJLI(R.id.fz_);
        this.f2866t = (ImageView) LJJJJLI(R.id.f0p);
        Fragment fragmentLJJJJLL = LJJJJLL();
        Context context = null;
        if (fragmentLJJJJLL != null && (activity = fragmentLJJJJLL.getActivity()) != null && (searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility(activity)) != null) {
            FrameLayout frameLayout2 = this.s;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            LJJJLL(searchEntranceAbility);
            FrameLayout frameLayout3 = this.s;
            if (frameLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS42S0100000_4(searchEntranceAbility, 256));
            }
            if (SearchGsTouchPrefetchV2.INSTANCE.getEnable() && (frameLayout = this.s) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new ATListenerS630S0100000_24(searchEntranceAbility, 14));
            }
            DuxWindowAdaptManager.INSTANCE.getClass();
            this.v = DuxWindowAdaptManager.LJI(null).LIZJ;
            FrameLayout frameLayout4 = this.s;
            if (frameLayout4 != null) {
                context = frameLayout4.getContext();
            }
            C814870Vr8.LIZ(new BreakPointConfig(context), new ALambdaS497S0200000_24(this, searchEntranceAbility, 74));
            return;
        }
        FrameLayout frameLayout5 = this.s;
        if (frameLayout5 == null) {
            return;
        }
        frameLayout5.setVisibility(8);
    }

    public final void LJJJLL(InterfaceC1057950dWo interfaceC1057950dWo) {
        ImageView imageView;
        ImageView imageView2;
        int width;
        int height;
        int width2;
        int height2;
        Drawable drawable;
        ImageView imageView3;
        ImageView imageView4;
        C1057940dWn c1057940dWnYt = interfaceC1057950dWo.yt();
        if (c1057940dWnYt == null) {
            View viewKx = interfaceC1057950dWo.kx();
            View viewUS = interfaceC1057950dWo.uS();
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            if (viewKx != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewKx, iArr);
            }
            if (viewUS != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewUS, iArr2);
            }
            int i = iArr[0];
            int i2 = this.u;
            iArr[0] = i + i2;
            iArr2[0] = iArr2[0] + i2;
            if (viewKx != null) {
                width = viewKx.getWidth();
                height = viewKx.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            float f = iArr[0];
            float f2 = iArr[1];
            if (viewUS != null) {
                width2 = viewUS.getWidth();
                height2 = viewUS.getHeight();
            } else {
                width2 = 0;
                height2 = 0;
            }
            float f3 = iArr2[0];
            float f4 = iArr2[1];
            boolean z = viewUS instanceof ImageView;
            ImageView.ScaleType scaleType = null;
            if (z && (imageView4 = (ImageView) viewUS) != null) {
                drawable = imageView4.getDrawable();
            } else {
                drawable = null;
            }
            if (z && (imageView3 = (ImageView) viewUS) != null) {
                scaleType = imageView3.getScaleType();
            }
            c1057940dWnYt = new C1057940dWn(width, height, f, f2, width2, height2, f3, f4, drawable, scaleType);
        }
        if (c1057940dWnYt.LIZJ > 0.0f && c1057940dWnYt.LIZLLL > 0.0f && c1057940dWnYt.LJI > 0.0f && c1057940dWnYt.LJII > 0.0f) {
            FrameLayout frameLayout = this.s;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new CoordinatorLayout.LayoutParams(c1057940dWnYt.LIZ, c1057940dWnYt.LIZIZ));
            }
            FrameLayout frameLayout2 = this.s;
            if (frameLayout2 != null) {
                frameLayout2.setX(c1057940dWnYt.LIZJ);
            }
            FrameLayout frameLayout3 = this.s;
            if (frameLayout3 != null) {
                frameLayout3.setY(c1057940dWnYt.LIZLLL);
            }
            ImageView.ScaleType scaleType2 = c1057940dWnYt.LJIIIZ;
            if (scaleType2 != null && (imageView2 = this.f2866t) != null) {
                imageView2.setScaleType(scaleType2);
            }
            Drawable drawable2 = c1057940dWnYt.LJIIIIZZ;
            if (drawable2 != null && (imageView = this.f2866t) != null) {
                imageView.setImageDrawable(drawable2);
            }
            ImageView imageView5 = this.f2866t;
            if (imageView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView5, new FrameLayout.LayoutParams(c1057940dWnYt.LJ, c1057940dWnYt.LJFF));
            }
            ImageView imageView6 = this.f2866t;
            if (imageView6 != null) {
                imageView6.setTranslationX(Math.abs(c1057940dWnYt.LJI - c1057940dWnYt.LIZJ));
            }
            ImageView imageView7 = this.f2866t;
            if (imageView7 != null) {
                imageView7.setTranslationY(Math.abs(c1057940dWnYt.LJII - c1057940dWnYt.LIZLLL));
                return;
            }
            return;
        }
        FrameLayout frameLayout4 = this.s;
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(8);
        }
    }
}
