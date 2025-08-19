package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.zoom.IMSimpleLargeFontHelper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0yIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1856390yIc implements C1D9E {
    public final View LIZIZ;
    public final InterfaceC2215908fS LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public View LJFF;
    public int LJI;
    public boolean LJII;

    @Override // X.C1D9E
    public void LIZ() {
    }

    public int LJ() {
        return this.LIZLLL;
    }

    public final void LJFF() {
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public AbstractC1856390yIc(View mLayout, InterfaceC2215908fS btnAbility) {
        Intrinsics.checkNotNullParameter(mLayout, "mLayout");
        Intrinsics.checkNotNullParameter(btnAbility, "btnAbility");
        this.LIZIZ = mLayout;
        this.LIZJ = btnAbility;
        this.LIZLLL = 36;
        this.LJ = true;
        this.LJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.C1D9E
    public void LIZJ(VideoItemParams videoItemParams, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (CollectionsKt___CollectionsKt.getOrNull(data, 0) == null) {
            this.LIZJ.hide();
            return;
        }
        View view = this.LJFF;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.LJ) {
            float f = 1.0f;
            if (C08XK.LIZIZ()) {
                float fLIZ = C08XK.LIZ();
                if (fLIZ > 1.0f) {
                    f = fLIZ;
                }
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * f);
            this.LJI = iRoundToInt;
            if (!this.LJII) {
                View view2 = this.LJFF;
                if (view2 != null) {
                    IMSimpleLargeFontHelper.LIZIZ(view2, f, iRoundToInt, 4);
                }
                ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = this.LJI;
                }
                this.LJII = true;
            }
        }
    }

    public final void LIZLLL(IMContact imContact, AvatarImageView view) {
        ScalingUtils.ScaleType scaleType;
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zLJIIIIZZ = C1838770xqC.LJIIIIZZ(imContact);
        GenericDraweeHierarchy hierarchy = view.getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setRoundAsCircle(!zLJIIIIZZ);
        hierarchy.setRoundingParams(roundingParams);
        GenericDraweeHierarchy hierarchy2 = view.getHierarchy();
        if (zLJIIIIZZ) {
            scaleType = ScalingUtils.ScaleType.CENTER_INSIDE;
        } else {
            scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        }
        hierarchy2.setActualImageScaleType(scaleType);
        C1744080vNT.LIZJ(view, C1748520vUd.LIZLLL(imContact));
        ImFrescoHelper.LIZ(view, imContact.getDisplayAvatar(), getClass().getSimpleName());
    }
}
