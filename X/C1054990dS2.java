package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.commentinputmanager.DanmakuMarkHelper;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.model.ClickPublishParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.settings.CommentInputCacheShopSceneFixSettings;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.keyboard.KeyboardTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.social.at.statistics.AtFriendLogPbManager;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dS2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054990dS2 extends AbstractC1055280dSV<OnKeyBoardService> {
    public final List<OnKeyBoardService> f;
    public C1045850dDI g;
    public C1055180dSL h;
    public final C1053290dPI i;
    public final C1055010dS4 j;
    public final C1054980dS1 k;

    @Override // X.AbstractC1055520dSt
    public final void onDestroy() {
        ((ArrayList) this.f).clear();
    }

    public final C1045850dDI LJIIL() {
        C1045850dDI c1045850dDI = this.g;
        if (c1045850dDI == null) {
            C1045850dDI c1045850dDILIZIZ = C1042830d8Q.LIZIZ(this.c.b);
            this.g = c1045850dDILIZIZ;
            return c1045850dDILIZIZ;
        }
        return c1045850dDI;
    }

    public final InterfaceC1052210dNY LJIIJ() {
        CommentKeyboardFragmentPanel commentKeyboardFragmentPanel;
        ActivityResultCaller activityResultCallerLJIIIZ = LJIIIZ();
        if (activityResultCallerLJIIIZ instanceof InterfaceC1055730dTE) {
            return ((InterfaceC1055730dTE) activityResultCallerLJIIIZ).getPanel();
        }
        if (activityResultCallerLJIIIZ instanceof KeyboardFragment) {
            KeyboardFragmentPanel keyboardFragmentPanel = ((KeyboardFragment) activityResultCallerLJIIIZ).k;
            if ((keyboardFragmentPanel instanceof CommentKeyboardFragmentPanel) && (commentKeyboardFragmentPanel = (CommentKeyboardFragmentPanel) keyboardFragmentPanel) != null) {
                commentKeyboardFragmentPanel.getPanel();
                return commentKeyboardFragmentPanel;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "Comment_List_Dialog") != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.fragment.app.Fragment LJIIIZ() {
        /*
            r6 = this;
            X.0dSG r1 = r6.c
            boolean r0 = r1.f
            r2 = 0
            if (r0 == 0) goto L23
            androidx.fragment.app.Fragment r0 = r1.e
            if (r0 == 0) goto Lab
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentManager r1 = r0.getChildFragmentManager()
            X.0dSG r0 = r6.c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L1a
            java.lang.String r2 = r0.LJIIIZ
        L1a:
            java.lang.String r0 = X.C1055230dSQ.LIZJ(r2)
            androidx.fragment.app.Fragment r2 = r1.findFragmentByTag(r0)
        L22:
            return r2
        L23:
            androidx.fragment.app.Fragment r1 = r1.e
            r5 = r2
        L26:
            if (r1 == 0) goto L32
            boolean r0 = r1 instanceof androidx.fragment.app.DialogFragment
            if (r0 == 0) goto L2d
            r5 = r1
        L2d:
            androidx.fragment.app.Fragment r1 = r1.getParentFragment()
            goto L26
        L32:
            X.0dSG r4 = r6.c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r3 = r4.h
            if (r3 == 0) goto L59
            boolean r1 = r3.LJIJ
            r0 = 1
            if (r1 != r0) goto L59
            androidx.fragment.app.FragmentActivity r0 = r4.b
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            java.lang.String r0 = "Comment_Input_Dialog"
            androidx.fragment.app.Fragment r0 = r1.findFragmentByTag(r0)
            if (r0 == 0) goto L22
            androidx.fragment.app.FragmentManager r1 = r0.getChildFragmentManager()
            if (r1 == 0) goto L22
            r0 = 2131370078(0x7f0a205e, float:1.8360152E38)
            androidx.fragment.app.Fragment r2 = r1.findFragmentById(r0)
            return r2
        L59:
            if (r5 == 0) goto L90
            if (r3 == 0) goto L8e
            java.lang.String r1 = r3.LJIIIZ
        L5f:
            java.lang.String r0 = "Comment_Embed_139"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L77
            X.0dSG r0 = r6.c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L8c
            java.lang.String r1 = r0.LJIIIZ
        L6f:
            java.lang.String r0 = "Comment_List_Dialog"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L90
        L77:
            androidx.fragment.app.FragmentManager r1 = r5.getChildFragmentManager()
            X.0dSG r0 = r6.c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L83
            java.lang.String r2 = r0.LJIIIZ
        L83:
            java.lang.String r0 = X.C1055230dSQ.LIZJ(r2)
            androidx.fragment.app.Fragment r2 = r1.findFragmentByTag(r0)
            return r2
        L8c:
            r1 = r2
            goto L6f
        L8e:
            r1 = r2
            goto L5f
        L90:
            X.0dSG r0 = r6.c
            androidx.fragment.app.FragmentActivity r1 = r0.b
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L22
            if (r1 == 0) goto L22
            androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
            if (r1 == 0) goto L22
            com.ss.android.ugc.aweme.keyboard.KeyboardTag r0 = com.ss.android.ugc.aweme.keyboard.KeyboardTag.COMMENT
            java.lang.String r0 = r0.toString()
            androidx.fragment.app.Fragment r2 = r1.findFragmentByTag(r0)
            return r2
        Lab:
            androidx.fragment.app.FragmentActivity r0 = r1.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            X.0dSG r0 = r6.c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto Lbc
            java.lang.String r2 = r0.LJIIIZ
        Lbc:
            java.lang.String r0 = X.C1055230dSQ.LIZJ(r2)
            androidx.fragment.app.Fragment r2 = r1.findFragmentByTag(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054990dS2.LJIIIZ():androidx.fragment.app.Fragment");
    }

    public final void LJIILIIL(InterfaceC1052210dNY interfaceC1052210dNY) {
        String strValueOf;
        String str;
        String str2;
        C1045850dDI c1045850dDILJIIL;
        C1045850dDI c1045850dDILJIIL2;
        CommentReplyButtonStruct commentReplyButtonStruct;
        Comment comment;
        CommentReplyButtonStruct commentReplyButtonStruct2;
        C1055180dSL c1055180dSLLIZ = this.h;
        if (c1055180dSLLIZ == null) {
            FragmentActivity fragmentActivity = this.c.b;
            Intrinsics.checkNotNull(fragmentActivity);
            c1055180dSLLIZ = C1047380dFl.LIZ(fragmentActivity);
            this.h = c1055180dSLLIZ;
        }
        InputContent inputContent = null;
        if (c1055180dSLLIZ != null) {
            String strLJII = this.c.LJII();
            if (strLJII == null) {
                strLJII = "";
            }
            Comment commentLJIIJ = this.c.LJIIJ();
            if (commentLJIIJ != null) {
                strValueOf = commentLJIIJ.getCid();
            } else {
                strValueOf = null;
            }
            C1045850dDI c1045850dDILJIIL3 = LJIIL();
            if (c1045850dDILJIIL3 != null && c1045850dDILJIIL3.f && (c1045850dDILJIIL = LJIIL()) != null && c1045850dDILJIIL.c != null && (c1045850dDILJIIL2 = LJIIL()) != null && (commentReplyButtonStruct = c1045850dDILJIIL2.c) != null && commentReplyButtonStruct.LJFF() != null && strValueOf == null) {
                C1045850dDI c1045850dDILJIIL4 = LJIIL();
                if (c1045850dDILJIIL4 != null && (commentReplyButtonStruct2 = c1045850dDILJIIL4.c) != null) {
                    strValueOf = commentReplyButtonStruct2.LJI();
                } else {
                    strValueOf = null;
                }
                InterfaceC1054380dR3 interfaceC1054380dR3 = this.c.E;
                if (interfaceC1054380dR3 != null) {
                    C1045850dDI c1045850dDI = this.g;
                    if (c1045850dDI != null) {
                        comment = c1045850dDI.j;
                    } else {
                        comment = null;
                    }
                    interfaceC1054380dR3.ah0(comment);
                }
            }
            if (((Boolean) CommentInputCacheShopSceneFixSettings.LIZ.getValue()).booleanValue()) {
                CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
                if (commentRootLJIIJJI != null) {
                    str2 = commentRootLJIIJJI.LIZIZ;
                } else {
                    str2 = null;
                }
                interfaceC1052210dNY.setInputContent(c1055180dSLLIZ.ZN(strLJII, strValueOf, !Intrinsics.areEqual(str2, "1201")));
            } else {
                if (strValueOf == null || strValueOf.length() == 0) {
                    CommentRoot<?> commentRootLJIIJJI2 = this.c.LJIIJJI();
                    if (commentRootLJIIJJI2 != null) {
                        str = commentRootLJIIJJI2.LIZIZ;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, "1201")) {
                        strValueOf = String.valueOf(this.c.LJII());
                    }
                }
                interfaceC1052210dNY.setInputContent(c1055180dSLLIZ.ZN(strLJII, strValueOf, true));
            }
        } else {
            interfaceC1052210dNY.setInputContent(new InputContent());
        }
        CommentInputParam commentInputParam = this.c.h;
        if (commentInputParam != null && commentInputParam.LJIILJJIL != null) {
            if (commentInputParam != null) {
                inputContent = commentInputParam.LJIILJJIL;
            }
            interfaceC1052210dNY.setInputContent(inputContent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0dPI] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0dS4] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0dS1] */
    public C1054990dS2(final C1055130dSG managerContext, String tag) {
        super(managerContext, tag);
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.f = new ArrayList();
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "KeyBoardPresenter_<init>_mHandler");
        InterfaceC1055400dSh interfaceC1055400dSh = new InterfaceC1055400dSh() { // from class: X.0dS3
            @Override // X.InterfaceC1055400dSh
            public final InterfaceC1052210dNY U31() {
                return this.LJIIJ();
            }

            @Override // X.InterfaceC1055400dSh
            public final Fragment nr0() {
                return this.LJIIIZ();
            }

            @Override // X.InterfaceC1055400dSh
            public final void updateViewWhenPreload() {
                InterfaceC1052210dNY interfaceC1052210dNYLJIIJ = this.LJIIJ();
                if (interfaceC1052210dNYLJIIJ != null) {
                    interfaceC1052210dNYLJIIJ.updateViewWhenPreload();
                }
            }

            @Override // X.InterfaceC1055400dSh
            public final void hy(OnKeyBoardService keyBoardServices) {
                Intrinsics.checkNotNullParameter(keyBoardServices, "keyBoardServices");
                ((ArrayList) this.f).remove(keyBoardServices);
            }

            @Override // X.InterfaceC1055400dSh
            public final void PL0(OnKeyBoardService keyBoardServices) {
                Intrinsics.checkNotNullParameter(keyBoardServices, "keyBoardServices");
                if (!((ArrayList) this.f).contains(keyBoardServices)) {
                    ((ArrayList) this.f).add(keyBoardServices);
                }
            }

            @Override // X.InterfaceC1055400dSh
            public final void K7(CommentMobParameters commentMobParameters) {
                if (!this.isViewValid()) {
                    return;
                }
                C1052230dNa.LIZJ("hideKeyBoardDialog");
                InterfaceC1052210dNY interfaceC1052210dNYLJIIJ = this.LJIIJ();
                if (interfaceC1052210dNYLJIIJ != null) {
                    try {
                        interfaceC1052210dNYLJIIJ.hide(commentMobParameters);
                    } catch (IllegalStateException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.com66.pre.KeyBoardPresenter$1", "hideKeyBoardDialog", "java/lang/IllegalStateException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // X.InterfaceC1055400dSh
            public final KeyboardFragment cU0(C1055300dSX param) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                String str;
                CommentPublishScene commentPublishScene;
                CommentInputParam commentInputParam;
                Intrinsics.checkNotNullParameter(param, "param");
                C1054990dS2 c1054990dS2 = this;
                c1054990dS2.getClass();
                C1055130dSG c1055130dSG = c1054990dS2.c;
                C1055080dSB c1055080dSB = new C1055080dSB(KeyboardTag.EVALUATE, R.id.d_s_res_0x7f0a205e, R.layout.__res_0x7f0d044e, R.id.d_r);
                c1055080dSB.LJIIIIZZ = Integer.valueOf(R.id.eaf);
                String str2 = null;
                if (c1055130dSG != null && (commentInputParam = c1055130dSG.h) != null) {
                    str = commentInputParam.LJIIIZ;
                } else {
                    str = null;
                }
                c1055080dSB.LJIIIZ = StringExtKt.isNotNullOrEmpty(str);
                c1055080dSB.LJII = false;
                Bundle bundle = new Bundle();
                C1055230dSQ.LJ(bundle, param, false);
                c1055080dSB.LJFF = bundle;
                KeyboardFragment keyboardFragmentLIZ = C1058430dXa.LIZ(c1054990dS2.c.b, c1055080dSB, PortraitEvaluationKeyboardFragmentPanel.class);
                C1055060dS9.LIZIZ(keyboardFragmentLIZ, c1055080dSB.LJFF);
                KeyboardFragmentPanel keyboardFragmentPanel = keyboardFragmentLIZ.k;
                Intrinsics.checkNotNull(keyboardFragmentPanel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitEvaluationKeyboardFragmentPanel");
                CommentKeyboardFragmentPanel commentKeyboardFragmentPanel = (CommentKeyboardFragmentPanel) keyboardFragmentPanel;
                commentKeyboardFragmentPanel.setCommentHostAwemePlayerDelegate(c1054990dS2.c.c);
                commentKeyboardFragmentPanel.setOnEmojiActionListener(c1054990dS2.i);
                commentKeyboardFragmentPanel.setOnKeyboardActionListener(c1054990dS2.k);
                commentKeyboardFragmentPanel.setOnDialogFragmentDismissListener(c1054990dS2.j);
                commentKeyboardFragmentPanel.setGroup(c1054990dS2.c.LJIIJJI());
                CommentInputParam commentInputParam2 = c1054990dS2.c.h;
                if (commentInputParam2 == null || (commentPublishScene = commentInputParam2.LIZLLL) == null) {
                    commentPublishScene = CommentPublishScene.UNKNOWN;
                }
                commentKeyboardFragmentPanel.setPublishScene(commentPublishScene);
                C1054510dRG c1054510dRGLJIIIZ = c1054990dS2.c.LJIIIZ();
                if (c1054510dRGLJIIIZ != null) {
                    str2 = c1054510dRGLJIIIZ.LIZ;
                }
                commentKeyboardFragmentPanel.setEnterFrom(str2);
                commentKeyboardFragmentPanel.setCommentInputManager(c1054990dS2.c.l);
                c1054990dS2.LJIILIIL(commentKeyboardFragmentPanel);
                return keyboardFragmentLIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:135:0x02f3  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x03e5 A[Catch: IllegalStateException -> 0x0400, TryCatch #1 {IllegalStateException -> 0x0400, blocks: (B:176:0x03d4, B:178:0x03e5), top: B:197:0x03d4 }] */
            /* JADX WARN: Removed duplicated region for block: B:179:0x03e8  */
            /* JADX WARN: Type inference failed for: r3v2, types: [X.0dS2, X.0dSV] */
            /* JADX WARN: Type inference failed for: r4v10, types: [X.0dNY] */
            /* JADX WARN: Type inference failed for: r4v22, types: [X.0dNY] */
            /* JADX WARN: Type inference failed for: r4v34 */
            /* JADX WARN: Type inference failed for: r4v35 */
            /* JADX WARN: Type inference failed for: r4v36 */
            /* JADX WARN: Type inference failed for: r4v37 */
            @Override // X.InterfaceC1055400dSh
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void bI(X.C1055300dSX r27) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                /*
                    Method dump skipped, instructions count: 1117
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1055000dS3.bI(X.0dSX):void");
            }
        };
        LJIIIIZZ(InterfaceC1055400dSh.class, interfaceC1055400dSh);
        managerContext.C = interfaceC1055400dSh;
        this.i = new InterfaceC1061150dby() { // from class: X.0dPI
            @Override // X.InterfaceC1061150dby
            public final void LIZIZ(Long l, String str) {
                String str2;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C1054510dRG c1054510dRGLJIIIZ = managerContext.LJIIIZ();
                if (c1054510dRGLJIIIZ != null) {
                    str2 = c1054510dRGLJIIIZ.LIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder.appendParam("tab_name", str);
                eventMapBuilderNewBuilder.appendParam("emoji_set_id", l);
                C1053220dPB.LIZ(eventMapBuilderNewBuilder, managerContext, SupportedCmtTrackChainEvents.SHOW_EMOJI_BOARD);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_emoji_board", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.KeyBoardPresenter", "com.ss.android.ugc.aweme.comment.commentinputmanager.presenter.KeyBoardPresenter$mEmojiActionListener$1", "onShowEmojiPanel", "(Ljava/lang/String;Ljava/lang/Long;)V", "0");
            }

            @Override // X.InterfaceC1061150dby
            public final void LIZ(String str, CharSequence charSequence, String str2, int i, LogPbBean logPbBean) {
                this.LJIILJJIL(false, str, charSequence, str2, i, logPbBean);
            }

            @Override // X.InterfaceC1061150dby
            public final void LIZJ(String str, CharSequence charSequence, String str2, int i, LogPbBean logPbBean) {
                if (TextUtils.equals(str, "recommend") || TextUtils.equals(str, "search")) {
                    this.LJIILJJIL(true, str, charSequence, str2, i, logPbBean);
                }
            }
        };
        this.j = new InterfaceC1058700dY1() { // from class: X.0dS4
            @Override // X.InterfaceC1058700dY1
            public final void LIZ(int[] location) {
                Intrinsics.checkNotNullParameter(location, "location");
                Iterator it = ((ArrayList) this.f).iterator();
                while (it.hasNext()) {
                    ((OnKeyBoardService) it.next()).LJFF(location);
                }
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZLLL(boolean z) {
                Iterator<OnKeyBoardService> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().onKeyboardFullscreenChange(z);
                }
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZIZ(CommentMobParameters commentMobParameters) {
                FragmentActivity fragmentActivity = managerContext.b;
                Intrinsics.checkNotNull(fragmentActivity);
                C1053820dQ9 c1053820dQ9LIZ = C1053800dQ7.LIZ(fragmentActivity);
                if (c1053820dQ9LIZ.f) {
                    c1053820dQ9LIZ.c = System.currentTimeMillis();
                }
                c1053820dQ9LIZ.f = false;
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(true);
                List<OnKeyBoardService> list = this.f;
                C1055130dSG c1055130dSG = managerContext;
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((OnKeyBoardService) it.next()).LJ(c1055130dSG.f2862m, commentMobParameters);
                }
                managerContext.f2862m = false;
                DanmakuMarkHelper.LIZ();
            }

            @Override // X.InterfaceC1058700dY1
            public final void LIZJ(InputContent inputContent, CommentMobParameters commentMobParameters) {
                boolean z;
                InterfaceC1049520dJD interfaceC1049520dJD;
                InterfaceC1055610dT2 interfaceC1055610dT2LJI;
                String cid;
                if (inputContent != null && !inputContent.LIZJ()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (inputContent != null && (interfaceC1055610dT2LJI = managerContext.LJI()) != null) {
                    String strLJII = managerContext.LJII();
                    Comment commentLJIIJ = managerContext.LJIIJ();
                    if (commentLJIIJ != null) {
                        cid = commentLJIIJ.getCid();
                    } else {
                        cid = null;
                    }
                    interfaceC1055610dT2LJI.DR0(inputContent, strLJII, cid);
                }
                Iterator<OnKeyBoardService> it = this.f.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(Boolean.valueOf(z2), commentMobParameters);
                }
                if (z2 && (interfaceC1049520dJD = managerContext.l) != null) {
                    interfaceC1049520dJD.p5(true);
                }
                FamiliarFeedService.INSTANCE.getFamiliarStoryService().LIZLLL(false);
            }
        };
        this.k = new InterfaceC1055700dTB(this) { // from class: X.0dS1
            public final int LIZ;
            public final /* synthetic */ C1054990dS2 LIZJ;

            @Override // X.InterfaceC1055700dTB
            public final void LJ() {
            }

            @Override // X.InterfaceC1055700dTB
            public final int LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZIZ(String str) {
                Iterator it = ((ArrayList) this.LIZJ.f).iterator();
                while (it.hasNext()) {
                    ((OnKeyBoardService) it.next()).LIZJ(str);
                }
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZLLL(ClickPublishParams clickPublishParams) {
                Intrinsics.checkNotNullParameter(clickPublishParams, "clickPublishParams");
                Iterator it = ((ArrayList) this.LIZJ.f).iterator();
                while (it.hasNext()) {
                    ((OnKeyBoardService) it.next()).onClickPublishInternal(clickPublishParams);
                }
            }

            @Override // X.InterfaceC1055700dTB
            public final void Oa(boolean z) {
                Iterator<OnKeyBoardService> it = this.LIZJ.f.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(z);
                }
            }

            @Override // X.InterfaceC1055700dTB
            public final void LIZJ(String str) {
                String str2;
                int awemeType;
                String uid;
                String str3;
                CommentRoot<?> commentRootLJIIJJI = this.LIZIZ.LJIIJJI();
                if (commentRootLJIIJJI != null) {
                    C1055130dSG c1055130dSG = this.LIZIZ;
                    C1054510dRG c1054510dRGLJIIIZ = c1055130dSG.LJIIIZ();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", str);
                    String requestId = null;
                    if (c1054510dRGLJIIIZ != null) {
                        str2 = c1054510dRGLJIIIZ.LIZ;
                    } else {
                        str2 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder.appendParam("group_id", commentRootLJIIJJI.LIZ);
                    Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
                    if (awemeLIZIZ != null) {
                        awemeType = awemeLIZIZ.getAwemeType();
                    } else {
                        awemeType = -2;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    User userLIZIZ = commentRootLJIIJJI.LIZIZ();
                    if (userLIZIZ != null) {
                        uid = userLIZIZ.getUid();
                    } else {
                        uid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", uid);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055130dSG, SupportedCmtTrackChainEvents.SEARCH_COMMENT_AT);
                    if (c1054510dRGLJIIIZ != null) {
                        str3 = c1054510dRGLJIIIZ.LIZ;
                    } else {
                        str3 = null;
                    }
                    if (C16EO.LJJJJIZL(str3) && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI);
                        if (awemeLIZIZ2 != null) {
                            requestId = awemeLIZIZ2.getRequestId();
                        }
                        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
                        TrackerAttributionWrapper.LJ("search_comment_at", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchCommentAtMob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/param/CommentInputMobParam;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION, C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()));
                        return;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_comment_at", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendSearchCommentAtMob", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/root/CommentRoot;Lcom/ss/android/ugc/aweme/comment/param/CommentInputMobParam;Lcom/ss/android/ugc/aweme/comment/statistics/ICommentTrackNode;)V", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJFF(CommentMobParameters commentMobParameters) {
                EditText editText;
                String str;
                MentionEditText mentionEditText;
                C1054990dS2 c1054990dS2 = this.LIZJ;
                c1054990dS2.getClass();
                C1053310dPK c1053310dPK = new C1053310dPK();
                c1053310dPK.LJIIIIZZ = "enter_emoji_board";
                if (commentMobParameters != null) {
                    if (commentMobParameters.getEmojiToKeyboardMethod() != null) {
                        String emojiToKeyboardMethod = commentMobParameters.getEmojiToKeyboardMethod();
                        if (emojiToKeyboardMethod == null) {
                            emojiToKeyboardMethod = "";
                        }
                        c1053310dPK.LIZ = emojiToKeyboardMethod;
                    } else if (!TextUtils.isEmpty(commentMobParameters.getClickType())) {
                        String clickType = commentMobParameters.getClickType();
                        Intrinsics.checkNotNullParameter(clickType, "clickType");
                        c1053310dPK.LIZ = clickType;
                    }
                }
                InterfaceC1055490dSq interfaceC1055490dSq = c1054990dS2.c.x;
                if (interfaceC1055490dSq != null) {
                    editText = interfaceC1055490dSq.getEditText();
                } else {
                    editText = null;
                }
                if ((editText instanceof MentionEditText) && (mentionEditText = (MentionEditText) editText) != null) {
                    c1053310dPK.LJIIIZ = CommentHelper.LIZLLL(c1054990dS2.c.getContext(), String.valueOf(mentionEditText.getText()), mentionEditText.getTextExtraStructList());
                }
                C1054510dRG c1054510dRGLJIIIZ = c1054990dS2.c.LJIIIZ();
                if (c1054510dRGLJIIIZ != null) {
                    str = c1054510dRGLJIIIZ.LIZ;
                } else {
                    str = null;
                }
                CommentStatisticsPart2.LIZJ(str, c1054990dS2.c.LJIIJJI(), null, c1054990dS2.c.k, new CommentMobParameters(c1053310dPK));
                Iterator it = ((ArrayList) this.LIZJ.f).iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJI(C1055020dS5 params) {
                String str;
                C1055130dSG c1055130dSG;
                String str2;
                String str3;
                String str4;
                String uid;
                int awemeType;
                String str5;
                String folderId;
                String str6;
                String str7;
                String requestId;
                int size;
                int length;
                String desc;
                List<ImageUrlStruct> list;
                Aweme awemeLIZIZ;
                User userLIZIZ;
                Intrinsics.checkNotNullParameter(params, "params");
                if (TextUtils.isEmpty(params.LIZ)) {
                    str = "input";
                } else {
                    str = params.LIZ;
                }
                params.LIZ = str;
                C1055130dSG c1055130dSG2 = this.LIZIZ;
                params.LJIIIIZZ = c1055130dSG2;
                if (c1055130dSG2.LJIIJJI() != null && (c1055130dSG = params.LJIIIIZZ) != null) {
                    C1054510dRG c1054510dRGLJIIIZ = c1055130dSG.LJIIIZ();
                    CommentRoot<?> commentRootLJIIJJI = c1055130dSG.LJIIJJI();
                    boolean zAreEqual = Intrinsics.areEqual(c1055130dSG.f2863t, Boolean.TRUE);
                    FeedLiveShareParams feedLiveShareParams = c1055130dSG.k;
                    if (params.LJ != null && params.LJFF != null) {
                        AtFriendLogPbManager value = AtFriendLogPbManager.LIZIZ.getValue();
                        String uid2 = params.LJFF.getUid();
                        if (uid2 == null) {
                            uid2 = "";
                        }
                        String strLIZ = value.LIZ(uid2, params.LJ);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        String str8 = null;
                        if (c1054510dRGLJIIIZ != null) {
                            str2 = c1054510dRGLJIIIZ.LIZ;
                        } else {
                            str2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        if (c1054510dRGLJIIIZ != null) {
                            str3 = c1054510dRGLJIIIZ.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
                        eventMapBuilderNewBuilder.appendParam("input_text_length", params.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("user_text_length", params.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("rank", params.LIZLLL);
                        eventMapBuilderNewBuilder.appendParam("search_keyword", params.LJ);
                        eventMapBuilderNewBuilder.appendParam("enter_method", params.LIZ);
                        eventMapBuilderNewBuilder.appendParam("to_user_id", params.LJFF.getUid());
                        if (commentRootLJIIJJI != null) {
                            str4 = commentRootLJIIJJI.LIZ;
                        } else {
                            str4 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", str4);
                        eventMapBuilderNewBuilder.appendParam("impr_id", strLIZ);
                        eventMapBuilderNewBuilder.appendParam("relation_tag", params.LJFF.getFollowStatus());
                        eventMapBuilderNewBuilder.appendParam("impr_position", params.LJII);
                        if (commentRootLJIIJJI != null && (userLIZIZ = commentRootLJIIJJI.LIZIZ()) != null) {
                            uid = userLIZIZ.getUid();
                        } else {
                            uid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid);
                        if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null) {
                            awemeType = awemeLIZIZ.getAwemeType();
                        } else {
                            awemeType = 0;
                        }
                        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                        if (feedLiveShareParams != null) {
                            if (!TextUtils.isEmpty(feedLiveShareParams.getWatchType())) {
                                eventMapBuilderNewBuilder.appendParam("watch_type", feedLiveShareParams.getWatchType());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getRoomId())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_room_id", feedLiveShareParams.getRoomId());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getAnchorId())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_anchor_id", feedLiveShareParams.getAnchorId());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getPrivacyStatus())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_privacy_status", feedLiveShareParams.getPrivacyStatus());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayUserType())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_user_type", feedLiveShareParams.getCoPlayUserType());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayBelongUserType())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_belong_user_type", feedLiveShareParams.getCoPlayBelongUserType());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getCoPlayOperateUser())) {
                                eventMapBuilderNewBuilder.appendParam("co_play_operate_user", feedLiveShareParams.getCoPlayOperateUser());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getTabName())) {
                                eventMapBuilderNewBuilder.appendParam("tab_name", feedLiveShareParams.getTabName());
                            }
                            if (!TextUtils.isEmpty(feedLiveShareParams.getEnterFrom())) {
                                eventMapBuilderNewBuilder.appendParam("enter_from", feedLiveShareParams.getEnterFrom());
                            }
                        }
                        if (commentRootLJIIJJI != null && C1052020dNF.LJIILJJIL(commentRootLJIIJJI)) {
                            Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI);
                            if (awemeLIZIZ2 != null) {
                                folderId = awemeLIZIZ2.getFolderId();
                            } else {
                                folderId = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("folder_id", folderId);
                            if (awemeLIZIZ2 != null && awemeLIZIZ2.isStory()) {
                                if (awemeLIZIZ2.getAwemeType() == 0) {
                                    str6 = "fast_video";
                                } else {
                                    str6 = "fast_photo";
                                }
                            } else {
                                str6 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("fast_type", str6);
                            eventMapBuilderNewBuilder.appendParam("search_id", params.LJI);
                            if (C21629519e6.LJJJIL(awemeLIZIZ2)) {
                                if (awemeLIZIZ2 != null && (list = awemeLIZIZ2.images) != null) {
                                    size = list.size();
                                } else {
                                    size = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("pic_cnt", size);
                                if (awemeLIZIZ2 != null && (desc = awemeLIZIZ2.getDesc()) != null) {
                                    length = desc.length();
                                } else {
                                    length = 0;
                                }
                                eventMapBuilderNewBuilder.appendParam("text_length", length);
                            }
                            if (c1054510dRGLJIIIZ != null) {
                                str7 = c1054510dRGLJIIIZ.LIZ;
                            } else {
                                str7 = null;
                            }
                            if (C16EO.LJJJJIZL(str7)) {
                                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                                if (awemeLIZIZ2 != null) {
                                    requestId = awemeLIZIZ2.getRequestId();
                                } else {
                                    requestId = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
                            }
                        }
                        if (zAreEqual) {
                            eventMapBuilderNewBuilder.appendParam("is_fullpage", zAreEqual ? 1 : 0);
                        }
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        C1053220dPB.LIZ(eventMapBuilderNewBuilder, c1055130dSG, SupportedCmtTrackChainEvents.ADD_COMMENT_AT);
                        ITrackContext[] iTrackContextArr = new ITrackContext[2];
                        if (c1054510dRGLJIIIZ != null) {
                            str5 = c1054510dRGLJIIIZ.LIZ;
                        } else {
                            str5 = null;
                        }
                        iTrackContextArr[0] = new C1056030dTi(str5);
                        iTrackContextArr[1] = new C1055650dT6(commentRootLJIIJJI);
                        C1053220dPB.LIZLLL(eventMapBuilderNewBuilder, "add_comment_at", CollectionsKt__CollectionsKt.listOf((Object[]) iTrackContextArr));
                        if (c1054510dRGLJIIIZ != null) {
                            str8 = c1054510dRGLJIIIZ.LIZ;
                        }
                        if (C16EO.LJJJJIZL(str8)) {
                            TrackerAttributionWrapper.LJ("add_comment_at", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendAddCommentAtMob", "(Lcom/ss/android/ugc/aweme/social/at/model/MentionInput4I18nParams;)V", ProfileManager.VERSION, C16EO.LJJJJLL(eventMapBuilderNewBuilder.builder()));
                        } else {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_comment_at", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart1", "sendAddCommentAtMob", "(Lcom/ss/android/ugc/aweme/social/at/model/MentionInput4I18nParams;)V", ProfileManager.VERSION);
                        }
                    }
                }
            }

            {
                int iIntValue;
                this.LIZJ = this;
                Integer num = this.LIZIZ.r;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                this.LIZ = iIntValue;
            }

            @Override // X.InterfaceC1055700dTB
            public final void LJII(int i, String str) {
                Iterator<OnKeyBoardService> it = this.LIZJ.f.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(i, str);
                }
            }
        };
    }

    public final void LJIILJJIL(boolean z, String str, CharSequence charSequence, String str2, int i, LogPbBean logPbBean) {
        String string;
        String uid;
        User userLIZIZ;
        if (charSequence != null) {
            string = charSequence.toString();
        } else {
            string = "";
        }
        CommentRoot<?> commentRootLJIIJJI = this.c.LJIIJJI();
        String str3 = null;
        if (commentRootLJIIJJI != null && (userLIZIZ = commentRootLJIIJJI.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        String strLJII = this.c.LJII();
        if (z) {
            C1054510dRG c1054510dRGLJIIIZ = this.c.LJIIIZ();
            if (c1054510dRGLJIIIZ != null) {
                str3 = c1054510dRGLJIIIZ.LIZ;
            }
            C1055130dSG c1055130dSG = this.c;
            EventMapBuilder eventMapBuilderLIZ = C1061260dc9.LIZ(new C1061270dcA(str, strLJII, uid, string, str2, i, logPbBean, str3, c1055130dSG));
            C1053220dPB.LIZ(eventMapBuilderLIZ, c1055130dSG, SupportedCmtTrackChainEvents.SHOW_COMMENT_EMOJI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_emoji", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "sendShowEmojiEvent", "(Lcom/ss/android/ugc/aweme/comment/statistics/ShowEmojiMobParams;)V", ProfileManager.VERSION);
            return;
        }
        C1054510dRG c1054510dRGLJIIIZ2 = this.c.LJIIIZ();
        if (c1054510dRGLJIIIZ2 != null) {
            str3 = c1054510dRGLJIIIZ2.LIZ;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_emoji", C1061260dc9.LIZ(new C1061270dcA(str, strLJII, uid, string, str2, i, logPbBean, str3, null)).builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "sendClickEmojiEvent", "(Lcom/ss/android/ugc/aweme/comment/statistics/ShowEmojiMobParams;)V", ProfileManager.VERSION);
    }
}
