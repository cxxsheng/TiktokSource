package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321860kOT extends AntiAddictionPresenter {
    public InterfaceC1321880kOV A;
    public final C1321870kOU B;
    public final View z;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter, X.C818150VwQ
    public final void unBindSafe() {
        if (!V()) {
            super.unBindSafe();
            return;
        }
        this.videoItemParams.getAweme().setShouldStopAweme(false);
        InterfaceC1321880kOV interfaceC1321880kOV = this.A;
        if (interfaceC1321880kOV != null) {
            interfaceC1321880kOV.release();
        }
        this.A = null;
    }

    public final void U() {
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedViewPagerContext feedViewPagerContext;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null) {
            feedViewPagerContext.LJIILLIIL(false);
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null && (interfaceC2238708j8 = videoItemParams2.mOnInternalEventListener) != null) {
            interfaceC2238708j8.onInternalEvent(new C1221130hm0());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kOU] */
    public C1321860kOT(View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.z = root;
        this.B = new C2160908Rw() { // from class: X.0kOU
            @Override // X.C2160908Rw
            public final void LIZLLL() {
                this.LIZ.U();
            }

            @Override // X.C2160908Rw
            public final void LIZIZ(C1316760kGF model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.LIZ.U();
                this.LIZ.getClass();
                C1321860kOT.Z("later", model, 0);
            }

            @Override // X.C2160908Rw
            public final void LJ(C1316760kGF model) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.LIZ.getClass();
                C1321860kOT.Z("manage_alert", model, 0);
            }

            @Override // X.C2160908Rw
            public final void LIZJ(C1316760kGF model, int i) {
                Intrinsics.checkNotNullParameter(model, "model");
                this.LIZ.U();
                this.LIZ.getClass();
                C1321860kOT.Z("remind_later", model, i);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter
    public final void X(boolean z) {
        if (z) {
            if (this.videoItemParams.mFeedContext.feedPlayerContext().LJIIJ().isPrepared() || this.videoItemParams.mFeedContext.feedPlayerContext().LJIIJ().isPlaying()) {
                this.videoItemParams.mFeedContext.feedPlayerContext().LJIIJ().stopPlay();
            }
            InterfaceC1321880kOV interfaceC1321880kOV = this.A;
            if (interfaceC1321880kOV != null) {
                interfaceC1321880kOV.LIZLLL();
            }
            if (this.A == null) {
                U();
            }
            this.videoItemParams.mFeedContext.feedPlayerContext().LJ().hidePlayIcon();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenter, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        InterfaceC1321880kOV interfaceC1321880kOV;
        ViewGroup view;
        if (!V()) {
            super.onBindSafe(qModel);
            return;
        }
        Aweme aweme = this.videoItemParams.getAweme();
        aweme.setShouldStopAweme(true);
        this.A = C1316770kGG.LIZIZ.LIZ(UserMaskScene.FEED, getQContext().context(), getQContext().lifecycleOwner(), this.B, aweme.getAntiAddictionMask().getOriginalUxStyle());
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.z, R.id.ius);
        if (viewGroup == null || (interfaceC1321880kOV = this.A) == null || (view = interfaceC1321880kOV.getView()) == null) {
            return;
        }
        viewGroup.addView(view);
    }

    public static void Z(String str, C1316760kGF c1316760kGF, int i) {
        String str2;
        C1314650kCq c1314650kCq;
        Bundle bundle = new Bundle();
        bundle.putString("action", str);
        if (c1316760kGF == null || (c1314650kCq = c1316760kGF.LJIIIIZZ) == null || (str2 = c1314650kCq.LIZ) == null) {
            str2 = "";
        }
        bundle.putString("notice_type", str2);
        if (i > 0) {
            bundle.putString("remind_min", String.valueOf(i));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_notice_click", bundle, "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenterV2", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.AntiAddictionPresenterV2", "mobClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/compliance/api/services/antiaddiction/mask/user/UserMaskModel;I)V", "0");
    }
}
