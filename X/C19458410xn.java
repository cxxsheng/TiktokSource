package X;

import Y.ACListenerS14S0300000_13;
import Y.ACListenerS40S0100000_2;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.share.RadiusConstraintLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19458410xn extends C1DXN {
    public final DmtTextView A;
    public final DmtTextView B;
    public final LinearLayout C;
    public final View D;
    public boolean E;
    public final int z;

    @Override // X.C1DXN
    public final void r2() {
        super.r2();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qki);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3466));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1DXN
    public final void q2() {
        FixedRatioFrameLayout fixedRatioFrameLayout;
        super.q2();
        List<ImageInfo> imageInfos = ((Aweme) this.a).getImageInfos();
        if (imageInfos != null && !imageInfos.isEmpty()) {
            ImageInfo imageInfo = imageInfos.get(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qki);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                fixedRatioFrameLayout = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.container);
            } else {
                fixedRatioFrameLayout = null;
            }
            Lazy lazy = PostTabHolderHelper.LIZ;
            Intrinsics.checkNotNull(imageInfo);
            PostTabHolderHelper.LJIIZILJ(fixedRatioFrameLayout, imageInfo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u2(boolean z) {
        long diggCount;
        long j;
        AwemeStatistics statistics;
        if (z) {
            this.f4706m.setCompoundDrawablesWithIntrinsicBounds(PostTabHolderHelper.LIZJ(), (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            this.f4706m.setCompoundDrawablesWithIntrinsicBounds(PostTabHolderHelper.LJIIJ(this.E), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        Aweme aweme = (Aweme) this.a;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        if (z) {
            j = 1;
        } else {
            j = -1;
        }
        String strLIZ = C1HGI.LIZ(diggCount + j);
        this.f4706m.setText(strLIZ);
        this.f4706m.setContentDescription(this.h.getString(R.string.__res_0x7f116e5c, strLIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19458410xn(View view, String eventLabel, InterfaceC1477705jg clickListener, int i) {
        super(view, eventLabel, clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.z = i;
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc);
        this.B = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._12h_res_0x7f0ab63c);
        this.C = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b9a);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fa0);
    }

    @Override // X.C1DXN
    public final void p2(Aweme aweme, int i, boolean z, String str, boolean z2, int i2) {
        AwemeStatus status;
        Drawable drawableMutate;
        DmtTextView dmtTextView;
        super.p2(aweme, i, z, str, z2, i2);
        int i3 = this.z;
        boolean z3 = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    LinearLayout linearLayout = this.C;
                    if (linearLayout != null) {
                        ViewExtensionsKt.makeGone(linearLayout);
                    }
                    DmtTextView dmtTextView2 = this.B;
                    if (dmtTextView2 != null) {
                        ViewExtensionsKt.makeGone(dmtTextView2);
                    }
                    DmtTextView dmtTextView3 = this.A;
                    if (dmtTextView3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(dmtTextView3);
                    }
                    DmtTextView dmtTextView4 = this.A;
                    if (dmtTextView4 != null) {
                        dmtTextView4.setPadding(dmtTextView4.getPaddingLeft(), dmtTextView4.getPaddingTop(), dmtTextView4.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            } else {
                LinearLayout linearLayout2 = this.C;
                if (linearLayout2 != null) {
                    ViewExtensionsKt.makeGone(linearLayout2);
                }
                DmtTextView dmtTextView5 = this.B;
                if (dmtTextView5 != null) {
                    ViewExtensionsKt.makeGone(dmtTextView5);
                }
                DmtTextView dmtTextView6 = this.A;
                if (dmtTextView6 != null) {
                    ViewExtensionsKt.makeGone(dmtTextView6);
                }
            }
        } else {
            LinearLayout linearLayout3 = this.C;
            if (linearLayout3 != null) {
                ViewExtensionsKt.LJIIIIZZ(linearLayout3);
            }
            DmtTextView dmtTextView7 = this.B;
            if (dmtTextView7 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView7);
            }
            DmtTextView dmtTextView8 = this.A;
            if (dmtTextView8 != null) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView8);
            }
            DmtTextView dmtTextView9 = this.A;
            if (dmtTextView9 != null) {
                dmtTextView9.setPadding(dmtTextView9.getPaddingLeft(), dmtTextView9.getPaddingTop(), dmtTextView9.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        int i4 = this.z;
        if (i4 != 1 && i4 != 2) {
            z3 = false;
        }
        this.E = z3;
        RadiusConstraintLayout radiusConstraintLayout = (RadiusConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qki);
        if (radiusConstraintLayout != null) {
            radiusConstraintLayout.setRadius(PostTabHolderHelper.LJI());
        }
        Lazy lazy = PostTabHolderHelper.LIZ;
        PostTabHolderHelper.LJIILJJIL(this.A, aweme);
        if (aweme != null && (dmtTextView = this.B) != null) {
            dmtTextView.setText(C207520162h.LJI(aweme.getCreateTime() * 1000));
        }
        if (this.f4706m.getVisibility() == 0) {
            if (aweme != null) {
                status = aweme.getStatus();
            } else {
                status = null;
            }
            if ((status == null || !status.isInReviewing()) && !this.E) {
                this.f4706m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getResources(), R.color.TextSecondary));
                if (this.o.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.bottomToBottom = -1;
                    layoutParams2.startToStart = -1;
                    layoutParams2.endToEnd = 0;
                    layoutParams2.topToTop = R.id.b9a;
                    layoutParams2.setMargins(0, 0, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams2);
                    View view = this.D;
                    if (view != null) {
                        ViewExtensionsKt.makeGone(view);
                    }
                }
                Drawable drawable = this.f4706m.getCompoundDrawables()[0];
                if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                    drawableMutate.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.TextSecondary), PorterDuff.Mode.SRC_ATOP));
                }
            } else {
                this.f4706m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getResources(), R.color.ConstTextInverse));
                if (this.o.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ViewGroup.LayoutParams layoutParams3 = this.o.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams4.bottomToBottom = R.id.container;
                    layoutParams4.startToStart = R.id.container;
                    layoutParams4.endToEnd = -1;
                    layoutParams4.topToTop = -1;
                    layoutParams4.setMargins(PandaViewUtils.LJIIL(8.0f), 0, 0, PandaViewUtils.LJIIL(8.0f));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, layoutParams4);
                    View view2 = this.D;
                    if (view2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view2);
                    }
                }
            }
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        if (!z2 && i2 == 0) {
            this.f4706m.setCompoundDrawablesWithIntrinsicBounds(PostTabHolderHelper.LIZLLL(aweme, this.E), (Drawable) null, (Drawable) null, (Drawable) null);
            TextView txtPlayCount = this.f4706m;
            Intrinsics.checkNotNullExpressionValue(txtPlayCount, "txtPlayCount");
            if (aweme != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(txtPlayCount, new ACListenerS14S0300000_13(aweme, txtPlayCount, this, 25));
            }
        }
    }
}
