package X;

import Y.ACListenerS14S0300000_13;
import Y.ACListenerS40S0100000_2;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19458510xo extends C1DXN {
    public final DmtTextView A;
    public final View B;
    public final DuxTextView z;

    @Override // X.C1DXN
    public final void r2() {
        super.r2();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.qki);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3464));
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
                if (fixedRatioFrameLayout != null) {
                    fixedRatioFrameLayout.setFixRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                fixedRatioFrameLayout = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindCover() imageInfo: ");
            sb.append(imageInfo);
            sb.append(", fixedRatioFrameLayout: ");
            sb.append(fixedRatioFrameLayout);
            StringBuilderCache.release(sb);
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
            Drawable drawableLJIIJ = PostTabHolderHelper.LJIIJ(false);
            if (drawableLJIIJ != null) {
                drawableLJIIJ.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060198), PorterDuff.Mode.SRC_ATOP));
            }
            this.f4706m.setCompoundDrawablesWithIntrinsicBounds(drawableLJIIJ, (Drawable) null, (Drawable) null, (Drawable) null);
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
    public C19458510xo(View view, String eventLabel, InterfaceC1477705jg clickListener) {
        super(view, eventLabel, clickListener);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._14m_res_0x7f0ab691);
        this.A = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._12h_res_0x7f0ab63c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b9a);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fa0);
    }

    @Override // X.C1DXN
    public final void p2(Aweme aweme, int i, boolean z, String str, boolean z2, int i2) {
        Drawable drawable;
        Drawable drawableMutate;
        AwemeStatus status;
        DmtTextView dmtTextView;
        super.p2(aweme, i, z, str, z2, i2);
        FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.container);
        if (fixedRatioFrameLayout != null) {
            fixedRatioFrameLayout.setFixRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Lazy lazy = PostTabHolderHelper.LIZ;
        PostTabHolderHelper.LJIILL(aweme, this.z);
        if (aweme != null && (dmtTextView = this.A) != null) {
            dmtTextView.setText(C207520162h.LIZ(aweme.getCreateTime() * 1000, this.h));
        }
        if (this.f4706m.getVisibility() == 0 && ((aweme == null || (status = aweme.getStatus()) == null || !status.isInReviewing()) && (drawable = this.f4706m.getCompoundDrawables()[0]) != null && (drawableMutate = drawable.mutate()) != null)) {
            drawableMutate.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060198), PorterDuff.Mode.SRC_ATOP));
        }
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            viewGroup.setBackground(null);
        }
        if (!z2 && i2 == 0) {
            Drawable drawableLIZLLL = PostTabHolderHelper.LIZLLL(aweme, false);
            if ((aweme == null || aweme.getUserDigg() != 1) && drawableLIZLLL != null) {
                drawableLIZLLL.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h, R.color.__res_0x7f060198), PorterDuff.Mode.SRC_ATOP));
            }
            this.f4706m.setCompoundDrawablesWithIntrinsicBounds(drawableLIZLLL, (Drawable) null, (Drawable) null, (Drawable) null);
            TextView txtPlayCount = this.f4706m;
            Intrinsics.checkNotNullExpressionValue(txtPlayCount, "txtPlayCount");
            if (aweme != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(txtPlayCount, new ACListenerS14S0300000_13(aweme, txtPlayCount, this, 24));
            }
        }
    }
}
