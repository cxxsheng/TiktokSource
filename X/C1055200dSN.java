package X;

import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.utils.ImagesOpenAlbumUtils;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.experiment.CommentMultiImagesBugfixSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dSN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055200dSN extends AbstractC1055280dSV<Object> implements InterfaceC1047640dGB {
    public View f;
    public String g;
    public User h;
    public boolean i;

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        if (this.i) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().unRegisterFlowControlCallback("CommentImagePresenter.callback");
        }
    }

    @Override // X.AbstractC1055280dSV
    public final /* bridge */ /* synthetic */ void LIZLLL(C1055440dSl c1055440dSl) {
        LIZLLL(c1055440dSl);
    }

    @Override // X.InterfaceC1047640dGB
    public final void setUser(User user) {
        this.h = user;
    }

    @Override // X.AbstractC1055280dSV
    /* renamed from: LJ */
    public final void LIZLLL(C1055440dSl viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        View viewLIZ = viewProvider.LIZ(this.b);
        this.f = viewLIZ;
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS40S0100000_2(this, 1616));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1055200dSN(C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIIZZ(InterfaceC1047640dGB.class, this);
        managerContext.G = this;
        this.g = "";
    }

    @Override // X.InterfaceC1047640dGB
    public final void DL0(String clickType, final InterfaceC1055840dTP interfaceC1055840dTP) {
        User userLIZIZ;
        CommentColorMode commentColorModeYk1;
        boolean z;
        C1054510dRG c1054510dRGLJIIIZ;
        CommentRoot<?> commentRootLJIIJJI;
        User userLIZIZ2;
        CommentColorMode commentColorModeYk12;
        boolean z2;
        Aweme awemeLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1055130dSG c1055130dSG = this.c;
        if (c1055130dSG.b == null) {
            return;
        }
        this.g = clickType;
        C1054510dRG c1054510dRGLJIIIZ2 = c1055130dSG.LJIIIZ();
        if (c1054510dRGLJIIIZ2 == null || (str = c1054510dRGLJIIIZ2.LIZLLL) == null || str.length() == 0) {
            C1054510dRG c1054510dRGLJIIIZ3 = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ3 != null) {
                c1054510dRGLJIIIZ3.LIZLLL = C1047990dGk.LIZIZ;
            }
            C1047990dGk.LIZIZ = null;
        }
        this.h = null;
        C1054510dRG c1054510dRGLJIIIZ4 = this.c.LJIIIZ();
        if (c1054510dRGLJIIIZ4 != null) {
            c1054510dRGLJIIIZ4.LJ = Intrinsics.areEqual(clickType, "popup_pic_publish");
        }
        C1064160dgp.LIZIZ(((AbstractC1053660dPt) this.a).b);
        if (!C0QME.LIZ() || !C1052020dNF.LJIILJJIL(this.c.LJIIJJI()) || ((commentRootLJIIJJI = this.c.LJIIJJI()) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && C1044620dBJ.LJJJ(awemeLIZIZ))) {
            C1054510dRG c1054510dRGLJIIIZ5 = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ5 != null) {
                c1054510dRGLJIIIZ5.LJ = Intrinsics.areEqual(clickType, "popup_pic_publish");
            }
            C1055130dSG c1055130dSG2 = this.c;
            InputFunctionConfig inputFunctionConfigLJIIIIZZ = c1055130dSG2.LJIIIIZZ();
            CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
            if (commentRootLJIIJJI2 != null) {
                userLIZIZ = commentRootLJIIJJI2.LIZIZ();
            } else {
                userLIZIZ = null;
            }
            String strLIZLLL = C1042140d7J.LIZLLL(userLIZIZ);
            InterfaceC1055600dT1 interfaceC1055600dT1 = new InterfaceC1055600dT1() { // from class: X.0dSf
                @Override // X.InterfaceC1055600dT1
                public final void LIZ(List<? extends MediaModel> mediaModelList, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult) {
                    Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
                    Intrinsics.checkNotNullParameter(imageSource, "imageSource");
                    if (mediaModelList.isEmpty()) {
                        return;
                    }
                    InterfaceC1055840dTP interfaceC1055840dTP2 = interfaceC1055840dTP;
                    if (interfaceC1055840dTP2 != null) {
                        interfaceC1055840dTP2.LIZ();
                    }
                    this.LJIIL(mediaModelList, imageSource, commentAlbumFlowResult);
                }
            };
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(((AbstractC1053660dPt) this.a).b);
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
            }
            if (CommentFeatureSettingsForCommentMerge.LIZ() && CommentListMergeManager.LJ(null)) {
                z = false;
            } else {
                z = true;
            }
            ImagesOpenAlbumUtils.LJIIIIZZ(new C1061330dcG(c1055130dSG2, inputFunctionConfigLJIIIIZZ, strLIZLLL, interfaceC1055600dT1, commentColorModeYk1, z));
        } else {
            C1055130dSG c1055130dSG3 = this.c;
            InputFunctionConfig inputFunctionConfigLJIIIIZZ2 = c1055130dSG3.LJIIIIZZ();
            CommentRoot<?> commentRootLJIIJJI3 = this.c.LJIIJJI();
            if (commentRootLJIIJJI3 != null) {
                userLIZIZ2 = commentRootLJIIJJI3.LIZIZ();
            } else {
                userLIZIZ2 = null;
            }
            String strLIZLLL2 = C1042140d7J.LIZLLL(userLIZIZ2);
            InterfaceC1055600dT1 interfaceC1055600dT12 = new InterfaceC1055600dT1() { // from class: X.0dSc
                @Override // X.InterfaceC1055600dT1
                public final void LIZ(List<? extends MediaModel> mediaModelList, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult) {
                    InterfaceC1055840dTP interfaceC1055840dTP2;
                    Intrinsics.checkNotNullParameter(mediaModelList, "mediaModelList");
                    Intrinsics.checkNotNullParameter(imageSource, "imageSource");
                    if (CommentMultiImagesBugfixSettings.LIZ() && (interfaceC1055840dTP2 = interfaceC1055840dTP) != null) {
                        interfaceC1055840dTP2.LIZ();
                    }
                    this.LJIIL(mediaModelList, ImageSource.PICTURE, commentAlbumFlowResult);
                }
            };
            CommentColorViewModel commentColorViewModelLIZIZ2 = C1041280d5v.LIZIZ(((AbstractC1053660dPt) this.a).b);
            if (commentColorViewModelLIZIZ2 == null || (commentColorModeYk12 = commentColorViewModelLIZIZ2.Yk1()) == null) {
                commentColorModeYk12 = CommentColorMode.MODE_LIGHT;
            }
            if (CommentFeatureSettingsForCommentMerge.LIZ() && CommentListMergeManager.LJ(null)) {
                z2 = false;
            } else {
                z2 = true;
            }
            ImagesOpenAlbumUtils.LJII(new C1061330dcG(c1055130dSG3, inputFunctionConfigLJIIIIZZ2, strLIZLLL2, interfaceC1055600dT12, commentColorModeYk12, z2));
        }
        this.i = true;
        String str2 = this.g;
        if (Intrinsics.areEqual(str2, "popup_pic_publish")) {
            C1054510dRG c1054510dRGLJIIIZ6 = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ6 != null) {
                c1054510dRGLJIIIZ6.LJ = true;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str2, "snack_bar_publish_guide") || (c1054510dRGLJIIIZ = this.c.LJIIIZ()) == null) {
            return;
        }
        c1054510dRGLJIIIZ.LJI = null;
    }

    @Override // X.InterfaceC1047640dGB
    public final void onActivityResult(int i, int i2, Intent intent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult: 选择结束, requestCode=");
        sb.append(i);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        if (i != 10001) {
            return;
        }
        if (intent == null) {
            C1052230dNa.LIZJ("选择后数据为空，直接退出");
            return;
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            return;
        }
        LJIIL(parcelableArrayListExtra, ImageSource.PICTURE, null);
    }

    public final void LJIIIZ(List<? extends MediaModel> list, ImageSource imageSource, CommentAlbumFlowResult commentAlbumFlowResult) {
        InputContent inputContent = this.c.u;
        if (inputContent != null) {
            inputContent.LIZIZ = this.g;
        }
        if (list.size() > 1) {
            ImagesOpenAlbumUtils.LJFF((AbstractC1053660dPt) this.a, this.c.u, list, ImageSource.PICTURE, commentAlbumFlowResult, null);
            LJIIJ(list.size(), UGCMonitor.TYPE_PHOTO, commentAlbumFlowResult);
        } else if (list.size() == 1 && C1049780dJd.LIZ() && list.get(0).isVideoType()) {
            ImagesOpenAlbumUtils.LJI(this.c.u, list.get(0));
            LJIIJ(list.size(), UGCMonitor.TYPE_VIDEO, commentAlbumFlowResult);
        } else {
            if (list.size() != 1) {
                return;
            }
            ImagesOpenAlbumUtils.LIZ.LJ((AbstractC1053660dPt) this.a, this.c.u, list.get(0), imageSource, commentAlbumFlowResult);
            LJIIJ(list.size(), UGCMonitor.TYPE_PHOTO, commentAlbumFlowResult);
        }
    }

    public final void LJIIJ(int i, String str, CommentAlbumFlowResult commentAlbumFlowResult) {
        String str2;
        String uid;
        String strLJIILJJIL;
        String str3;
        String shootPicCmt;
        User userLIZIZ;
        for (int i2 = 0; i2 < i; i2++) {
            CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
            String functions = null;
            if (commentRootLJIIJJI != null) {
                str2 = commentRootLJIIJJI.LIZ;
            } else {
                str2 = null;
            }
            CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
            if (commentRootLJIIJJI2 != null && (userLIZIZ = commentRootLJIIJJI2.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            CommentRoot<?> commentRootLJIIJJI3 = this.c.LJIIJJI();
            if (commentRootLJIIJJI3 != null && commentRootLJIIJJI3.LIZIZ() != null) {
                strLJIILJJIL = C1044620dBJ.LJIILJJIL(this.c.LJIIJJI());
            } else {
                strLJIILJJIL = null;
            }
            Integer numValueOf = Integer.valueOf(Intrinsics.areEqual(this.g, "snack_bar_publish_guide") ? 1 : 0);
            if (Intrinsics.areEqual(this.g, "snack_bar_publish_guide")) {
                str3 = null;
            } else {
                str3 = "";
            }
            if (commentAlbumFlowResult != null) {
                functions = commentAlbumFlowResult.getFunctions();
                shootPicCmt = commentAlbumFlowResult.getShootPicCmt();
            } else {
                shootPicCmt = null;
            }
            C1054440dR9.LJ(new C1054460dRB(str2, uid, strLJIILJJIL, str, null, numValueOf, str3, functions, shootPicCmt, C1055480dSp.LIZ(commentAlbumFlowResult), 16));
        }
    }

    public final void LJIIL(final List<? extends MediaModel> list, final ImageSource imageSource, final CommentAlbumFlowResult commentAlbumFlowResult) {
        String nickname;
        String uid;
        EditText editText;
        MentionEditText mentionEditText;
        String nickname2;
        String uid2;
        String secUid;
        if (list.isEmpty()) {
            return;
        }
        if (this.h != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PhotePresenter#handleImageEasterEggResult: name=");
            User user = this.h;
            Integer numValueOf = null;
            if (user != null) {
                nickname = user.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(", uid=");
            User user2 = this.h;
            if (user2 != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            C1053000dOp.LJI(StringBuilderCache.release(sb));
            InterfaceC1055490dSq interfaceC1055490dSq = this.c.x;
            if (interfaceC1055490dSq != null) {
                editText = interfaceC1055490dSq.getEditText();
            } else {
                editText = null;
            }
            if ((editText instanceof CommentMentionEditText) && (mentionEditText = (MentionEditText) editText) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('@');
                User user3 = this.h;
                if (user3 != null) {
                    nickname2 = user3.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
                int mentionTextColor = mentionEditText.getMentionTextColor();
                String string = spannableStringBuilder.toString();
                User user4 = this.h;
                if (user4 != null) {
                    uid2 = user4.getUid();
                } else {
                    uid2 = null;
                }
                User user5 = this.h;
                if (user5 != null) {
                    secUid = user5.getSecUid();
                } else {
                    secUid = null;
                }
                User user6 = this.h;
                if (user6 != null) {
                    numValueOf = Integer.valueOf(user6.getFollowStatus());
                }
                spannableStringBuilder.setSpan(new MentionEditText.MentionSpan(new C1071000drr(mentionTextColor, 0, C0G0D.LJI(numValueOf), string, uid2, "", secUid)), 0, spannableStringBuilder.length(), 33);
                InterfaceC1055490dSq interfaceC1055490dSq2 = this.c.x;
                if (interfaceC1055490dSq2 != null) {
                    SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) " ");
                    Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
                    interfaceC1055490dSq2.dG0(spannableStringBuilderAppend);
                }
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PhotoPresenter_openInput");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0dSM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                CharSequence charSequenceCS;
                int iIntValue;
                C1055200dSN c1055200dSN = this.a;
                if (c1055200dSN.c.u != null) {
                    z = true;
                    c1055200dSN.LJIIIZ(list, imageSource, commentAlbumFlowResult);
                } else {
                    z = false;
                }
                C1055220dSP c1055220dSP = new C1055220dSP();
                C1055130dSG c1055130dSG = this.a.c;
                c1055220dSP.LIZ = c1055130dSG.f;
                InterfaceC1055630dT4 interfaceC1055630dT4 = c1055130dSG.A;
                String str = null;
                if (interfaceC1055630dT4 != null) {
                    charSequenceCS = interfaceC1055630dT4.CS();
                } else {
                    charSequenceCS = null;
                }
                c1055220dSP.LIZJ = charSequenceCS;
                Integer numLJFF = this.a.c.LJFF();
                if (numLJFF != null) {
                    iIntValue = numLJFF.intValue();
                } else {
                    iIntValue = 0;
                }
                c1055220dSP.LIZIZ = iIntValue;
                c1055220dSP.LJ = false;
                C1053310dPK c1053310dPK = new C1053310dPK();
                String clickType = this.a.g;
                Intrinsics.checkNotNullParameter(clickType, "clickType");
                c1053310dPK.LIZ = clickType;
                CommentMobParameters commentMobParameters = new CommentMobParameters(c1053310dPK);
                C1055200dSN c1055200dSN2 = this.a;
                C1054510dRG c1054510dRGLJIIIZ = c1055200dSN2.c.LJIIIZ();
                if (c1054510dRGLJIIIZ != null) {
                    str = c1054510dRGLJIIIZ.LIZLLL;
                }
                commentMobParameters.setPicChallengeEnterMethod(str);
                commentMobParameters.setCommentTrackNode(c1055200dSN2.c);
                c1055220dSP.LJIIIIZZ = commentMobParameters;
                c1055220dSP.LJIIIZ = this.a.c.LJIIIIZZ();
                InterfaceC1055400dSh interfaceC1055400dSh = this.a.c.C;
                if (interfaceC1055400dSh != null) {
                    interfaceC1055400dSh.bI(c1055220dSP.LIZ());
                }
                if (!z) {
                    this.a.LJIIIZ(list, imageSource, commentAlbumFlowResult);
                    C1053000dOp.LJI("PhotoPresenter in preload need update updateViewAbility");
                    InterfaceC1055400dSh interfaceC1055400dSh2 = this.a.c.C;
                    if (interfaceC1055400dSh2 != null) {
                        interfaceC1055400dSh2.updateViewWhenPreload();
                    }
                }
            }
        }, 500L);
    }
}
