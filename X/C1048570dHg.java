package X;

import Y.AObjectS80S0200000_24;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0dHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048570dHg extends AbstractC1048460dHV {
    public final C1048510dHa LJ;

    @Override // X.AbstractC1038750d1q
    public final void LJIIJ() {
        InterfaceC1049520dJD interfaceC1049520dJD = this.LJ.LIZLLL;
        if (interfaceC1049520dJD != null) {
            interfaceC1049520dJD.LJIILLIIL();
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_at");
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_emoji");
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_image");
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_multi");
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_video_reply");
            interfaceC1049520dJD.LJIIJ(null, "commentInputManager_photo");
            interfaceC1049520dJD.LJIILL(new ICmtInputManagerParam() { // from class: X.0dHh
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    FeedParam feedParamLJJIL;
                    String enterFrom;
                    FeedParam feedParamLJJIL2;
                    String previousPage = null;
                    if (commentInputParam != null) {
                        C1054510dRG c1054510dRG = commentInputParam.LJFF;
                        if (c1054510dRG != null) {
                            InterfaceC1048600dHj interfaceC1048600dHj = this.LIZ.LJ.LIZJ;
                            if (interfaceC1048600dHj != null && (feedParamLJJIL2 = interfaceC1048600dHj.LJJIL()) != null) {
                                enterFrom = feedParamLJJIL2.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            c1054510dRG.LIZ = enterFrom;
                        }
                        C1054510dRG c1054510dRG2 = commentInputParam.LJFF;
                        if (c1054510dRG2 != null) {
                            InterfaceC1048600dHj interfaceC1048600dHj2 = this.LIZ.LJ.LIZJ;
                            if (interfaceC1048600dHj2 != null && (feedParamLJJIL = interfaceC1048600dHj2.LJJIL()) != null) {
                                previousPage = feedParamLJJIL.getPreviousPage();
                            }
                            c1054510dRG2.LIZIZ = previousPage;
                        }
                    }
                }
            });
            interfaceC1049520dJD.build();
        }
    }

    @Override // X.AbstractC1048450dHU
    public final List<AbstractC1048450dHU<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LJIIJJI() {
        String eventType;
        InterfaceC1048600dHj interfaceC1048600dHj;
        FeedParam feedParamLJJIL;
        C1048510dHa c1048510dHa = this.LJ;
        Intrinsics.checkNotNullParameter(c1048510dHa, "<this>");
        InterfaceC1048600dHj interfaceC1048600dHj2 = c1048510dHa.LIZJ;
        if (interfaceC1048600dHj2 != null && (feedParamLJJIL = interfaceC1048600dHj2.LJJIL()) != null) {
            eventType = feedParamLJJIL.getEventType();
        } else {
            eventType = null;
        }
        if (!TextUtils.equals(eventType, "comment_board") || !C1038580d1Z.LIZIZ() || ((interfaceC1048600dHj = this.LJ.LIZJ) != null && !interfaceC1048600dHj.LJJIZ())) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        final C1048510dHa c1048510dHa2 = this.LJ;
        arrayList.add(new AbstractC1048450dHU<C963330b4C, C1048530dHc>(c1048510dHa2) { // from class: X.0dHb
            public final C1048510dHa LJ;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                FragmentActivity fragmentActivity = this.LJ.LIZIZ;
                if (fragmentActivity != null) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f060078));
                }
                gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final C963330b4C c963330b4C = new C963330b4C(gradientDrawable, 2);
                return new StateViewModel<C963330b4C>(c963330b4C) { // from class: X.0dHc
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c963330b4C);
                        Intrinsics.checkNotNullParameter(c963330b4C, "initialState");
                    }

                    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                    public final void cl1(C08TW event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event instanceof C1057280dVj) {
                            ll1(AFLambdaS381S0000000_23.get$arr$(BuildConfig.VERSION_CODE));
                        }
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(c1048510dHa2, "inputFragmentContext");
                this.LJ = c1048510dHa2;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                final C1048530dHc viewModel = (C1048530dHc) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                final C1048510dHa c1048510dHa3 = this.LJ;
                return new UIModule<C963330b4C, C1048530dHc>(c1048510dHa3, viewModel) { // from class: X.0dHn
                    public final C1048510dHa e;
                    public MentionEditText f;

                    @Override // X.InterfaceC1038770d1s
                    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                        MentionEditText mentionEditText;
                        MentionEditText mentionEditText2;
                        C963330b4C s = (C963330b4C) interfaceC374110Ees;
                        Intrinsics.checkNotNullParameter(s, "s");
                        Drawable drawable = s.LIZ;
                        if (drawable != null && (mentionEditText2 = this.f) != null) {
                            mentionEditText2.setBackground(drawable);
                        }
                        if (s.LIZIZ && (mentionEditText = this.f) != null) {
                            mentionEditText.setKeyListener(null);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
                    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJJII(android.view.View r8) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "rootView"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            super.LJJII(r8)
                            r0 = 2131369998(0x7f0a200e, float:1.835999E38)
                            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r8, r0)
                            com.ss.android.ugc.aweme.social.at.MentionEditText r2 = (com.ss.android.ugc.aweme.social.at.MentionEditText) r2
                            r7.f = r2
                            if (r2 == 0) goto L23
                            android.content.Context r1 = r7.LJJ()
                            r0 = 2131099797(0x7f060095, float:1.7811957E38)
                            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                            r2.setTextColor(r0)
                        L23:
                            X.0dHa r0 = r7.e
                            X.0dJD r2 = r0.LIZLLL
                            if (r2 == 0) goto L30
                            java.lang.String r1 = "commentInputManager_edit"
                            com.ss.android.ugc.aweme.social.at.MentionEditText r0 = r7.f
                            r2.LJIIJ(r0, r1)
                        L30:
                            X.0dHa r0 = r7.e
                            androidx.fragment.app.FragmentActivity r6 = r0.LIZIZ
                            if (r6 == 0) goto Lcd
                            X.0dRv r0 = r0.LJ
                            r3 = 0
                            if (r0 == 0) goto Ldc
                            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJIIJJI()
                            if (r0 == 0) goto Ldc
                            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C1052020dNF.LIZIZ(r0)
                            if (r1 == 0) goto Ldc
                            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.commentFeedOuterComment
                            if (r0 == 0) goto Ldc
                            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.commentFeedOuterComment
                        L4d:
                            if (r0 == 0) goto Le8
                            java.lang.String r4 = r0.getCid()
                        L53:
                            X.0dHa r0 = r7.e
                            X.0dRv r0 = r0.LJ
                            if (r0 == 0) goto Lda
                            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJIIJJI()
                            if (r0 == 0) goto Lda
                            com.ss.android.ugc.aweme.feed.model.Aweme r2 = X.C1052020dNF.LIZIZ(r0)
                            if (r2 == 0) goto L6a
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r2.commentFeedOuterAweme
                            if (r0 == 0) goto L6a
                            r2 = r0
                        L6a:
                            X.0dSL r1 = X.C1047380dFl.LIZ(r6)
                            if (r2 == 0) goto Ld8
                            java.lang.String r0 = r2.getAid()
                        L74:
                            r5 = 1
                            com.ss.android.ugc.aweme.comment.input.InputContent r2 = r1.ZN(r0, r4, r5)
                            com.ss.android.ugc.aweme.social.at.MentionEditText r4 = r7.f
                            if (r4 == 0) goto Lc4
                            if (r2 == 0) goto Ld5
                            android.text.Editable r0 = r2.LIZ
                            if (r0 == 0) goto Ld5
                        L83:
                            r4.setText(r0)
                            android.content.Context r1 = r7.LJJ()
                            r0 = 2131099799(0x7f060097, float:1.7811961E38)
                            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
                            r4.setHintTextColor(r0)
                            r1 = 2131099668(0x7f060014, float:1.7811696E38)
                            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r6, r1)
                            r4.setMentionTextColor(r0)
                            android.content.Context r0 = r7.LJJ()
                            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r1)
                            X.C1049320dIt.LIZIZ(r4, r0)
                            com.ss.android.ugc.aweme.comment.constants.CommentColorMode r0 = com.ss.android.ugc.aweme.comment.constants.CommentColorMode.MODE_DARK
                            X.C846490X2m.LIZIZ(r4, r0, r3)
                            r0 = 3
                            r4.setTextDirection(r0)
                            r0 = 5
                            r4.setTextAlignment(r0)
                            r4.setSingleLine(r5)
                            r4.setKeyListener(r3)
                            r4.setMaxLines(r5)
                            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
                            r4.setEllipsize(r0)
                        Lc4:
                            X.0dHa r0 = r7.e
                            X.0dJD r0 = r0.LIZLLL
                            if (r0 == 0) goto Lcd
                            r0.qd(r2)
                        Lcd:
                            com.ss.android.ugc.aweme.social.at.MentionEditText r0 = r7.f
                            if (r0 == 0) goto Ld4
                            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
                        Ld4:
                            return
                        Ld5:
                            java.lang.String r0 = ""
                            goto L83
                        Ld8:
                            r0 = r3
                            goto L74
                        Lda:
                            r2 = r3
                            goto L6a
                        Ldc:
                            X.0dHa r0 = r7.e
                            X.0dJD r0 = r0.LIZLLL
                            if (r0 == 0) goto Le8
                            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.getReplyComment()
                            goto L4d
                        Le8:
                            r4 = r3
                            goto L53
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1048640dHn.LJJII(android.view.View):void");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewModel);
                        Intrinsics.checkNotNullParameter(c1048510dHa3, "inputFragmentContext");
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        this.e = c1048510dHa3;
                    }
                };
            }
        });
        final C1048510dHa c1048510dHa3 = this.LJ;
        arrayList.add(new AbstractC1048460dHV(c1048510dHa3) { // from class: X.0dHW
            public final C1048510dHa LJ;

            @Override // X.AbstractC1048450dHU
            public final List<AbstractC1048450dHU<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LJIIJJI() {
                String eventType2;
                FeedParam feedParamLJJIL2;
                C1048510dHa c1048510dHa4 = this.LJ;
                Intrinsics.checkNotNullParameter(c1048510dHa4, "<this>");
                InterfaceC1048600dHj interfaceC1048600dHj3 = c1048510dHa4.LIZJ;
                if (interfaceC1048600dHj3 != null && (feedParamLJJIL2 = interfaceC1048600dHj3.LJJIL()) != null) {
                    eventType2 = feedParamLJJIL2.getEventType();
                } else {
                    eventType2 = null;
                }
                if (TextUtils.equals(eventType2, "comment_board") && C1038580d1Z.LIZIZ()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new AbstractC1048450dHU<C961800b1j, C1048280dHD>(this.LJ) { // from class: X.0dHT
                        public final C1048510dHa LJ;

                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            long replyCommentTotal;
                            CommentRoot<?> commentRootLJIIJJI;
                            Aweme awemeLIZIZ;
                            Comment comment;
                            C1048510dHa c1048510dHa5 = this.LJ;
                            InterfaceC1054920dRv interfaceC1054920dRv = c1048510dHa5.LJ;
                            if (interfaceC1054920dRv != null && (commentRootLJIIJJI = interfaceC1054920dRv.LJIIJJI()) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && (comment = awemeLIZIZ.commentFeedOuterComment) != null) {
                                replyCommentTotal = comment.getReplyCommentTotal();
                            } else {
                                replyCommentTotal = 0;
                            }
                            return new StateViewModel<C961800b1j>(c1048510dHa5, new C961800b1j(replyCommentTotal)) { // from class: X.0dHD
                                public final C1048510dHa g;

                                @Subscribe
                                public final void onCommentFeedCommentCountChange(C1047700dGH event) {
                                    CommentRoot<?> commentRootLJIIJJI2;
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    InterfaceC1054920dRv interfaceC1054920dRv2 = this.g.LJ;
                                    if (interfaceC1054920dRv2 != null && (commentRootLJIIJJI2 = interfaceC1054920dRv2.LJIIJJI()) != null) {
                                        C1052020dNF.LIZIZ(commentRootLJIIJJI2);
                                    }
                                    throw null;
                                }

                                @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                public final void cl1(C08TW event) {
                                    Comment comment2;
                                    CommentRoot<?> commentRootLJIIJJI2;
                                    Aweme awemeLIZIZ2;
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (event instanceof C0UR8) {
                                        InterfaceC1054920dRv interfaceC1054920dRv2 = this.g.LJ;
                                        if (interfaceC1054920dRv2 != null && (commentRootLJIIJJI2 = interfaceC1054920dRv2.LJIIJJI()) != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI2)) != null) {
                                            comment2 = awemeLIZIZ2.commentFeedOuterComment;
                                        } else {
                                            comment2 = null;
                                        }
                                        ll1(new ALambdaS908S0100000_24(comment2, 253));
                                        return;
                                    }
                                    if (event instanceof C1058770dY8) {
                                        EventBusWrapper.register(this);
                                    } else {
                                        if (!(event instanceof C1057430dVy)) {
                                            return;
                                        }
                                        EventBusWrapper.unregister(this);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    Comment comment2;
                                    CommentRoot<?> commentRootLJIIJJI2;
                                    Aweme awemeLIZIZ2;
                                    super(initialState);
                                    Intrinsics.checkNotNullParameter(c1048510dHa5, "inputFragmentContext");
                                    Intrinsics.checkNotNullParameter(initialState, "initialState");
                                    this.g = c1048510dHa5;
                                    FragmentActivity fragmentActivity = c1048510dHa5.LIZIZ;
                                    if (fragmentActivity != null) {
                                        InterfaceC1054920dRv interfaceC1054920dRv2 = c1048510dHa5.LJ;
                                        if (interfaceC1054920dRv2 != null && (commentRootLJIIJJI2 = interfaceC1054920dRv2.LJIIJJI()) != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI2)) != null) {
                                            comment2 = awemeLIZIZ2.commentFeedOuterComment;
                                        } else {
                                            comment2 = null;
                                        }
                                        CommentService.LIZ.getClass();
                                        CommentServiceImpl.LLLL().LLJ();
                                        C1048150dH0.LIZ.LIZLLL(fragmentActivity, new AObjectS80S0200000_24(comment2, this, 5));
                                    }
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(inputFragmentContext, "inputFragmentContext");
                            this.LJ = inputFragmentContext;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            C1048280dHD viewModel = (C1048280dHD) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1048430dHS(this.LJ, viewModel);
                        }
                    });
                    final C1048510dHa c1048510dHa5 = this.LJ;
                    arrayList2.add(new AbstractC1048450dHU<C374390EfK, C1048500dHZ>(c1048510dHa5) { // from class: X.0dHX
                        public final C1048510dHa LJ;

                        /* JADX WARN: Type inference failed for: r0v0, types: [X.0EfK] */
                        @Override // X.AbstractC1038750d1q
                        public final StateViewModel LJ() {
                            final C1048510dHa c1048510dHa6 = this.LJ;
                            final ?? r0 = new InterfaceC374110Ees() { // from class: X.0EfK
                                public final int LIZ = 0;

                                public final Object[] LIZ() {
                                    return new Object[]{Integer.valueOf(this.LIZ)};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C374390EfK) {
                                        return CheckNpe.checkEqual(((C374390EfK) obj).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("BottomShareState:%s", LIZ());
                                }
                            };
                            return new StateViewModel<C374390EfK>(c1048510dHa6, r0) { // from class: X.0dHZ
                                @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
                                public final void cl1(C08TW event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    boolean z = event instanceof C0UR8;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(r0);
                                    Intrinsics.checkNotNullParameter(c1048510dHa6, "inputFragmentContext");
                                    Intrinsics.checkNotNullParameter(r0, "initialState");
                                }
                            };
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1048510dHa5, "inputFragmentContext");
                            this.LJ = c1048510dHa5;
                        }

                        @Override // X.AbstractC1038750d1q
                        public final UIModule LIZLLL(StateViewModel stateViewModel) {
                            C1048500dHZ viewModel = (C1048500dHZ) stateViewModel;
                            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            return new C1048490dHY(this.LJ, viewModel);
                        }
                    });
                    return arrayList2;
                }
                return new ArrayList();
            }

            {
                Intrinsics.checkNotNullParameter(c1048510dHa3, "inputFragmentContext");
                this.LJ = c1048510dHa3;
            }
        });
        return arrayList;
    }

    public C1048570dHg(C1048510dHa inputFragmentContext) {
        Intrinsics.checkNotNullParameter(inputFragmentContext, "inputFragmentContext");
        this.LJ = inputFragmentContext;
    }
}
