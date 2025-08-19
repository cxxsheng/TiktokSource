package X;

import Y.AObjectS323S0100000_32;
import android.content.Context;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IBaseInteractivityMessage;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IPinMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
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
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587400rIl extends AbstractC1587520rIx<IScreenMessage> implements InterfaceC1587490rIu {
    public boolean LJJIJ;

    @Override // X.AbstractC1587520rIx
    public final int LJIIL() {
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff5);
    }

    @Override // X.AbstractC1587520rIx
    public final int LJIJI() {
        C1587460rIr.LIZ(this.LJIIIIZZ);
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }

    @Override // X.AbstractC1587520rIx
    public final IPublicAreaCommon LJJ() {
        T t2 = this.LIZIZ;
        if (t2 != 0) {
            return ((IPublicScreenMessage) t2).getOrInitPublicAreaCommon();
        }
        return super.LJJ();
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return ((IScreenMessage) this.LIZIZ).getUserInfo();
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
    public final void LJJIJIIJI() {
        if (LJJIFFI() == null) {
            return;
        }
        LIZ(LJJIFFI(), ReportObject.Comment, false);
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJ() {
        IBaseUser userInfo = ((IScreenMessage) this.LIZIZ).getUserInfo();
        String chatContent = ((IChatMessage) this.LIZIZ).getChatContent();
        C1587460rIr.LIZ(this.LJIIIIZZ);
        int iLIZ = C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        return C1587660rJB.LIZJ(userInfo, "：", chatContent, iLIZ, C1587660rJB.LIZ(R.color.__res_0x7f061ff5), null);
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        TextMessageSpanAction textMessageSpanAction;
        this.LJJIJ = C309320Bxf.LIZ(this.LJ);
        IBaseUser userInfo = ((IScreenMessage) this.LIZIZ).getUserInfo();
        String chatContent = ((IChatMessage) this.LIZIZ).getChatContent();
        C1587460rIr.LIZ(this.LJIIIIZZ);
        int iLIZ = C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
        MessageSceneType type = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(type, "type");
        int iLIZ2 = C1587660rJB.LIZ(R.color.__res_0x7f061ff5);
        if (this.LJJIJ) {
            textMessageSpanAction = TextMessageSpanAction.CHAT_CONTENT;
        } else {
            textMessageSpanAction = null;
        }
        return C1587660rJB.LIZLLL(userInfo, "：", chatContent, iLIZ, iLIZ2, null, textMessageSpanAction);
    }

    @Override // X.AbstractC1587520rIx
    public final C1586890rHw LJJI() {
        this.LJJIJ = C309320Bxf.LIZ(this.LJ);
        if (((IRichTextMessage) this.LIZIZ).getSelfFakeRichContent() != null) {
            return new C1586890rHw().LIZ(new AObjectS323S0100000_32(this, 26)).LIZ(new AObjectS323S0100000_32(this, 27));
        }
        TextMessageSpanAction textMessageSpanAction = null;
        if (((IChatMessage) this.LIZIZ).getRichText() != null) {
            C1586890rHw c1586890rHwLIZ = PublicScreenRichTextUtilsKt.LIZ((IRichTextMessage) this.LIZIZ, LJIIJJI(), this.LJJIJ, TextMessageSpanAction.CHAT_CONTENT);
            c1586890rHwLIZ.LIZLLL(C1596190rWw.LJII(((IScreenMessage) this.LIZIZ).getUserInfo(), null, true, this.LJ));
            return c1586890rHwLIZ;
        }
        C1586890rHw c1586890rHwLIZ2 = new C1586890rHw().LIZ(new AObjectS323S0100000_32(this, 26));
        RenderPiece renderPieceLJFF = C1596190rWw.LJFF(((IChatMessage) this.LIZIZ).getChatContent());
        if (this.LJJIJ) {
            textMessageSpanAction = TextMessageSpanAction.CHAT_CONTENT;
        }
        renderPieceLJFF.setClickAction(textMessageSpanAction);
        c1586890rHwLIZ2.LIZIZ(renderPieceLJFF);
        return c1586890rHwLIZ2;
    }

    @Override // X.AbstractC1587520rIx
    public final MessageIdentity LJIILL() {
        IBaseUserBase user;
        IBaseUserBase currentUser;
        T t2 = this.LIZIZ;
        if (t2 == 0) {
            return null;
        }
        if (((IBaseInteractivityMessage) t2).getMessageIdentity() != null && new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ADMIN_DANMAKU_LABEL_FIX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (((IScreenMessage) this.LIZIZ).getUserInfo() != null && ((IScreenMessage) this.LIZIZ).getUserInfo().getIdString() != null) {
                String idString = ((IScreenMessage) this.LIZIZ).getUserInfo().getIdString();
                if (ServiceManager.getService(IRoomContextService.class) != null && ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L).getUser() != null) {
                    user = ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(null, 0L).getUser();
                } else {
                    user = null;
                }
                if (ServiceManager.getService(IMiddlewareUserService.class) != null) {
                    currentUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUser();
                } else {
                    currentUser = null;
                }
                if (currentUser != null && (user == null || !TextUtils.equals(currentUser.getIdString(), user.getIdString()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("userInRoomId: ");
                    sb.append(currentUser.getIdString());
                    ALogger.w("ScreenMessageLabel", StringBuilderCache.release(sb));
                    user = currentUser;
                }
                if (idString != null && user != null && TextUtils.equals(idString, user.getIdString())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("senderId:");
                    sb2.append(idString);
                    sb2.append(" userInRoom:");
                    sb2.append(user.getIdString());
                    ALogger.w("ScreenMessageLabel", StringBuilderCache.release(sb2));
                    return ((IBaseInteractivityMessage) this.LIZIZ).getMessageIdentity();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("error! senderId:");
                sb3.append(idString);
                ALogger.e("ScreenMessageLabel", StringBuilderCache.release(sb3));
            }
            return null;
        }
        return ((IBaseInteractivityMessage) this.LIZIZ).getMessageIdentity();
    }

    @Override // X.AbstractC1587520rIx
    public final boolean LJJIJIL(Context context) {
        long messageId;
        String webcastId;
        boolean z;
        if (!C1587450rIq.LIZ.getValue().booleanValue() && this.LJJIJ) {
            return true;
        }
        if (LJJIFFI() == null) {
            return false;
        }
        String strLIZIZ = C1587960rJf.LIZIZ(LJJIFFI());
        T t2 = this.LIZIZ;
        if (t2 == 0) {
            messageId = 0;
        } else {
            messageId = ((IScreenMessage) t2).getMessageId();
        }
        if (LJJIFFI() == null) {
            webcastId = null;
        } else {
            webcastId = LJJIFFI().getWebcastId();
        }
        if (LJJIFFI() != null) {
            LJJIFFI().getIdString();
        }
        if (LJJII() == this.LJFF) {
            z = true;
        } else {
            z = false;
        }
        C1575430qzS c1575430qzS = new C1575430qzS("message", 2, LJJII(), messageId, z, strLIZIZ, webcastId);
        c1575430qzS.LJIIIZ = LJJIFFI();
        C1575390qzO c1575390qzO = new C1575390qzO(strLIZIZ);
        c1575390qzO.LJ = c1575430qzS;
        c1575390qzO.LJIIJJI = OpenInputSource.LongPressMessage;
        c1575430qzS.LIZ(PushMessageHelper.MESSAGE_TYPE, ((IPinMessage) this.LIZIZ).getMessageMethod());
        c1575430qzS.LIZ("is_reply_user_show", "0");
        T t3 = this.LIZIZ;
        if (t3 != 0) {
            c1575430qzS.LJIIJ = t3.isFromOtherIntercomRoom();
            if (((IScreenMessage) this.LIZIZ).getOfficialCommentConfig() != null && ((IScreenMessage) this.LIZIZ).getOfficialCommentConfig().isOfficial()) {
                c1575430qzS.LJIIJJI = true;
            }
        }
        RxBus.LIZJ().LIZ(c1575390qzO);
        return true;
    }

    public C1587400rIl(IScreenMessage iScreenMessage, MessageSceneType messageSceneType) {
        super(iScreenMessage, messageSceneType, 0);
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
        userProfileEvent.mSource = "live_barrage";
        userProfileEvent.setClickUserPosition("personal_profile");
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        if (reportObject == ReportObject.User) {
            str = "at_user";
        } else {
            str = "comment_user";
        }
        userProfileEvent.addProfileShowExtraLog("comment_enter_position", str);
        if (this.LIZIZ != 0) {
            if (TextUtils.isEmpty(iBaseUser.getSecUid())) {
                userProfileEvent.mCommentReportModel = new C076L(LJJII(), ((IChatMessage) this.LIZIZ).getChatContent(), ((IScreenMessage) this.LIZIZ).getMessageId(), 2, iBaseUser.getWebcastId());
            } else {
                userProfileEvent.mCommentReportModel = new C076L(iBaseUser.getSecUid(), ((IChatMessage) this.LIZIZ).getChatContent(), ((IScreenMessage) this.LIZIZ).getMessageId(), 2, iBaseUser.getWebcastId());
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
            userProfileEvent.mClickFromMessage = this.LIZIZ;
        }
        userProfileEvent.setReportObject(reportObject.name());
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
