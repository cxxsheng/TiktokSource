package X;

import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerVisibleExperiment;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.widget.cornermanager.ProfileHolderCornerManager;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DX6, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DX6 extends AbstractC1040350d4Q<C1DX7> {
    public ImageView LJI;
    public boolean LJII;
    public String LJIIIIZZ = "";
    public final C1DX8 LJIIIZ = new InterfaceC21293718Eq() { // from class: X.1DX8
        @Override // X.InterfaceC21293718Eq
        public final String getToken() {
            return "private_video_locked";
        }

        @Override // X.InterfaceC21293718Eq
        public final void hide() {
            ImageView imageView = this.LIZ.LJI;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }

        @Override // X.InterfaceC21293718Eq
        public final boolean LIZ(Object aweme) {
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C1DX7 c1dx7LJIJI = this.LIZ.LJIJI(aweme);
            if (c1dx7LJIJI != null) {
                this.LIZ.LJJI(c1dx7LJIJI);
            }
            ImageView imageView = this.LIZ.LJI;
            if (imageView != null && imageView.getVisibility() == 0) {
                return true;
            }
            return false;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LJJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        ProfileAwemeHolder profileAwemeHolder;
        C1DX4 c1dx4;
        C1DX7 state = (C1DX7) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Lazy lazy = ProfileAwemeHolderCornerAbilityExperiment.LIZIZ;
        if (((HolderCornerConfig) lazy.getValue()).getRightBottomEnabled()) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            RecyclerView.ViewHolder viewHolderLJIIJJI = LJIIJJI();
            if ((viewHolderLJIIJJI instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) viewHolderLJIIJJI) != null && (c1dx4 = profileAwemeHolder.d) != null) {
                C1DX8 protocol = this.LJIIIZ;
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
        LJJI(state);
    }

    public final void LJJI(C1DX7 c1dx7) {
        ImageView imageView = this.LJI;
        if (imageView != null) {
            imageView.setVisibility(c1dx7.LIZ);
        }
        int i = c1dx7.LIZIZ;
        if (i > 0) {
            if (c1dx7.LIZJ > 0) {
                Drawable drawable = ContextCompat.getDrawable(LJIIIZ(), c1dx7.LIZIZ);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), c1dx7.LIZJ));
                    ImageView imageView2 = this.LJI;
                    if (imageView2 != null) {
                        imageView2.setImageDrawable(drawableMutate);
                    }
                }
            } else {
                ImageView imageView3 = this.LJI;
                if (imageView3 != null) {
                    imageView3.setImageResource(i);
                }
            }
        }
        this.LJIIIIZZ = c1dx7.LIZLLL;
        ImageView imageView4 = this.LJI;
        if (imageView4 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            PandaViewUtils.LJIILIIL(imageView4, ProfileLargeFontModeUtil.LJIIZILJ(15));
            IndicatorExternalsKt.LIZ(imageView4, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1DX7 LJIJI(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DX6.LJIJI(java.lang.Object):X.1DX7");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (LJJ()) {
            this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4gl_res_0x7f0ac5b4);
        } else {
            this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4gk_res_0x7f0ac5b3);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            ViewExtensionFunctionsKt.setMargin(this.LJI, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
        if (ProfileAwemeHolderCornerVisibleExperiment.LIZ() && (imageView = this.LJI) != null) {
            imageView.setVisibility(8);
        }
    }
}
