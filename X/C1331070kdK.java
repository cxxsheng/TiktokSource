package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.ab.DetailBaseOptChangeShootButtonIcon;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331070kdK implements InterfaceC1330780kcr {
    public final Context LIZ;
    public final String LIZIZ;
    public DmtTextView LIZJ;
    public DmtTextView LIZLLL;
    public View LJ;
    public CheckableImageView LJFF;
    public ViewGroup LJI;
    public View LJII;
    public View LJIIIIZZ;
    public SmartImageView LJIIIZ;
    public View LJIIJ;

    public /* synthetic */ C1331070kdK(Context context) {
        this(context, "");
    }

    @Override // X.InterfaceC1330780kcr
    public final C1333890khs LIZJ(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        return new C1333890khs(viewGroup, Boolean.FALSE);
    }

    public final void LJFF(int i) {
        ImageView imageView;
        View view = this.LJIIIIZZ;
        if (view != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nfb)) != null) {
            imageView.setImageResource(i);
        }
    }

    public final void LJI(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        DmtTextView dmtTextView = this.LIZJ;
        if (dmtTextView != null && text.length() != 0) {
            dmtTextView.setText(text);
        }
    }

    public C1331070kdK(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = context;
        this.LIZIZ = text;
    }

    @Override // X.InterfaceC1330780kcr
    public final void LIZIZ(RelativeLayout rootView, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d0b0e, rootView, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.LIZJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpt);
            this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pfa);
            this.LJI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pfe);
            this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bq9);
            this.LJFF = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0m9_res_0x7f0aad79);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1yn_res_0x7f0ab5a2);
            this.LIZLLL = dmtTextView;
            IMExtKt.setLeftMargin(dmtTextView, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 2.0f));
            this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yy3);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nfb)).setImageResource(((Number) DetailBaseOptChangeShootButtonIcon.LIZ.getValue()).intValue());
            if (this.LIZIZ.length() > 0) {
                DmtTextView dmtTextView2 = this.LIZJ;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(this.LIZIZ);
                }
                DmtTextView dmtTextView3 = this.LIZJ;
                if (dmtTextView3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZIZ);
                    sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext().getString(R.string.__res_0x7f1123b3));
                    dmtTextView3.setContentDescription(StringBuilderCache.release(sb));
                }
            }
            this.LJIIIZ = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ef9);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, C08SH.LIZ(58));
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        layoutParams.bottomMargin = C08SH.LIZ(20);
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        rootView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
    }
}
