package X;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentAudioProductionExp;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.InputBarContentViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.BaseInputBarEditViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.EditChangeType;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.edit.PortraitInputBarEditViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.wordcount.InputWordCountViewModel;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.im.group.api.exp.IMComment2GroupEnableExp;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053500dPd extends AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1053480dPb(this.LJ);
    }

    @Override // X.AbstractC1038750d1q
    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
        ArrayList arrayList = new ArrayList();
        final C1055690dTA c1055690dTA = this.LJ;
        arrayList.add(new AbstractC1038750d1q<C961860b1p, InputBarContentViewModel>(c1055690dTA) { // from class: X.0dI8
            public final C1055690dTA LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new InputBarContentViewModel(this.LJ, new C961860b1p(false, 0, 7));
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ArrayList arrayList2 = new ArrayList();
                final C1055690dTA c1055690dTA2 = this.LJ;
                if (c1055690dTA2.f) {
                    arrayList2.add(new AbstractC1038750d1q<C1063740dg9, BaseInputBarEditViewModel>(c1055690dTA2) { // from class: X.0dg7
                        public final C1055690dTA LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            return new BaseInputBarEditViewModel(this.LJ, new C1063740dg9(null, null, null, null, false, null, null, 0, 254)) { // from class: X.0daX
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(inputContext, initialState);
                                    Intrinsics.checkNotNullParameter(inputContext, "inputContext");
                                    Intrinsics.checkNotNullParameter(initialState, "initialState");
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1055690dTA2, "inputContext");
                            this.LJ = c1055690dTA2;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            final BaseInputBarEditViewModel viewModel = (BaseInputBarEditViewModel) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            final C1055690dTA c1055690dTA3 = this.LJ;
                            return new AbstractC1063780dgD(c1055690dTA3, viewModel) { // from class: X.0dgB
                                @Override // X.AbstractC1063780dgD, android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    InterfaceC1049520dJD interfaceC1049520dJD;
                                    super.afterTextChanged(editable);
                                    if (editable != null && C1066560dkh.LIZ(Integer.valueOf(editable.length()), 0) && (interfaceC1049520dJD = this.e.B) != null) {
                                        interfaceC1049520dJD.Gd(editable);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
                                public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                    CommentMentionEditText commentMentionEditText;
                                    CommentMentionEditText commentMentionEditText2;
                                    EditChangeType editChangeType;
                                    Editable editableText;
                                    CommentMentionEditText commentMentionEditText3;
                                    Editable editableText2;
                                    CommentMentionEditText commentMentionEditText4;
                                    C1063740dg9 s = (C1063740dg9) interfaceC374110Ees;
                                    Intrinsics.checkNotNullParameter(s, "s");
                                    CharSequence charSequence = s.LIZ;
                                    if (charSequence != null && (commentMentionEditText4 = this.f2883m) != null) {
                                        commentMentionEditText4.setHint(charSequence);
                                    }
                                    C1063820dgH c1063820dgH = s.LIZIZ;
                                    if (c1063820dgH != null && (editChangeType = c1063820dgH.LIZ) != null) {
                                        int i = C1063870dgM.LIZ[editChangeType.ordinal()];
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i == 3 && (commentMentionEditText3 = this.f2883m) != null && (editableText2 = commentMentionEditText3.getEditableText()) != null) {
                                                    C1063820dgH c1063820dgH2 = s.LIZIZ;
                                                    editableText2.insert(c1063820dgH2.LIZIZ, c1063820dgH2.LIZLLL);
                                                }
                                            } else {
                                                CommentMentionEditText commentMentionEditText5 = this.f2883m;
                                                if (commentMentionEditText5 != null && (editableText = commentMentionEditText5.getEditableText()) != null) {
                                                    C1063820dgH c1063820dgH3 = s.LIZIZ;
                                                    editableText.replace(c1063820dgH3.LIZIZ, c1063820dgH3.LIZJ, c1063820dgH3.LIZLLL);
                                                }
                                            }
                                        } else {
                                            CommentMentionEditText commentMentionEditText6 = this.f2883m;
                                            if (commentMentionEditText6 != null) {
                                                commentMentionEditText6.setText(s.LIZIZ.LIZLLL);
                                            }
                                        }
                                    }
                                    C1063750dgA c1063750dgA = s.LIZJ;
                                    if (c1063750dgA != null && c1063750dgA.LIZ && (commentMentionEditText2 = this.f2883m) != null) {
                                        commentMentionEditText2.setTextExtraList(c1063750dgA.LIZIZ);
                                    }
                                    if (s.LJ && (commentMentionEditText = this.f2883m) != null) {
                                        C1049320dIt.LIZIZ(this.f2883m, commentMentionEditText.getMentionTextColor());
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c1055690dTA3, viewModel);
                                    Intrinsics.checkNotNullParameter(c1055690dTA3, "inputContext");
                                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                }

                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                                    InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = LJJIIJ();
                                    if (interfaceC1058400dXXLJJIIJ != null) {
                                        interfaceC1058400dXXLJJIIJ.beforeTextChanged(charSequence, i, i2, i3);
                                    }
                                }
                            };
                        }
                    });
                    final C1055690dTA c1055690dTA3 = this.LJ;
                    arrayList2.add(new AbstractC1038750d1q<C1060540daz, InputWordCountViewModel>(c1055690dTA3) { // from class: X.0dax
                        public final C1055690dTA LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            return new InputWordCountViewModel(this.LJ, new C1060540daz(null, 8));
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1055690dTA3, "inputContext");
                            this.LJ = c1055690dTA3;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            InputWordCountViewModel viewModel = (InputWordCountViewModel) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1060530day(this.LJ, viewModel);
                        }
                    });
                    arrayList2.add(new C1060380daj(this.LJ));
                    return arrayList2;
                }
                arrayList2.add(new AbstractC1038750d1q<C1063740dg9, BaseInputBarEditViewModel>(c1055690dTA2) { // from class: X.0dg8
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new PortraitInputBarEditViewModel(this.LJ, new C1063740dg9(null, null, null, null, false, null, null, 0, 254));
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA2, "inputContext");
                        this.LJ = c1055690dTA2;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        final BaseInputBarEditViewModel viewModel = (BaseInputBarEditViewModel) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        final C1055690dTA c1055690dTA4 = this.LJ;
                        return new AbstractC1063770dgC(c1055690dTA4, viewModel) { // from class: X.0dgF
                            public final int r;

                            @Override // X.AbstractC1063770dgC, X.AbstractC1063780dgD
                            public final void LJJIJ() {
                                ConstraintHelper constraintHelper;
                                super.LJJIJ();
                                View view = this.d;
                                if (view != null && (constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jyb)) != null) {
                                    constraintHelper.setReferencedIds(new int[]{R.id._4rn_res_0x7f0ac76f, R.id.u51, R.id.jn7, R.id._4q__res_0x7f0ac760, R.id.hrk, R.id._4rt_res_0x7f0ac775});
                                }
                                LJJIJIIJI();
                                CommentMentionEditText commentMentionEditText = this.f2883m;
                                if (commentMentionEditText != null) {
                                    commentMentionEditText.setMinLines(2);
                                }
                            }

                            @Override // X.AbstractC1063770dgC
                            public final void LJJIJIIJI() {
                                ViewGroup.LayoutParams layoutParams;
                                super.LJJIJIIJI();
                                CommentMentionEditText commentMentionEditText = this.f2883m;
                                if (commentMentionEditText != null) {
                                    Editable text = commentMentionEditText.getText();
                                    int i = 1;
                                    if (text != null && text.length() != 0) {
                                        i = this.e.f2865t ? UserPublishActiveness.INVALID_VALUE : this.r;
                                    }
                                    commentMentionEditText.setMaxLines(i);
                                }
                                CommentMentionEditText commentMentionEditText2 = this.f2883m;
                                if (commentMentionEditText2 != null) {
                                    commentMentionEditText2.setMinHeight(UnitUtils.dp2px(36.0d));
                                }
                                CommentMentionEditText commentMentionEditText3 = this.f2883m;
                                if (commentMentionEditText3 != null && (layoutParams = commentMentionEditText3.getLayoutParams()) != null) {
                                    layoutParams.height = -2;
                                }
                                CommentMentionEditText commentMentionEditText4 = this.f2883m;
                                if (commentMentionEditText4 != null) {
                                    commentMentionEditText4.requestLayout();
                                }
                            }

                            @Override // X.AbstractC1063770dgC, X.AbstractC1063780dgD, android.text.TextWatcher
                            public final void afterTextChanged(Editable editable) {
                                TextUtils.TruncateAt truncateAt;
                                int i;
                                super.afterTextChanged(editable);
                                CommentMentionEditText commentMentionEditText = this.f2883m;
                                if (commentMentionEditText != null) {
                                    if (editable != null && editable.length() != 0) {
                                        if (this.e.f2865t) {
                                            i = UserPublishActiveness.INVALID_VALUE;
                                        } else {
                                            i = this.r;
                                        }
                                    } else {
                                        i = 1;
                                    }
                                    commentMentionEditText.setMaxLines(i);
                                }
                                CommentMentionEditText commentMentionEditText2 = this.f2883m;
                                if (commentMentionEditText2 != null) {
                                    if (editable != null && editable.length() != 0) {
                                        truncateAt = null;
                                    } else {
                                        truncateAt = TextUtils.TruncateAt.END;
                                    }
                                    commentMentionEditText2.setEllipsize(truncateAt);
                                }
                                C1060470das c1060470das = InterfaceC1060480dat.i0;
                                C1055690dTA c1055690dTA5 = this.e;
                                c1060470das.getClass();
                                InterfaceC1060480dat interfaceC1060480datLIZ = C1060470das.LIZ(c1055690dTA5);
                                if (interfaceC1060480datLIZ != null) {
                                    interfaceC1060480datLIZ.Vu(true);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
                            public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                CommentMentionEditText commentMentionEditText;
                                CommentMentionEditText commentMentionEditText2;
                                CommentMentionEditText commentMentionEditText3;
                                EditChangeType editChangeType;
                                Editable editableText;
                                CommentMentionEditText commentMentionEditText4;
                                Editable editableText2;
                                CommentMentionEditText commentMentionEditText5;
                                C1063740dg9 s = (C1063740dg9) interfaceC374110Ees;
                                Intrinsics.checkNotNullParameter(s, "s");
                                CharSequence charSequence = s.LIZ;
                                if (charSequence != null && (commentMentionEditText5 = this.f2883m) != null) {
                                    commentMentionEditText5.setHint(charSequence);
                                }
                                C1063820dgH c1063820dgH = s.LIZIZ;
                                if (c1063820dgH != null && (editChangeType = c1063820dgH.LIZ) != null) {
                                    int i = C1063890dgO.LIZ[editChangeType.ordinal()];
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i == 3 && (commentMentionEditText4 = this.f2883m) != null && (editableText2 = commentMentionEditText4.getEditableText()) != null) {
                                                C1063820dgH c1063820dgH2 = s.LIZIZ;
                                                editableText2.insert(c1063820dgH2.LIZIZ, c1063820dgH2.LIZLLL);
                                            }
                                        } else {
                                            CommentMentionEditText commentMentionEditText6 = this.f2883m;
                                            if (commentMentionEditText6 != null && (editableText = commentMentionEditText6.getEditableText()) != null) {
                                                C1063820dgH c1063820dgH3 = s.LIZIZ;
                                                editableText.replace(c1063820dgH3.LIZIZ, c1063820dgH3.LIZJ, c1063820dgH3.LIZLLL);
                                            }
                                        }
                                    } else {
                                        CommentMentionEditText commentMentionEditText7 = this.f2883m;
                                        if (commentMentionEditText7 != null) {
                                            commentMentionEditText7.setText(s.LIZIZ.LIZLLL);
                                        }
                                    }
                                }
                                C1063750dgA c1063750dgA = s.LIZJ;
                                if (c1063750dgA != null && c1063750dgA.LIZ && (commentMentionEditText3 = this.f2883m) != null) {
                                    commentMentionEditText3.setTextExtraList(c1063750dgA.LIZIZ);
                                }
                                if (s.LJ && (commentMentionEditText2 = this.f2883m) != null) {
                                    C1049320dIt.LIZIZ(this.f2883m, commentMentionEditText2.getMentionTextColor());
                                }
                                C1063850dgK c1063850dgK = s.LIZLLL;
                                if (c1063850dgK != null && (commentMentionEditText = this.f2883m) != null) {
                                    C1044620dBJ.LJJJJZI(commentMentionEditText, c1063850dgK.LIZ, c1063850dgK.LIZIZ, c1063850dgK.LIZJ, c1063850dgK.LIZLLL, c1063850dgK.LJ, c1063850dgK.LJFF);
                                }
                                Integer num = s.LJI;
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    CommentMentionEditText commentMentionEditText8 = this.f2883m;
                                    if (commentMentionEditText8 != null) {
                                        commentMentionEditText8.setHeight(iIntValue);
                                    }
                                }
                                Integer num2 = s.LJFF;
                                if (num2 != null) {
                                    int iIntValue2 = num2.intValue();
                                    CommentMentionEditText commentMentionEditText9 = this.f2883m;
                                    if (commentMentionEditText9 != null) {
                                        commentMentionEditText9.setMinLines(iIntValue2);
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(c1055690dTA4, viewModel);
                                Intrinsics.checkNotNullParameter(c1055690dTA4, "inputContext");
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                this.r = 6;
                            }
                        };
                    }
                });
                final C1055690dTA c1055690dTA4 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1060540daz, InputWordCountViewModel>(c1055690dTA4) { // from class: X.0dax
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new InputWordCountViewModel(this.LJ, new C1060540daz(null, 8));
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA4, "inputContext");
                        this.LJ = c1055690dTA4;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        InputWordCountViewModel viewModel = (InputWordCountViewModel) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1060530day(this.LJ, viewModel);
                    }
                });
                arrayList2.add(new C1060380daj(this.LJ));
                final C1055690dTA c1055690dTA5 = this.LJ;
                arrayList2.add(new AbstractC1038750d1q<C1060170daO, C1060130daK>(c1055690dTA5) { // from class: X.0daM
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1060130daK(this.LJ, new C1060170daO(0));
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA5, "inputContext");
                        this.LJ = c1055690dTA5;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1060130daK viewModel = (C1060130daK) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1060160daN(this.LJ, viewModel);
                    }
                });
                return arrayList2;
            }

            {
                Intrinsics.checkNotNullParameter(c1055690dTA, "inputContext");
                this.LJ = c1055690dTA;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                InputBarContentViewModel viewModel = (InputBarContentViewModel) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1048810dI4(this.LJ, viewModel);
            }
        });
        arrayList.add(new C1059480dZH(c1055690dTA));
        arrayList.add(new C1061040dbn(c1055690dTA));
        arrayList.add(new C1062720deV(c1055690dTA));
        arrayList.add(new C1063280dfP(c1055690dTA));
        final C1055690dTA c1055690dTA2 = this.LJ;
        if (!c1055690dTA2.f) {
            arrayList.add(new C1048730dHw(c1055690dTA2));
            arrayList.add(new C1049490dJA(c1055690dTA2));
            arrayList.add(new C1049290dIq(c1055690dTA2));
            arrayList.add(new C1056570dUa(c1055690dTA2));
            arrayList.add(new C1055890dTU(c1055690dTA2));
            arrayList.add(new C1049450dJ6(c1055690dTA2));
            C1049050dIS c1049050dISLJII = C1093580eSH.LIZIZ.LIZJ().LJII();
            if ((c1049050dISLJII instanceof AbstractC1038750d1q) && c1049050dISLJII != null) {
                arrayList.add(c1049050dISLJII);
            }
            if (!C1059240dYt.LIZ() && ((Boolean) CommentAudioProductionExp.LIZ.getValue()).booleanValue()) {
                arrayList.add(new C1053470dPa(c1055690dTA2));
                arrayList.add(new C1063250dfM(c1055690dTA2));
                arrayList.add(new C1063080df5(c1055690dTA2));
            }
            if (ImagesOpenAlbumUtils.LIZ(c1055690dTA2)) {
                arrayList.add(new C1037260czR(c1055690dTA2));
            }
            arrayList.add(new C1037120czD(c1055690dTA2));
            arrayList.add(new C1060180daP(c1055690dTA2));
            if (((Boolean) IMComment2GroupEnableExp.LIZ.getValue()).booleanValue()) {
                arrayList.add(new AbstractC1038750d1q<C1063050df2, Mention2GroupViewModel>(c1055690dTA2) { // from class: X.0df1
                    public final C1055690dTA LJ;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new Mention2GroupViewModel(this.LJ, new C1063050df2(0));
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1055690dTA2, "inputContext");
                        this.LJ = c1055690dTA2;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        Mention2GroupViewModel viewModel = (Mention2GroupViewModel) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1063100df7(this.LJ, viewModel);
                    }
                });
            }
        }
        return arrayList;
    }

    public C1053500dPd(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1039080d2N(C1038870d22.LIZ, viewModel);
    }
}
