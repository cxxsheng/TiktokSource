package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerVisibleExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileHolderMethodCostOptExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.widget.cornermanager.ProfileHolderCornerManager;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DX5, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DX5 extends AbstractC1040350d4Q<C961370b12> {
    public ImageView LJI;
    public C1693150u3K LJII;
    public final C1DX9 LJIIIIZZ = new InterfaceC21293718Eq() { // from class: X.1DX9
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "school_video";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            ImageView imageView = this.LIZ.LJI;
            if (imageView != null) {
                imageView.getVisibility();
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Object aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C961370b12 c961370b12LJIJI = this.LIZ.LJIJI(aweme);
            if (c961370b12LJIJI != null) {
                this.LIZ.LJJ(c961370b12LJIJI);
            }
            ImageView imageView = this.LIZ.LJI;
            if (imageView != null && imageView.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };

    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJI, reason: merged with bridge method [inline-methods] */
    public final C961370b12 LJIJI(Object obj) {
        Aweme aweme;
        if (obj instanceof Aweme) {
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            boolean z = false;
            if (c1dxtLIZ != null && (aweme = (Aweme) obj) != null && SchoolService.INSTANCE.LJIIL(aweme) && c1dxtLIZ.LJIIIZ && c1dxtLIZ.LJIIIIZZ == 0 && !c1dxtLIZ.LJJIIJ(aweme)) {
                z = true;
            }
            return new C961370b12(z);
        }
        return null;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        ProfileAwemeHolder profileAwemeHolder;
        C1DX4 c1dx4;
        C961370b12 state = (C961370b12) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = ProfileAwemeHolderCornerAbilityExperiment.LIZIZ;
        if (((HolderCornerConfig) lazy.getValue()).getRightBottomEnabled()) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            RecyclerView.ViewHolder viewHolderLJIIJJI = LJIIJJI();
            if ((viewHolderLJIIJJI instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) viewHolderLJIIJJI) != null && (c1dx4 = profileAwemeHolder.d) != null) {
                C1DX9 protocol = this.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(protocol, "protocol");
                if (((HolderCornerConfig) lazy.getValue()).getRightBottomEnabled()) {
                    ProfileHolderCornerManager<Aweme> profileHolderCornerManager = c1dx4.LIZ;
                    profileHolderCornerManager.getClass();
                    if (!profileHolderCornerManager.LIZ.contains(protocol)) {
                        profileHolderCornerManager.LIZ.add(protocol);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        LJJ(state);
    }

    public final void LJJ(C961370b12 c961370b12) {
        ImageView imageView;
        ImageView imageView2;
        if (!c961370b12.LIZ) {
            ImageView imageView3 = this.LJI;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
                return;
            }
            return;
        }
        if (this.LJI == null) {
            C1693150u3K c1693150u3K = this.LJII;
            if (c1693150u3K != null) {
                imageView = (ImageView) c1693150u3K.LIZ(R.id.wwy);
            } else {
                imageView = null;
            }
            this.LJI = imageView;
            if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (imageView2 = this.LJI) != null) {
                imageView2.setVisibility(8);
            }
        }
        ImageView imageView4 = this.LJI;
        if (imageView4 != null) {
            imageView4.setVisibility(0);
        }
        ImageView imageView5 = this.LJI;
        if (imageView5 != null && ViewExtensionsKt.isVisibile(imageView5)) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            PandaViewUtils.LJIILIIL(imageView5, ProfileLargeFontModeUtil.LJIIZILJ(15));
            IndicatorExternalsKt.LIZ(imageView5, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (ProfileHolderMethodCostOptExp.LIZ()) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wwz);
            if (viewStub != null) {
                this.LJII = new C1693150u3K(viewStub);
                return;
            }
            return;
        }
        this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wwy);
        if (!ProfileAwemeHolderCornerVisibleExperiment.LIZ() || (imageView = this.LJI) == null) {
            return;
        }
        imageView.setVisibility(8);
    }
}
