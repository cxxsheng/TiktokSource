package X;

import Y.ACListenerS14S0300000_13;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.picker.LOCATION;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838560xpr extends ContentViewHolder {
    public final ViewGroup u;
    public final ImageView v;
    public final DuxTextView w;
    public final Space x;

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder
    public final void i2() {
        InterfaceC1838030xp0 interfaceC1838030xp0LIZIZ;
        C1838550xpq c1838550xpqLIZ;
        super.i2();
        InterfaceC1838040xp1 interfaceC1838040xp1 = this.c;
        if (interfaceC1838040xp1 != null && (interfaceC1838030xp0LIZIZ = interfaceC1838040xp1.LIZIZ()) != null && (c1838550xpqLIZ = interfaceC1838030xp0LIZIZ.LIZ()) != null) {
            this.u.setMinimumWidth(c1838550xpqLIZ.LJIILIIL);
            if (c1838550xpqLIZ.LJIILJJIL) {
                ViewGroup buttonContainer = this.u;
                Intrinsics.checkNotNullExpressionValue(buttonContainer, "buttonContainer");
                LayoutParamsExtKt.setLayoutMarginRight(buttonContainer, c1838550xpqLIZ.LIZJ);
            } else {
                ViewGroup buttonContainer2 = this.u;
                Intrinsics.checkNotNullExpressionValue(buttonContainer2, "buttonContainer");
                LayoutParamsExtKt.setLayoutMarginRight(buttonContainer2, 0);
            }
            C0ZN5.LIZ(this.x, Integer.valueOf(c1838550xpqLIZ.LIZLLL), Integer.valueOf(c1838550xpqLIZ.LIZLLL));
            if (c1838550xpqLIZ.LJ == LOCATION.TOP) {
                ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = -1;
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = c1838550xpqLIZ.LIZIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.x, layoutParams2);
                ViewGroup.LayoutParams layoutParams3 = this.u.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.topToTop = this.x.getId();
                layoutParams4.bottomToBottom = this.x.getId();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2(X.C1842120xvb r5) {
        /*
            r4 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0MR9 r1 = r4.a
            boolean r0 = r1 instanceof X.AbstractC549530La8
            if (r0 == 0) goto L94
            X.0La8 r1 = (X.AbstractC549530La8) r1
            java.util.Map r1 = r1.LJIIL()
            java.lang.String r0 = r5.LJI
            java.lang.Object r2 = r1.get(r0)
            X.0xpt r2 = (X.C1838580xpt) r2
            if (r2 == 0) goto Lb9
            android.graphics.drawable.Drawable r3 = r2.LJFF
            if (r3 == 0) goto Lb9
            android.widget.ImageView r1 = r4.v
            r0 = 0
            r1.setVisibility(r0)
            android.widget.ImageView r0 = r4.v
            r0.setImageDrawable(r3)
        L2a:
            com.bytedance.dux.text.DuxTextView r3 = r4.w
            android.view.View r0 = r4.itemView
            android.content.Context r1 = r0.getContext()
            if (r2 == 0) goto Lb5
            kotlin.jvm.functions.Function1<X.0xvb, X.0ADM> r0 = r2.LJI
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r0.invoke(r5)
            X.0ADM r0 = (X.C0ADM) r0
            if (r0 == 0) goto Lac
            java.lang.Integer r0 = r0.LIZIZ
            if (r0 == 0) goto Lac
            int r0 = r0.intValue()
        L48:
            android.content.res.ColorStateList r0 = androidx.core.content.ContextCompat.getColorStateList(r1, r0)
            r3.setTextColor(r0)
            com.bytedance.dux.text.DuxTextView r1 = r4.w
            r3 = 1
            if (r2 == 0) goto Laa
            boolean r0 = r2.LJ
        L56:
            r1.setEnabled(r0)
            com.bytedance.dux.text.DuxTextView r1 = r4.w
            if (r2 == 0) goto La7
            kotlin.jvm.functions.Function1<X.0xvb, X.0ADM> r0 = r2.LJI
            if (r0 == 0) goto La2
            java.lang.Object r0 = r0.invoke(r5)
            X.0ADM r0 = (X.C0ADM) r0
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto La2
        L6d:
            r1.setText(r0)
            android.view.ViewGroup r1 = r4.u
            if (r2 == 0) goto L9e
            kotlin.jvm.functions.Function1<X.0xvb, X.0ADM> r0 = r2.LJI
            if (r0 == 0) goto L95
            java.lang.Object r0 = r0.invoke(r5)
            X.0ADM r0 = (X.C0ADM) r0
            if (r0 == 0) goto L95
            java.lang.Integer r0 = r0.LIZJ
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
        L88:
            r1.setBackgroundResource(r0)
            android.view.ViewGroup r0 = r4.u
            if (r2 == 0) goto L91
            boolean r3 = r2.LJ
        L91:
            r0.setEnabled(r3)
        L94:
            return
        L95:
            java.lang.Integer r0 = r2.LIZLLL
            if (r0 == 0) goto L9e
            int r0 = r0.intValue()
            goto L88
        L9e:
            r0 = 2131244415(0x7f08357f, float:1.8105278E38)
            goto L88
        La2:
            java.lang.String r0 = r2.LIZIZ
            if (r0 == 0) goto La7
            goto L6d
        La7:
            java.lang.String r0 = ""
            goto L6d
        Laa:
            r0 = 1
            goto L56
        Lac:
            java.lang.Integer r0 = r2.LIZJ
            if (r0 == 0) goto Lb5
            int r0 = r0.intValue()
            goto L48
        Lb5:
            r0 = 2131103628(0x7f060f8c, float:1.7819728E38)
            goto L48
        Lb9:
            android.widget.ImageView r1 = r4.v
            r0 = 8
            r1.setVisibility(r0)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1838560xpr.q2(X.0xvb):void");
    }

    @Override // com.ss.android.ugc.aweme.im.picker.rips.list.content.viewholder.ContentViewHolder
    public final void j2(int i, C1842120xvb model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.j2(i, model);
        q2(model);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1838560xpr(View itemView, AbstractC549530La8 cellRender, C1841180xu5 params, InterfaceC1838040xp1 interfaceC1838040xp1) {
        super(itemView, cellRender, params, interfaceC1838040xp1);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cellRender, "cellRender");
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup buttonContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bpb);
        this.u = buttonContainer;
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cun);
        this.w = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bqb);
        this.x = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bf7);
        Intrinsics.checkNotNullExpressionValue(buttonContainer, "buttonContainer");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buttonContainer, new ACListenerS14S0300000_13(this, buttonContainer, cellRender, 11));
    }
}
