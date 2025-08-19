package X;

import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048430dHS extends UIModule<C961800b1j, C1048280dHD> {
    public final C1048510dHa e;
    public DuxImageView f;
    public DuxTextView g;
    public View h;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    @Override // X.InterfaceC1038770d1s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void JU(X.InterfaceC374110Ees r12) {
        /*
            r11 = this;
            X.0b1j r12 = (X.C961800b1j) r12
            java.lang.String r0 = "s"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0dHa r0 = r11.e
            X.0dRv r0 = r0.LJ
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJIIJJI()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.commentFeedOuterComment
            if (r0 == 0) goto L62
            boolean r1 = X.C1042140d7J.LJIJ(r0)
            r0 = 1
            if (r1 != r0) goto L62
        L24:
            r2 = 2131850737(0x7f1175f1, float:1.9335045E38)
            java.lang.String r6 = "回复"
            if (r0 != 0) goto L40
            com.bytedance.dux.text.DuxTextView r1 = r11.g
            if (r1 == 0) goto L3f
            X.0dHa r0 = r11.e
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ
            if (r0 == 0) goto L3c
            java.lang.String r0 = r0.getString(r2)
            if (r0 == 0) goto L3c
            r6 = r0
        L3c:
            r1.setText(r6)
        L3f:
            return
        L40:
            com.bytedance.dux.text.DuxTextView r1 = r11.g
            if (r1 == 0) goto L3f
            X.0e2a r3 = X.C1077650e2a.LIZ
            long r4 = r12.LIZ
            X.0dHa r0 = r11.e
            androidx.fragment.app.FragmentActivity r0 = r0.LIZIZ
            if (r0 == 0) goto L55
            java.lang.String r0 = r0.getString(r2)
            if (r0 == 0) goto L55
            r6 = r0
        L55:
            r7 = 1
            r8 = 0
            r10 = 24
            r9 = r8
            java.lang.String r0 = X.C1077650e2a.LIZIZ(r3, r4, r6, r7, r8, r9, r10)
            r1.setText(r0)
            return
        L62:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1048430dHS.JU(X.0Ees):void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        View viewInflate = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bhd)).inflate();
        this.f = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b6j);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b6i);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b6k);
        DuxImageView duxImageView = this.f;
        if (duxImageView != null) {
            duxImageView.setImageDrawable(C1037620d01.LIZJ(R.drawable.__res_0x7f082dc4, R.color.ConstTextInverse, LJJ()));
        }
        View view = this.h;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS61S0100000_24(this, 59));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1048430dHS(C1048510dHa inputFragmentContext, C1048280dHD viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(inputFragmentContext, "inputFragmentContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = inputFragmentContext;
    }
}
