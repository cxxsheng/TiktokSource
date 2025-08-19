package X;

import Y.ACListenerS23S0300000_22;
import Y.ACListenerS32S0300000_33;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.reply.comment.view.QAStickerContentView;
import com.ss.android.ugc.aweme.sticker.videoQa.QuestionAnswerStickerController;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.QuestionStickerStruct;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1680500tiv extends FrameLayout implements InterfaceC1665500tKj {
    public Aweme a;
    public InteractStickerStruct b;
    public InteractStickerParams c;
    public QuestionAnswerStickerController d;
    public final QAStickerContentView e;
    public boolean f;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final String getEnterFrom() {
        FeedParam feedParam;
        HashMap<String, String> map;
        InteractStickerParams interactStickerParams = this.c;
        if (interactStickerParams != null && (feedParam = interactStickerParams.LJIJ) != null && (map = feedParam.logExtra) != null) {
            return map.get("enter_from");
        }
        return null;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setStyle(int i) {
        if (i >= 0 && i < 3) {
            this.e.setStyle(i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        if (comment.LIZ == 1) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public final void setReplyToCommentData(ReplyToCommentStruct replyToCommentStruct) {
        if (replyToCommentStruct != null) {
            List<ReplyAuthorInfo> list = replyToCommentStruct.authorInfoList;
            long j = replyToCommentStruct.totalReply;
            String str = replyToCommentStruct.commentText;
            if (str == null) {
                str = "";
            }
            boolean z = replyToCommentStruct.commentDeleted;
            LIZIZ(list, j, str, !z, z, replyToCommentStruct.commentAuthorNickname, replyToCommentStruct.commentSticker);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.com4.ConsumeQaCommentStickerView", "com_ss_android_ugc_aweme_sticker_reply_comment_ConsumeQaCommentStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setQuestionData(QuestionStickerStruct questionStickerStruct) {
        String str;
        if (questionStickerStruct != null) {
            List<ReplyAuthorInfo> list = questionStickerStruct.replyAuthorInfoList;
            long j = questionStickerStruct.totalReplyCnt;
            String str2 = questionStickerStruct.questionText;
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            boolean zLIZ = C1680510tiw.LIZ(questionStickerStruct, curUserId);
            QaUserInfo qaUserInfo = questionStickerStruct.questionAuthorInfo;
            UrlModel urlModel = null;
            if (qaUserInfo != null) {
                str = qaUserInfo.authorNickname;
            } else {
                str = null;
            }
            QaCommentStruct qaCommentStruct = questionStickerStruct.questionComment;
            if (qaCommentStruct != null) {
                urlModel = qaCommentStruct.commentSticker;
            }
            LIZIZ(list, j, str2, zLIZ, false, str, urlModel);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1680500tiv(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        QAStickerContentView qAStickerContentView = new QAStickerContentView(context);
        this.e = qAStickerContentView;
        addView(qAStickerContentView);
        qAStickerContentView.setBottomLayoutState(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        gradientDrawable.setAlpha(204);
        float fDip2Px = UIUtils.dip2Px(16.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
        setBackground(gradientDrawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1680500tiv.LIZ(java.lang.String):void");
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = data;
        this.c = interactStickerParams;
        this.a = aweme;
        if (data.getType() == 4) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (z) {
            setReplyToCommentData(data.replyToComment);
        } else if (data.getType() == 26) {
            setQuestionData(data.questionInfo);
        }
        this.d = new QuestionAnswerStickerController();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS32S0300000_33(this, data, this, 8));
        LinearLayout bottomActionLayout = this.e.getBottomActionLayout();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bottomActionLayout, new ACListenerS23S0300000_22(bottomActionLayout, this, data, 12));
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C1338990kq6.LIZJ(this, struct, location, containerPosition, container, i, i2);
        if (getX() < UIUtils.dip2Px(40.0f)) {
            setX(UIUtils.dip2Px(40.0f));
        }
        if (getY() < 0.0f) {
            setY(0.0f);
        }
        if (getY() > (i + containerPosition.LIZLLL) - getHeight()) {
            setY((i2 + containerPosition.LIZLLL) - getHeight());
        }
    }

    public final void LIZIZ(List<ReplyAuthorInfo> list, long j, String str, boolean z, boolean z2, String str2, UrlModel urlModel) {
        boolean z3;
        int i;
        UrlModel urlModel2;
        setVisibility(4);
        QAStickerContentView qAStickerContentView = this.e;
        ArrayList arrayList = new ArrayList();
        if (z && list != null && !list.isEmpty()) {
            for (ReplyAuthorInfo replyAuthorInfo : list) {
                if (arrayList.size() < 4 && (urlModel2 = replyAuthorInfo.avatar) != null) {
                    arrayList.add(new C1680520tix(urlModel2));
                }
            }
            if (list.size() == 1) {
                arrayList.add(new C1680520tix());
            }
        }
        qAStickerContentView.setAvatarImages(arrayList);
        String str3 = "";
        if (j > arrayList.size()) {
            qAStickerContentView.setAvatarRightText(QAStickerContentView.LIZ(j - arrayList.size()));
        } else {
            qAStickerContentView.setAvatarRightText("");
        }
        if (arrayList.size() != 0 && qAStickerContentView.getAvatarListVisibility()) {
            qAStickerContentView.LJII(true);
        } else {
            qAStickerContentView.LJII(false);
        }
        if (str2 != null) {
            str3 = str2;
        }
        String strLJ = qAStickerContentView.LJ(str3);
        UrlModel urlModel3 = null;
        if (!z) {
            strLJ = null;
        }
        qAStickerContentView.setTopText(strLJ);
        if (z2) {
            str = "此评论已被删除";
        } else if (!z) {
            str = qAStickerContentView.getContext().getString(R.string.__res_0x7f1172b2);
        }
        qAStickerContentView.setCommentMsg(str);
        qAStickerContentView.setImportantForAccessibility(1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(qAStickerContentView.getResources().getString(R.string.__res_0x7f110128));
        sb.append(str);
        qAStickerContentView.setContentDescription(StringBuilderCache.release(sb));
        if (z) {
            urlModel3 = urlModel;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z3 = false;
        } else {
            z3 = true;
        }
        qAStickerContentView.LJFF(urlModel3, true, !z3);
        Context context = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZLLL = qAStickerContentView.LIZLLL(context);
        Context context2 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableLIZJ = qAStickerContentView.LIZJ(context2);
        Context context3 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        qAStickerContentView.LJI(qAStickerContentView.LIZIZ(context3), drawableLIZJ, strLIZLLL);
        boolean z4 = !z;
        if (z4) {
            i = 8;
        } else {
            i = 0;
        }
        this.e.getBottomActionLayout().setVisibility(i);
        this.e.getDivider().setVisibility(i);
        if (z4) {
            ViewGroup.LayoutParams layoutParams = this.e.getContainer().getLayoutParams();
            layoutParams.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e.getContainer(), layoutParams);
            this.e.getContainer().setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.e.getContainer().getLayoutParams();
        layoutParams2.width = (int) UIUtils.dip2Px(180.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e.getContainer(), layoutParams2);
        this.e.getContainer().setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
