package X;

import Y.ACListenerS61S0100000_24;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037430czi extends AbstractC1038640d1f<C1037420czh, C1037460czl> implements InterfaceC1037480czn {
    public final C1047690dGG g;
    public ViewGroup h;
    public View i;
    public TextView j;
    public final boolean k;
    public final boolean l;

    @Override // X.AbstractC1038640d1f, com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final boolean LJJIFFI() {
        return this.l;
    }

    @Override // X.AbstractC1038640d1f
    public final boolean LJJIIJ() {
        return this.k;
    }

    @Override // X.InterfaceC1037480czn
    public final void xL() {
        View view;
        if (LJJIIJ() && !this.e && (view = this.d) != null) {
            this.e = true;
            LJJIIJZLJL(view);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // X.AbstractC1038640d1f, X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        Integer num;
        C1037420czh s = (C1037420czh) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        C1063160dfD<Integer> c1063160dfD = s.LIZ;
        if (c1063160dfD != null && (num = c1063160dfD.LIZ) != null) {
            int iIntValue = num.intValue();
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                viewGroup.setVisibility(iIntValue);
            }
        }
    }

    @Override // X.AbstractC1038640d1f
    public final void LJJIIJZLJL(View rootView) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        int i2;
        Resources resources;
        Integer numValueOf;
        int i3;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.h41);
        CommentColorMode commentColorMode = this.g.g;
        if (C1041280d5v.LJFF(commentColorMode)) {
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g.b, R.color.__res_0x7f060117));
            }
        } else if (C1041280d5v.LIZLLL(commentColorMode) && (viewGroup = this.h) != null) {
            viewGroup.setBackground(ContextCompat.getDrawable(this.g.b, R.drawable.__res_0x7f0807e4));
        }
        ViewGroup viewGroup3 = this.h;
        TextView textView = null;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.h43);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup4 = this.h;
        if (viewGroup4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.h44);
        }
        this.j = textView;
        if (textView != null) {
            if (CommentXiguaToFeedExperiment.LIZ(this.g.f)) {
                i3 = R.string.__res_0x7f110ab8;
            } else {
                i3 = R.string.__res_0x7f110ab7;
            }
            textView.setText(i3);
        }
        CommentColorMode commentColorMode2 = this.g.g;
        if (C1041280d5v.LJFF(commentColorMode2)) {
            i = R.color.__res_0x7f060187;
            i2 = R.color.__res_0x7f060040;
        } else if (C1041280d5v.LIZLLL(commentColorMode2)) {
            i = R.color.__res_0x7f060098;
            i2 = R.color.__res_0x7f060091;
        } else {
            i = R.color.TextReverse3;
            i2 = R.color.BGInputReverse;
        }
        TextView textView2 = this.j;
        if (textView2 != null && (resources = textView2.getResources()) != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i))) != null) {
            int iIntValue = numValueOf.intValue();
            TextView textView3 = this.j;
            if (textView3 != null) {
                textView3.setTextColor(iIntValue);
            }
        }
        View view = this.i;
        if (view != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
            c1317904z0LIZ.LIZ(i2);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(50.0d));
            c1317904z0LIZ.LIZJ();
        }
        ViewGroup viewGroup5 = this.h;
        if (viewGroup5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup5, new ACListenerS61S0100000_24(this, 45));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037430czi(C1047690dGG cmtContext, C1037460czl viewModel) {
        Fragment fragment;
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.g = cmtContext;
        boolean z = C1037450czk.LIZ;
        if (!z && (fragment = cmtContext.e) != null) {
            C1056400dUJ.LIZLLL(InterfaceC1037480czn.class, this, fragment);
        }
        this.k = !z;
        this.l = z;
    }
}
