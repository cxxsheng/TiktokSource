package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678340QcP implements InterfaceC1337420knZ {
    public final CommerceChallengeGuideLayout LIZ;

    @Override // X.InterfaceC1337420knZ
    public final void LIZ() {
        CommerceChallengeGuideLayout commerceChallengeGuideLayout = this.LIZ;
        if (commerceChallengeGuideLayout != null) {
            commerceChallengeGuideLayout.LIZ();
        }
    }

    @Override // X.InterfaceC1337420knZ
    public final void LIZJ() {
        CommerceChallengeGuideLayout commerceChallengeGuideLayout = this.LIZ;
        if (commerceChallengeGuideLayout != null) {
            commerceChallengeGuideLayout.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1337420knZ
    public final void LIZIZ(MDMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        CommerceChallengeGuideLayout commerceChallengeGuideLayout = this.LIZ;
        if (commerceChallengeGuideLayout != null) {
            commerceChallengeGuideLayout.LIZIZ(music);
        }
    }

    public final void LIZLLL(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "newFaceStickerBean");
        CommerceChallengeGuideLayout commerceChallengeGuideLayout = this.LIZ;
        if (commerceChallengeGuideLayout != null) {
            commerceChallengeGuideLayout.LIZJ(newFaceStickerBean);
        }
    }

    public C678340QcP(ViewStub guideViewStub, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(guideViewStub, "guideViewStub");
        if (guideViewStub.getParent() != null) {
            guideViewStub.setLayoutResource(R.layout.__res_0x7f0d071f);
            guideViewStub.setInflatedId(R.id.efj);
            View viewInflate = guideViewStub.inflate();
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceChallengeGuideLayout");
            this.LIZ = (CommerceChallengeGuideLayout) viewInflate;
        } else {
            this.LIZ = (CommerceChallengeGuideLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(guideViewStub, R.id.efj);
        }
        CommerceChallengeGuideLayout commerceChallengeGuideLayout = this.LIZ;
        if (commerceChallengeGuideLayout != null) {
            if (i != 1) {
                if (i != 4) {
                    i2 = R.layout.__res_0x7f0d071d;
                } else {
                    i2 = R.layout.__res_0x7f0d071e;
                }
            } else {
                i2 = R.layout.__res_0x7f0d071a;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(commerceChallengeGuideLayout.getContext()), i2, commerceChallengeGuideLayout, true);
        }
    }
}
