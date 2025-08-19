package X;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1063770dgC extends AbstractC1063780dgD {
    public ViewGroup q;

    @Override // X.AbstractC1063780dgD
    public void LJJIJ() {
        super.LJJIJ();
        LJJIJIIJI();
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            commentMentionEditText.setOnClipPasteListener(new InterfaceC1064020dgb() { // from class: X.0dgX
            });
        }
        C1049320dIt.LIZIZ(this.f2883m, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.e.b.getResources(), R.color.__res_0x7f0601f4));
        ViewGroup viewGroup = null;
        C846490X2m.LIZIZ(this.f2883m, CommentColorMode.MODE_LIGHT, null);
        View view = this.d;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ct1);
        }
        this.q = viewGroup;
        CommentMentionEditText commentMentionEditText2 = this.f2883m;
        if (commentMentionEditText2 != null) {
            commentMentionEditText2.setGravity(8388611);
        }
        ViewGroup viewGroup2 = this.q;
        if (viewGroup2 != null) {
            C1055690dTA c1055690dTA = this.e;
            viewGroup2.setBackground(CommentColorUtil.tintDrawable(c1055690dTA.b, R.drawable.__res_0x7f080898, R.color.__res_0x7f060116, c1055690dTA.g));
        }
        CommentMentionEditText commentMentionEditText3 = this.f2883m;
        if (commentMentionEditText3 != null) {
            C1055690dTA c1055690dTA2 = this.e;
            commentMentionEditText3.setHintTextColor(CommentColorUtil.LIZ(c1055690dTA2.b, R.color.__res_0x7f060198, c1055690dTA2.g));
        }
        CommentMentionEditText commentMentionEditText4 = this.f2883m;
        if (commentMentionEditText4 != null) {
            C1055690dTA c1055690dTA3 = this.e;
            commentMentionEditText4.setTextColor(CommentColorUtil.LIZ(c1055690dTA3.b, R.color.TextPrimary, c1055690dTA3.g));
        }
    }

    public void LJJIJIIJI() {
        boolean z;
        Editable text;
        ViewGroup viewGroup = this.n;
        if (viewGroup instanceof LinearLayout) {
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.LinearLayout");
            ((LinearLayout) viewGroup).setGravity(48);
        }
        CommentMentionEditText commentMentionEditText = this.f2883m;
        if (commentMentionEditText != null) {
            commentMentionEditText.setEllipsize(TextUtils.TruncateAt.END);
        }
        CommentMentionEditText commentMentionEditText2 = this.f2883m;
        if (commentMentionEditText2 != null) {
            commentMentionEditText2.setVerticalFadingEdgeEnabled(true);
        }
        ViewGroup viewGroup2 = this.n;
        if (viewGroup2 != null) {
            CommentMentionEditText commentMentionEditText3 = this.f2883m;
            if (commentMentionEditText3 != null && (text = commentMentionEditText3.getText()) != null && text.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            C1049320dIt.LIZJ(viewGroup2, true ^ z);
        }
        ViewGroup viewGroup3 = this.n;
        if (viewGroup3 != null) {
            viewGroup3.setPadding(viewGroup3.getPaddingLeft(), viewGroup3.getPaddingTop(), viewGroup3.getPaddingRight(), 0);
        }
        CommentMentionEditText commentMentionEditText4 = this.f2883m;
        if (commentMentionEditText4 != null) {
            commentMentionEditText4.setPadding(DuxUnitExtensionKt.dp2px(12), DuxUnitExtensionKt.dp2px(10), DuxUnitExtensionKt.dp2px(6), 0);
        }
        CommentMentionEditText commentMentionEditText5 = this.f2883m;
        if (commentMentionEditText5 != null) {
            C1044620dBJ.LJJJJZI(commentMentionEditText5, null, null, null, null, null, Integer.valueOf(C1063940dgT.f2884m));
        }
        CommentMentionEditText commentMentionEditText6 = this.f2883m;
        if (commentMentionEditText6 != null) {
            commentMentionEditText6.setLineSpacing(0.0f, 1.0f);
        }
        CommentMentionEditText commentMentionEditText7 = this.f2883m;
        if (commentMentionEditText7 != null) {
            commentMentionEditText7.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    @Override // X.AbstractC1063780dgD, android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void afterTextChanged(android.text.Editable r5) {
        /*
            r4 = this;
            super.afterTextChanged(r5)
            r3 = 1
            r1 = 0
            if (r5 == 0) goto L84
            int r0 = r5.length()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            boolean r0 = X.C1066560dkh.LIZ(r2, r0)
            if (r0 != r3) goto L24
            X.0dTA r0 = r4.e
            X.0dJD r0 = r0.B
            if (r0 == 0) goto L22
            r0.Gd(r5)
        L22:
            if (r5 == 0) goto L84
        L24:
            int r0 = r5.length()
            if (r0 == 0) goto L84
            r0 = 0
        L2b:
            r2 = 0
            if (r0 == 0) goto L54
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r2 = r4.a
            boolean r0 = r2 instanceof X.C1060220daT
            if (r0 == 0) goto L53
            r0 = r2
            X.0daT r0 = (X.C1060220daT) r0
            if (r0 == 0) goto L53
            boolean r0 = r0.n
            if (r0 == 0) goto L53
            boolean r0 = r2 instanceof X.C1060220daT
            if (r0 == 0) goto L48
            r0 = r2
            X.0daT r0 = (X.C1060220daT) r0
            if (r0 == 0) goto L48
            r0.n = r1
        L48:
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r1 = r4.f2883m
            if (r1 == 0) goto L53
            com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel r2 = (com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel) r2
            java.lang.CharSequence r0 = r2.l
            r1.setHint(r0)
        L53:
            return
        L54:
            VM extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<S> r1 = r4.a
            boolean r0 = r1 instanceof X.C1060220daT
            if (r0 == 0) goto L63
            r0 = r1
            X.0daT r0 = (X.C1060220daT) r0
            if (r0 == 0) goto L63
            boolean r0 = r0.n
            if (r0 != 0) goto L53
        L63:
            boolean r0 = r1 instanceof X.C1060220daT
            if (r0 == 0) goto L6e
            r0 = r1
            X.0daT r0 = (X.C1060220daT) r0
            if (r0 == 0) goto L6e
            r0.n = r3
        L6e:
            com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel r1 = (com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel) r1
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r0 = r4.f2883m
            if (r0 == 0) goto L78
            java.lang.CharSequence r2 = r0.getHint()
        L78:
            r1.l = r2
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r1 = r4.f2883m
            if (r1 == 0) goto L53
            java.lang.String r0 = ""
            r1.setHint(r0)
            return
        L84:
            r0 = 1
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1063770dgC.afterTextChanged(android.text.Editable):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1063770dgC(C1055690dTA inputContext, BaseInputBarEditViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = LJJIIJ();
        if (interfaceC1058400dXXLJJIIJ != null) {
            interfaceC1058400dXXLJJIIJ.beforeTextChanged(charSequence, i, i2, i3);
        }
    }
}
