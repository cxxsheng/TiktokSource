package X;

import android.os.Build;
import android.util.Pair;
import android.util.Size;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.tab.adapter.awemelist.widget.FixRatioRoundFrameLayout;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10Jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19267410Jh extends C1DXP {
    public final FixRatioRoundFrameLayout C1;
    public final DuxAvatar H1;
    public final C0BMY L0;
    public final DuxTextView L1;
    public boolean P0;
    public final ConstraintLayout P1;
    public boolean T1;
    public C10IV V0;
    public final ImageView V1;
    public final FrameLayout b1;
    public final Lazy b2;
    public final DuxCheckBox g1;
    public final ViewStub p1;
    public final DmtTextView u1;
    public final DmtTextView v1;
    public final DmtTextView x1;
    public final View y1;

    public final C1892700zFB H2() {
        return (C1892700zFB) this.b2.getValue();
    }

    public final void J2() {
        String str;
        CharSequence contentDescription;
        DuxCheckBox duxCheckBox = this.g1;
        if (duxCheckBox != null && duxCheckBox.isChecked()) {
            str = "已选中";
        } else {
            str = "未选中";
        }
        if (Build.VERSION.SDK_INT >= 30) {
            LongPressLayout longPressLayout = this.H0;
            if (longPressLayout != null) {
                longPressLayout.setStateDescription(str);
            }
            this.b1.setStateDescription(str);
            return;
        }
        LongPressLayout longPressLayout2 = this.H0;
        if (longPressLayout2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            LongPressLayout longPressLayout3 = this.H0;
            if (longPressLayout3 == null || (contentDescription = longPressLayout3.getContentDescription()) == null) {
                contentDescription = "";
            }
            sb.append((Object) contentDescription);
            longPressLayout2.setContentDescription(StringBuilderCache.release(sb));
        }
        this.b1.setContentDescription(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXP
    public final void q2() {
        Boolean boolValueOf;
        UrlModel urlModel;
        int iIntValue;
        Size size;
        UrlModel urlModel2;
        UrlModel urlModelLJIILJJIL;
        GenericDraweeHierarchy hierarchy;
        if (!this.T1) {
            super.q2();
            return;
        }
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            smartImageView.setImageResource(R.color.__res_0x7f061728);
        }
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null && (hierarchy = smartImageView2.getHierarchy()) != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        Video video = ((Aweme) this.a).getVideo();
        if (video == null) {
            return;
        }
        Size size2 = null;
        size2 = null;
        size = null;
        size = null;
        UrlModel urlModel3 = null;
        size = null;
        Size size3 = null;
        if (video.getResetCover() != null) {
            Pair<Integer, UrlModel> pairLIZLLL = C1902270zUc.LIZLLL(video);
            Object first = pairLIZLLL.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            iIntValue = ((Number) first).intValue();
            UrlModel urlModel4 = (UrlModel) pairLIZLLL.second;
            if (urlModel4 != null) {
                Integer width = urlModel4.getWidth();
                Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                int iIntValue2 = width.intValue();
                Integer height = urlModel4.getHeight();
                Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                size2 = new Size(iIntValue2, height.intValue());
            }
            m2((UrlModel) pairLIZLLL.second, FunctoolsKt.LIZIZ(this), H2());
        } else {
            Aweme aweme = (Aweme) this.a;
            if (aweme != null) {
                boolValueOf = Boolean.valueOf(aweme.isCopyRightLongVideo());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                Aweme aweme2 = (Aweme) this.a;
                if (aweme2 != null) {
                    urlModelLJIILJJIL = C1695730u7U.LJIILJJIL(aweme2);
                    if (urlModelLJIILJJIL != null) {
                        Integer width2 = urlModelLJIILJJIL.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
                        int iIntValue3 = width2.intValue();
                        Integer height2 = urlModelLJIILJJIL.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
                        size3 = new Size(iIntValue3, height2.intValue());
                    }
                } else {
                    urlModelLJIILJJIL = null;
                }
                m2(urlModelLJIILJJIL, FunctoolsKt.LIZIZ(this), H2());
            } else {
                Aweme aweme3 = (Aweme) this.a;
                if (aweme3 != null) {
                    urlModel = aweme3.mediumAiCoverSmall;
                } else {
                    urlModel = null;
                }
                if (I2(urlModel)) {
                    Aweme aweme4 = (Aweme) this.a;
                    if (aweme4 != null && (urlModel2 = aweme4.mediumAiCoverSmall) != null) {
                        Integer width3 = urlModel2.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width3, "getWidth(...)");
                        int iIntValue4 = width3.intValue();
                        Integer height3 = urlModel2.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height3, "getHeight(...)");
                        size = new Size(iIntValue4, height3.intValue());
                    } else {
                        size = null;
                    }
                    Aweme aweme5 = (Aweme) this.a;
                    if (aweme5 != null) {
                        urlModel3 = aweme5.mediumAiCoverSmall;
                    }
                    m2(urlModel3, FunctoolsKt.LIZIZ(this), H2());
                    iIntValue = 7;
                    size2 = size;
                } else if (I2(video.yCoverHor)) {
                    UrlModel urlModel5 = video.yCoverHor;
                    if (urlModel5 != null) {
                        Integer width4 = urlModel5.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width4, "getWidth(...)");
                        int iIntValue5 = width4.intValue();
                        Integer height4 = urlModel5.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height4, "getHeight(...)");
                        size3 = new Size(iIntValue5, height4.intValue());
                    }
                    m2(video.yCover, FunctoolsKt.LIZIZ(this), H2());
                } else if (I2(video.yCover)) {
                    UrlModel urlModel6 = video.yCover;
                    if (urlModel6 != null) {
                        Integer width5 = urlModel6.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width5, "getWidth(...)");
                        int iIntValue6 = width5.intValue();
                        Integer height5 = urlModel6.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height5, "getHeight(...)");
                        size3 = new Size(iIntValue6, height5.intValue());
                    }
                    m2(video.yCover, FunctoolsKt.LIZIZ(this), H2());
                } else {
                    Pair<Integer, UrlModel> pairLIZJ = C1902270zUc.LIZJ(video);
                    Object first2 = pairLIZJ.first;
                    Intrinsics.checkNotNullExpressionValue(first2, "first");
                    iIntValue = ((Number) first2).intValue();
                    UrlModel urlModel7 = (UrlModel) pairLIZJ.second;
                    if (urlModel7 != null) {
                        Integer width6 = urlModel7.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width6, "getWidth(...)");
                        int iIntValue7 = width6.intValue();
                        Integer height6 = urlModel7.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height6, "getHeight(...)");
                        size2 = new Size(iIntValue7, height6.intValue());
                    }
                    m2((UrlModel) pairLIZJ.second, FunctoolsKt.LIZIZ(this), H2());
                }
            }
            size = size3;
            iIntValue = 7;
            size2 = size;
        }
        Lazy lazy = PostTabHolderHelper.LIZ;
        FixRatioRoundFrameLayout fixRatioRoundFrameLayout = this.C1;
        Aweme aweme6 = (Aweme) this.a;
        SmartImageView mCoverView = this.b;
        Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
        PostTabHolderHelper.LJIJI(fixRatioRoundFrameLayout, aweme6, mCoverView, iIntValue, PostLayoutType.waterfall, size2);
    }

    public final boolean I2(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemePermissionChangedEvent(C1672530tW4 c1672530tW4) {
        Aweme aweme;
        String aid;
        Integer numValueOf;
        AwemeStatus status;
        if (c1672530tW4 != null && (aweme = c1672530tW4.LIZIZ) != null) {
            String aid2 = aweme.getAid();
            Aweme aweme2 = (Aweme) this.a;
            Integer numValueOf2 = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid2, aid)) {
                return;
            }
            Aweme aweme3 = (Aweme) this.a;
            if (aweme3 != null && (status = aweme3.getStatus()) != null) {
                numValueOf = Integer.valueOf(status.getPrivateStatus());
            } else {
                numValueOf = null;
            }
            AwemeStatus status2 = aweme.getStatus();
            if (status2 != null) {
                numValueOf2 = Integer.valueOf(status2.getPrivateStatus());
            }
            if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
                ((Aweme) this.a).setStatus(aweme.getStatus());
            }
            Boolean cache = SharePrefCache.inst().getIsPrivateAvailable().getCache();
            Aweme aweme4 = (Aweme) this.a;
            boolean z = this.W;
            int i = this.N;
            Intrinsics.checkNotNull(cache);
            G2(i, aweme4, z, cache.booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19267410Jh(View view, InterfaceC1477705jg clickListener, C0BMY action) {
        super(view, "favorites_video_list", clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(action, "action");
        this.L0 = action;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g1 = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c88);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n9_);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d2b40);
        this.p1 = viewStub;
        this.u1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12h_res_0x7f0ab63c);
        this.v1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3jp_res_0x7f0abfe1);
        this.x1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.y1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b9a);
        this.C1 = (FixRatioRoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v4__res_0x7f0a90bb);
        this.H1 = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ygo);
        this.L1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3k7_res_0x7f0ac01e);
        this.P1 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dti);
        this.V1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4gk_res_0x7f0ac5b3);
        this.b2 = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 217));
    }

    @Override // X.C1DXP
    public final void G2(int i, Aweme aweme, boolean z, boolean z2) {
        Boolean boolValueOf;
        boolean z3;
        super.G2(i, aweme, z, z2);
        if (this.T1) {
            ImageView imageView = this.V1;
            if (imageView != null) {
                if (imageView.getVisibility() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf = Boolean.valueOf(z3);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                DmtTextView dmtTextView = this.v1;
                if (dmtTextView != null) {
                    ViewExtensionsKt.makeGone(dmtTextView);
                    return;
                }
                return;
            }
            DmtTextView dmtTextView2 = this.v1;
            if (dmtTextView2 == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(dmtTextView2);
        }
    }
}
