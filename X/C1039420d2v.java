package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaPriority;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039420d2v extends UIModule<C1035300cwH, C1038350d1C<C1035300cwH>> {
    public CommentBottomAreaLayout e;
    public TextView f;
    public Comment g;
    public String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039420d2v(C1038350d1C<C1035300cwH> viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f A[PHI: r1
      0x008f: PHI (r1v5 java.lang.String) = (r1v1 java.lang.String), (r1v6 java.lang.String) binds: [B:21:0x0054, B:26:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1038770d1s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void JU(X.InterfaceC374110Ees r8) {
        /*
            r7 = this;
            X.0cwH r8 = (X.C1035300cwH) r8
            java.lang.String r0 = "s"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r8.LIZ
            r7.g = r0
            java.lang.String r1 = r7.h
            r4 = 0
            if (r0 == 0) goto Ld2
            java.lang.String r0 = r0.getCid()
        L14:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 != 0) goto L2c
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.g
            if (r0 == 0) goto Lcf
            java.lang.String r0 = r0.getCid()
        L23:
            r7.h = r0
            com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout r0 = r7.e
            if (r0 == 0) goto L2c
            r0.setKeepLayout(r5)
        L2c:
            X.0dFP r2 = X.C1047160dFP.LIZ
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.g
            boolean r0 = r2.isDuringPosting(r0)
            r6 = 2131100039(0x7f060187, float:1.7812448E38)
            java.lang.String r1 = ""
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.g
            boolean r0 = X.C1047160dFP.LJI(r0)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.comment.model.Comment r3 = r7.g
            android.content.Context r2 = r7.LJJ()
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L50
            r4 = r2
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
        L50:
            X.0b62 r2 = X.C1047160dFP.LIZIZ(r4, r3)
            if (r2 == 0) goto L8f
            java.lang.String r0 = r2.LIZJ
            if (r0 == 0) goto L5b
            r1 = r0
        L5b:
            java.lang.Integer r0 = r2.LIZIZ
            if (r0 == 0) goto L8f
            int r0 = r0.intValue()
        L63:
            r3 = 0
        L64:
            android.widget.TextView r2 = r7.f
            if (r2 == 0) goto L6b
            r2.setTextColor(r0)
        L6b:
            android.widget.TextView r0 = r7.f
            if (r0 == 0) goto L72
            r0.setText(r1)
        L72:
            android.widget.TextView r0 = r7.f
            if (r0 == 0) goto L79
            r0.setVisibility(r3)
        L79:
            com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout r0 = r7.e
            if (r0 == 0) goto L80
            r0.setKeepLayout(r5)
        L80:
            android.widget.TextView r0 = r7.f
            if (r0 == 0) goto L87
            r0.setClickable(r5)
        L87:
            com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout r0 = r7.e
            if (r0 == 0) goto L8e
            r0.setVisibility(r5)
        L8e:
            return
        L8f:
            android.content.Context r0 = r7.LJJ()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r6)
            goto L63
        L98:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.g
            boolean r0 = r2.isDuringPosting(r0)
            if (r0 == 0) goto Lab
            android.content.Context r0 = r7.LJJ()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r6)
            r3 = 8
            goto L64
        Lab:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.g
            android.content.Context r4 = r7.LJJ()
            if (r0 == 0) goto Lcc
            long r2 = r0.getCreateTime()
        Lb7:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            java.lang.String r1 = X.C207520162h.LIZ(r2, r4)
            java.lang.String r0 = "formatCommentCreateTimeDesc(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.content.Context r0 = r7.LJJ()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r6)
            goto L63
        Lcc:
            r2 = 0
            goto Lb7
        Lcf:
            r0 = r4
            goto L23
        Ld2:
            r0 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1039420d2v.JU(X.0Ees):void");
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.e = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_t_res_0x7f0a1fe7);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.edv);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C777090UTo(CommentBottomAreaPriority.TIME_SHRINK.getValue(), new ALambdaS855S0100000_24(this, 377)));
        arrayList.add(new C777090UTo(CommentBottomAreaPriority.TIME_GONE.getValue(), new ALambdaS855S0100000_24(this, 376)));
        CommentBottomAreaLayout commentBottomAreaLayout = this.e;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("time", this.f, arrayList, null, null);
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), textView.getPaddingBottom());
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJ(), R.color.__res_0x7f060187));
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJJ(), R.color.__res_0x7f060187));
        }
    }
}
