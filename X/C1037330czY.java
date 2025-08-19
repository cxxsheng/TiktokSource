package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037330czY extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public TextView e;
    public Comment f;
    public CommentBottomAreaLayout g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037330czY(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        this.f = s.LIZ;
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.g = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_t_res_0x7f0a1fe7);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v2v);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 375);
        CommentBottomAreaLayout commentBottomAreaLayout = this.g;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("reply", this.e, null, aLambdaS855S0100000_24, null);
        }
        C1065250dia.LIZIZ(Constants.LJIIZILJ, Constants.LJIILJJIL, this.e);
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setTextColor(CommentColorUtil.LIZ(LJJ(), R.color.__res_0x7f060198, CommentColorMode.MODE_LIGHT));
        }
        if (C1038510d1S.LIZJ()) {
            TextView textView3 = this.e;
            if (textView3 != null) {
                textView3.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            }
        } else if (C1038500d1R.LIZ() && (textView = this.e) != null) {
            textView.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 61));
        }
    }
}
