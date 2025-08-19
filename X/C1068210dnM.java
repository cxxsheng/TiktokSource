package X;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.C03B7;
import X.C0ZHL;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068210dnM;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import Y.ATListenerS630S0100000_24;
import android.text.Editable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068210dnM implements C0Z9U {
    public MentionEditText a;
    public ConstraintLayout b;
    public C1068390dne c;
    public Aweme d;
    public C0ZHL e;

    public C1068210dnM(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    @Override // X.C0Z9U
    public final void LIZ(C0ZHL context, Aweme aweme, ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZHL c0zhl = null;
        if ((constraintLayout instanceof ConstraintLayout) && constraintLayout != null) {
            this.b = constraintLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                constraintLayout = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.fpt);
            MentionEditText mentionEditText = (MentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNull(mentionEditText);
            ViewGroup.LayoutParams layoutParams = mentionEditText.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                layoutParams2.endToStart = R.id.b4z;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mentionEditText, layoutParams2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
                this.a = mentionEditText;
                ConstraintLayout constraintLayout2 = this.b;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    constraintLayout2 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.b4z);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if (layoutParams3 != null) {
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    ((ViewGroup.MarginLayoutParams) layoutParams4).width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 212, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams4.startToEnd = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams4);
                    ConstraintLayout constraintLayout3 = this.b;
                    if (constraintLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        constraintLayout3 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.fpt);
                    MentionEditText mentionEditText2 = (MentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    mentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context.LIZ, R.color.TextPrimary));
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
                    this.a = mentionEditText2;
                    C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(context.LIZJ);
                    if (c1068390dneLIZ == null) {
                        return;
                    }
                    this.c = c1068390dneLIZ;
                    if (aweme == null) {
                        return;
                    }
                    this.d = aweme;
                    this.e = context;
                    c1068390dneLIZ.a.LIZLLL(context.LIZJ, new C0K26(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCmtEditPresenter$onInit$2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                            ICommentInputManager iCommentInputManagerLLJLLIL;
                            boolean z;
                            SoftReference<InterfaceC1056080dTn> it = softReference;
                            Intrinsics.checkNotNullParameter(it, "it");
                            final C1068210dnM c1068210dnM = this.this$0;
                            InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                            C0ZHL c0zhl2 = this.this$0.e;
                            if (c0zhl2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                                c0zhl2 = null;
                            }
                            Fragment fragment = c0zhl2.LIZIZ;
                            c1068210dnM.getClass();
                            if (interfaceC1056080dTn != null && (iCommentInputManagerLLJLLIL = interfaceC1056080dTn.V9()) != null) {
                                z = false;
                            } else {
                                CommentService.LIZ.getClass();
                                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                                fragment.hashCode();
                                iCommentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dnL
                                    @Override // X.AbstractC1055390dSg
                                    public final InterfaceC1052840dOZ LIZ() {
                                        return null;
                                    }

                                    @Override // X.AbstractC1055390dSg
                                    public final String LJ() {
                                        return "ai_original_page";
                                    }

                                    @Override // X.AbstractC1055390dSg
                                    public final Integer LIZJ() {
                                        return 14;
                                    }

                                    @Override // X.AbstractC1055390dSg
                                    public final Aweme LIZIZ() {
                                        Aweme aweme2 = c1068210dnM.d;
                                        if (aweme2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                            return null;
                                        }
                                        return aweme2;
                                    }
                                }, CommentPublishScene.AI_ORIGINAL_PAGE, null);
                                iCommentInputManagerLLJLLIL.LJIILJJIL();
                                z = true;
                            }
                            iCommentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCmtEditPresenter$initCmtInputManager$3$1
                                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                                public final void updateParam(CommentInputParam commentInputParam) {
                                    if (commentInputParam == null) {
                                        return;
                                    }
                                    commentInputParam.LJI.LIZ = false;
                                    commentInputParam.LJFF.LIZ(new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCmtEditPresenter$initCmtInputManager$3$1$updateParam$1
                                        @Override // X.InterfaceC1051350dMA
                                        public final InterfaceC1051350dMA SE() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC1051350dMA
                                        public final ITrackContext mh() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC1051350dMA
                                        public final InterfaceC1051350dMA referrerTrackNode() {
                                            return null;
                                        }

                                        @Override // X.InterfaceC1051350dMA
                                        public final void nh(C03B7 params, String eventName) {
                                            Intrinsics.checkNotNullParameter(params, "params");
                                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                                            C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS832S0100000_1(params, 385));
                                            c1060860dbVLIZ.LIZIZ = eventName;
                                            c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON);
                                        }
                                    });
                                }
                            });
                            MentionEditText mentionEditText3 = c1068210dnM.a;
                            if (mentionEditText3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editText");
                                mentionEditText3 = null;
                            }
                            iCommentInputManagerLLJLLIL.LJIIJ(mentionEditText3, "commentInputManager_edit");
                            if (z) {
                                iCommentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dnN
                                    @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                                    public final void LJ(boolean z2, CommentMobParameters commentMobParameters) {
                                        if (c1068210dnM.c == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                                        }
                                        C1190750gz0.LJFF();
                                    }
                                });
                                iCommentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dnK
                                    @Override // X.AbstractC1054300dQv
                                    public final void LIZIZ(PublishMobParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        param.LJIIJJI = "ai_original_page";
                                    }

                                    @Override // X.AbstractC1054300dQv
                                    public final void LJFF(CommentResponse commentResponse) {
                                        C0ZHL c0zhl3 = c1068210dnM.e;
                                        if (c0zhl3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                                            c0zhl3 = null;
                                        }
                                        DuxToast.showText(c0zhl3.LIZ, R.string.__res_0x7f111a1a);
                                    }

                                    @Override // X.AbstractC1054300dQv
                                    public final void LIZLLL(Exception exc, int i, Comment comment) {
                                        C0ZHL c0zhl3 = c1068210dnM.e;
                                        if (c0zhl3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                                            c0zhl3 = null;
                                        }
                                        DuxToast.showText(c0zhl3.LIZ, R.string.__res_0x7f111649);
                                    }
                                });
                                iCommentInputManagerLLJLLIL.build();
                            } else {
                                iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_edit");
                            }
                            MentionEditText mentionEditText4 = c1068210dnM.a;
                            if (mentionEditText4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("editText");
                                mentionEditText4 = null;
                            }
                            mentionEditText4.setKeyListener(null);
                            mentionEditText4.setEllipsize(TextUtils.TruncateAt.END);
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mentionEditText4, new ATListenerS630S0100000_24(c1068210dnM, 20));
                            return Unit.INSTANCE;
                        }
                    }));
                    C1068390dne c1068390dne = this.c;
                    if (c1068390dne == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                        c1068390dne = null;
                    }
                    C1072130dtg<Editable> c1072130dtg = c1068390dne.b;
                    C0ZHL c0zhl2 = this.e;
                    if (c0zhl2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                        c0zhl2 = null;
                    }
                    c1072130dtg.LJFF(c0zhl2.LIZJ, new C0K26(new ALambdaS908S0100000_24(this, 611)));
                    C1068390dne c1068390dne2 = this.c;
                    if (c1068390dne2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                        c1068390dne2 = null;
                    }
                    C1072130dtg<Object> c1072130dtg2 = c1068390dne2.c;
                    C0ZHL c0zhl3 = this.e;
                    if (c0zhl3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("moduleContext");
                    } else {
                        c0zhl = c0zhl3;
                    }
                    c1072130dtg2.LJFF(c0zhl.LIZJ, new C0K26(new ALambdaS908S0100000_24(this, 612)));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }
}
