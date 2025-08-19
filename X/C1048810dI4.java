package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.InputBarContentViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dI4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048810dI4 extends BaseCmtInputModule<C961860b1p, InputBarContentViewModel> {

    /* renamed from: m, reason: collision with root package name */
    public boolean f2852m;
    public CommentMentionEditText n;
    public ViewGroup o;
    public ViewGroup p;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.n = (CommentMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_r);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fnr);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebv);
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        ConstraintLayout constraintLayout;
        int id;
        CommentMentionEditText commentMentionEditText;
        ConstraintLayout constraintLayout2;
        int id2;
        Fragment fragment;
        InterfaceC1048820dI5 interfaceC1048820dI5;
        int iIntValue;
        int id3;
        Fragment fragment2;
        InterfaceC1048820dI5 interfaceC1048820dI52;
        Integer numNh1;
        C961860b1p s = (C961860b1p) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.LIZ && this.e.f && (commentMentionEditText = this.n) != null) {
            commentMentionEditText.setPadding(commentMentionEditText.getPaddingLeft(), commentMentionEditText.getPaddingTop(), commentMentionEditText.getPaddingRight(), Constants.LJ);
            InterfaceC1048780dI1 interfaceC1048780dI1 = (InterfaceC1048780dI1) this.k.getValue();
            if (interfaceC1048780dI1 != null) {
                interfaceC1048780dI1.lB0();
            }
            ConstraintSet constraintSet = new ConstraintSet();
            View view = this.d;
            if (view != null) {
                constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ct1);
            } else {
                constraintLayout2 = null;
            }
            constraintSet.clone(constraintLayout2);
            CommentMentionEditText commentMentionEditText2 = this.n;
            if (commentMentionEditText2 != null) {
                id2 = commentMentionEditText2.getId();
            } else {
                id2 = 0;
            }
            InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL = LJJIIJZLJL();
            if (interfaceC1058160dX9LJJIIJZLJL != null && interfaceC1058160dX9LJJIIJZLJL.dg1()) {
                constraintSet.connect(id2, 4, R.id._4_4_res_0x7f0acafd, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet.connect(R.id._4rn_res_0x7f0ac76f, 6, R.id.v2x, 7);
            } else {
                InterfaceC1038780d1t interfaceC1038780d1t = (InterfaceC1038780d1t) this.h.getValue();
                if (interfaceC1038780d1t != null && interfaceC1038780d1t.Lu0()) {
                    constraintSet.connect(id2, 4, R.id._4_4_res_0x7f0acafd, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    constraintSet.connect(id2, 4, 0, 4, UnitUtils.dp2px(40.0d));
                }
            }
            constraintSet.connect(id2, 7, 0, 7);
            constraintSet.connect(id2, 6, 0, 6);
            constraintSet.applyTo(constraintLayout2);
            if (this.f2852m) {
                this.f2852m = false;
                if (this.p != null && this.o != null) {
                    C1048830dI6 c1048830dI6 = InterfaceC1048820dI5.m0;
                    C1055690dTA c1055690dTA = this.e;
                    c1048830dI6.getClass();
                    if (c1055690dTA != null && (fragment = c1055690dTA.e) != null && (interfaceC1048820dI5 = (InterfaceC1048820dI5) C1056400dUJ.LIZ(InterfaceC1048820dI5.class, fragment)) != null && interfaceC1048820dI5.Nh1() != null) {
                        ConstraintSet constraintSet2 = new ConstraintSet();
                        C1055690dTA c1055690dTA2 = this.e;
                        if (c1055690dTA2 != null && (fragment2 = c1055690dTA2.e) != null && (interfaceC1048820dI52 = (InterfaceC1048820dI5) C1056400dUJ.LIZ(InterfaceC1048820dI5.class, fragment2)) != null && (numNh1 = interfaceC1048820dI52.Nh1()) != null) {
                            iIntValue = numNh1.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        constraintSet2.clone((ConstraintLayout) this.p);
                        constraintSet2.connect(iIntValue, 3, 0, 3);
                        ViewGroup viewGroup = this.o;
                        if (viewGroup != null) {
                            id3 = viewGroup.getId();
                        } else {
                            id3 = 0;
                        }
                        constraintSet2.connect(iIntValue, 6, id3, 6);
                        constraintSet2.connect(iIntValue, 7, 0, 7);
                        constraintSet2.applyTo((ConstraintLayout) this.p);
                    }
                }
            }
        }
        if (s.LIZIZ && this.e.f) {
            ConstraintSet constraintSet3 = new ConstraintSet();
            View view2 = this.d;
            if (view2 != null) {
                constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ct1);
            } else {
                constraintLayout = null;
            }
            constraintSet3.clone(constraintLayout);
            CommentMentionEditText commentMentionEditText3 = this.n;
            if (commentMentionEditText3 != null) {
                id = commentMentionEditText3.getId();
            } else {
                id = 0;
            }
            InterfaceC1058160dX9 interfaceC1058160dX9LJJIIJZLJL2 = LJJIIJZLJL();
            if (interfaceC1058160dX9LJJIIJZLJL2 != null && interfaceC1058160dX9LJJIIJZLJL2.dg1()) {
                constraintSet3.connect(id, 4, R.id._4_4_res_0x7f0acafd, 3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                constraintSet3.connect(R.id._4rn_res_0x7f0ac76f, 6, R.id.v2x, 7);
            } else {
                constraintSet3.connect(id, 4, 0, 4, UnitUtils.dp2px(40.0d));
            }
            constraintSet3.applyTo(constraintLayout);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1048810dI4(C1055690dTA inputContext, InputBarContentViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f2852m = true;
    }
}
