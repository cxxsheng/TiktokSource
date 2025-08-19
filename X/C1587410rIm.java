package X;

import Y.AObjectS323S0100000_32;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IBaseInteractivityMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.entity.DisplayTimeRecorder;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587410rIm extends AbstractC1587520rIx<ICommonChatMessage> implements InterfaceC1587490rIu {
    public boolean LJJIJ;

    @Override // X.AbstractC1587520rIx
    public final int LJIJI() {
        return LJJIZ();
    }

    @Override // X.AbstractC1587520rIx
    public final int LJIIL() {
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff5);
    }

    @Override // X.AbstractC1587520rIx
    public final MessageIdentity LJIILL() {
        T t2 = this.LIZIZ;
        if (t2 == 0) {
            return null;
        }
        return ((IBaseInteractivityMessage) t2).getMessageIdentity();
    }

    @Override // X.AbstractC1587520rIx
    public final IPublicAreaCommon LJJ() {
        T t2 = this.LIZIZ;
        if (t2 != 0) {
            return ((IChatMessage) t2).getCommonArea();
        }
        return super.LJJ();
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return ((ICommonChatMessage) this.LIZIZ).getUserInfo();
    }

    @Override // X.AbstractC1587520rIx
    public final DisplayTimeRecorder LJJIJLIJ() {
        return new DisplayTimeRecorder(this.LIZIZ, new InterfaceC1577550r2s() { // from class: X.0r2M
            @Override // X.InterfaceC1577550r2s
            public final void LIZIZ(C1577320r2V c1577320r2V) {
            }

            @Override // X.InterfaceC1577550r2s
            public final void LIZ(int i) {
                if (i == 1) {
                    C1576360r0x.LIZJ(((ICommonChatMessage) this.LIZ.LIZIZ).isFromOtherIntercomRoom());
                }
            }
        });
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJIILJJIL() {
        super.LJIILJJIL();
        Spannable spannable = this.LJIIIZ;
        C1585130rF6.LIZJ(spannable, (int) UIUtils.dip2Px(C1621630sBy.LJI(), 16.0f));
        this.LJIIIZ = spannable;
        return spannable;
    }

    @Override // X.AbstractC1587520rIx
    public final Long LJIIZILJ() {
        T t2 = this.LIZIZ;
        if (t2 != 0) {
            return Long.valueOf(((ICommonChatMessage) t2).getReceiveTime());
        }
        return 0L;
    }

    public final int LJJIZ() {
        if (((ICommonChatMessage) this.LIZIZ).isFromOtherIntercomRoom()) {
            return C1587660rJB.LIZ(R.color.__res_0x7f061ff9);
        }
        C1587460rIr.LIZ(this.LJIIIIZZ);
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJ() {
        IBaseUser userInfo = ((ICommonChatMessage) this.LIZIZ).getUserInfo();
        String chatContent = ((IChatMessage) this.LIZIZ).getChatContent();
        int iLJJIZ = LJJIZ();
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return C1587660rJB.LIZJ(userInfo, "：", chatContent, iLJJIZ, C1587660rJB.LIZ(R.color.__res_0x7f061ff5), null);
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJIJ() {
        super.LJIILJJIL();
        if (C1414540mnx.LIZ.getValue().booleanValue()) {
            Spannable spannable = this.LJIIIZ;
            UIUtils.dip2Px(C1621630sBy.LJI(), 16.0f);
            C1585130rF6.LIZLLL(spannable);
            this.LJIIIZ = spannable;
        }
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJIIJI() {
        String str;
        if (LJJIFFI() == null) {
            return;
        }
        LIZ(LJJIFFI(), ReportObject.Comment, false);
        if (this.LIZIZ.isFromFirstRequest() || this.LJI) {
            Map<String, String> messageExtra = this.LIZIZ.getMessageExtra();
            if (messageExtra != null && messageExtra.get("history_comment_type") != null) {
                str = messageExtra.get("history_comment_type");
            } else {
                str = "";
            }
            C281420Atl.LIZ(str);
        }
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        TextMessageSpanAction textMessageSpanAction;
        this.LJJIJ = C309320Bxf.LIZ(this.LJ);
        String chatContent = ((IChatMessage) this.LIZIZ).getChatContent();
        if (((ICommonChatMessage) this.LIZIZ).getGiftImage() != null && C1583420rCL.LIZ.getValue().LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(chatContent);
            sb.append(" . ");
            chatContent = StringBuilderCache.release(sb);
        }
        IBaseUser userInfo = ((ICommonChatMessage) this.LIZIZ).getUserInfo();
        int iLJJIZ = LJJIZ();
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        int iLIZ = C1587660rJB.LIZ(R.color.__res_0x7f061ff5);
        if (this.LJJIJ) {
            textMessageSpanAction = TextMessageSpanAction.CHAT_CONTENT;
        } else {
            textMessageSpanAction = null;
        }
        return C1587660rJB.LIZLLL(userInfo, "：", chatContent, iLJJIZ, iLIZ, null, textMessageSpanAction);
    }

    @Override // X.AbstractC1587520rIx
    public final C1586890rHw LJJI() {
        this.LJJIJ = C309320Bxf.LIZ(this.LJ);
        if (((IRichTextMessage) this.LIZIZ).getSelfFakeRichContent() != null) {
            return new C1586890rHw().LIZ(new AObjectS323S0100000_32(this, 24)).LIZ(new AObjectS323S0100000_32(this, 25));
        }
        TextMessageSpanAction textMessageSpanAction = null;
        if (((IChatMessage) this.LIZIZ).getRichText() != null) {
            C1586890rHw c1586890rHwLIZ = PublicScreenRichTextUtilsKt.LIZ((IRichTextMessage) this.LIZIZ, LJIIJJI(), this.LJJIJ, TextMessageSpanAction.CHAT_CONTENT);
            c1586890rHwLIZ.LIZLLL(C1596190rWw.LJII(((ICommonChatMessage) this.LIZIZ).getUserInfo(), null, true, this.LJ));
            return c1586890rHwLIZ;
        }
        C1586890rHw c1586890rHwLIZ2 = new C1586890rHw().LIZ(new AObjectS323S0100000_32(this, 24));
        RenderPiece renderPieceLJFF = C1596190rWw.LJFF(((IChatMessage) this.LIZIZ).getChatContent());
        if (this.LJJIJ) {
            textMessageSpanAction = TextMessageSpanAction.CHAT_CONTENT;
        }
        renderPieceLJFF.setClickAction(textMessageSpanAction);
        c1586890rHwLIZ2.LIZIZ(renderPieceLJFF);
        return c1586890rHwLIZ2;
    }

    @Override // X.AbstractC1587520rIx
    public final boolean LJJIJIL(Context context) {
        if (!C1587450rIq.LIZ.getValue().booleanValue() && this.LJJIJ) {
            return true;
        }
        return super.LJJIJIL(context);
    }

    @Override // X.AbstractC1587520rIx
    public final void LJIIJ(HashMap<String, String> map) {
        IPublicAreaCommon orInitPublicAreaCommon;
        Map<String, String> trackingParams;
        T t2 = this.LIZIZ;
        if (t2 != 0 && (orInitPublicAreaCommon = ((IPublicScreenMessage) t2).getOrInitPublicAreaCommon()) != null && (trackingParams = orInitPublicAreaCommon.getTrackingParams()) != null && trackingParams.containsKey("msg_show_type")) {
            map.put("msg_show_type", trackingParams.get("msg_show_type"));
        }
    }

    public C1587410rIm(ICommonChatMessage iCommonChatMessage, MessageSceneType messageSceneType) {
        super(iCommonChatMessage, messageSceneType, 0);
    }

    @Override // X.InterfaceC1587490rIu
    public final void LIZ(IBaseUser iBaseUser, ReportObject reportObject, boolean z) {
        String str;
        if (LJJIFFI() != null && TextUtils.equals(iBaseUser.getIdString(), LJJIFFI().getIdString())) {
            reportObject = ReportObject.Comment;
        }
        if (z) {
            LJJIL("text_user");
        } else {
            LJJIL("default_user");
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
        userProfileEvent.mSource = "personal_profile";
        userProfileEvent.setClickUserPosition("personal_profile");
        userProfileEvent.mReportTypeForLog = "data_card_audience";
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        if (reportObject == ReportObject.User) {
            str = "at_user";
        } else {
            str = "comment_user";
        }
        userProfileEvent.addProfileShowExtraLog("comment_enter_position", str);
        if (this.LIZIZ != 0) {
            if (TextUtils.isEmpty(iBaseUser.getSecUid())) {
                userProfileEvent.mCommentReportModel = new C076L(LJJII(), ((IChatMessage) this.LIZIZ).getChatContent(), ((ICommonChatMessage) this.LIZIZ).getMessageId(), 1, iBaseUser.getWebcastId());
            } else {
                userProfileEvent.mCommentReportModel = new C076L(iBaseUser.getSecUid(), ((IChatMessage) this.LIZIZ).getChatContent(), ((ICommonChatMessage) this.LIZIZ).getMessageId(), 1, iBaseUser.getWebcastId());
            }
            T t2 = this.LIZIZ;
            C1577500r2n c1577500r2n = InterfaceC1594020rTR.LLLII;
            c1577500r2n.getClass();
            if (C1577500r2n.LIZ(t2) != null) {
                C076L c076l = userProfileEvent.mCommentReportModel;
                T t3 = this.LIZIZ;
                c1577500r2n.getClass();
                c076l.LJII(C1577500r2n.LIZ(t3).LIZLLL());
            }
            if (((ICommonChatMessage) this.LIZIZ).isFromOtherIntercomRoom()) {
                userProfileEvent.setFromOtherIntercomRoom(true);
                userProfileEvent.setIntercomHideUserCard(((ICommonChatMessage) this.LIZIZ).intercomHideUserCard());
            }
        }
        userProfileEvent.mClickFromMessage = this.LIZIZ;
        userProfileEvent.setReportObject(reportObject.name());
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
