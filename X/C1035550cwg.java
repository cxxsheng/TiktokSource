package X;

import Y.ACListenerS61S0100000_24;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035550cwg extends QPresenter {
    public C1080670e7S a;
    public C1659990tBq b;
    public ValueAnimator c;
    public C1665340tKT d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1665340tKT c1665340tKT;
        C1080670e7S c1080670e7S;
        boolean zBooleanValue;
        C1659990tBq c1659990tBq = null;
        if (qModel instanceof C1665340tKT) {
            c1665340tKT = (C1665340tKT) qModel;
        } else {
            c1665340tKT = null;
        }
        this.d = c1665340tKT;
        Context context = getQContext().context();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ((FragmentActivity) context, null, true);
        if (viewModelProviderLIZIZ != null) {
            c1080670e7S = (C1080670e7S) viewModelProviderLIZIZ.get(C1080670e7S.class);
        } else {
            c1080670e7S = null;
        }
        this.a = c1080670e7S;
        Fragment fragment = getQContext().getUiManager().getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1659990tBq = (C1659990tBq) viewModelProviderLIZ.get(C1659990tBq.class);
            }
            this.b = c1659990tBq;
        }
        getView().setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
        objectAnimatorOfFloat.setStartDelay(100L);
        this.c = objectAnimatorOfFloat;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.dw0), new ACListenerS61S0100000_24(this, 73));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.s2e);
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commercialize.feed.photo.model.AdSlidePhotoModel");
        Boolean bool = ((C1665340tKT) qModel).i;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        imageView.setSelected(zBooleanValue);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS61S0100000_24(this, 74));
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
