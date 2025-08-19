package com.bytedance.android.livesdk.interactivity.textmessage.model;

import X.AbstractC1587520rIx;
import X.C076L;
import X.C1577500r2n;
import X.C1586890rHw;
import X.C1587460rIr;
import X.C1587660rJB;
import X.InterfaceC1594020rTR;
import android.text.Spannable;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IBaseInteractivityMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.interactivity.service.model.ICommunityUser;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudioChatTextMessage extends AbstractC1587520rIx<IAudioChatMessage> {
    @Override // X.AbstractC1587520rIx
    public final int LJIJI() {
        return LJJIZ();
    }

    @Override // X.AbstractC1587520rIx
    public final MessageIdentity LJIILL() {
        IBaseInteractivityMessage iBaseInteractivityMessage = (IBaseInteractivityMessage) this.LIZIZ;
        if (iBaseInteractivityMessage != null) {
            return iBaseInteractivityMessage.getMessageIdentity();
        }
        return null;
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
    public final C1586890rHw LJJI() {
        return new C1586890rHw().LIZ(new AudioChatTextMessage$getRenderText$1(this));
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return ((IAudioChatMessage) this.LIZIZ).getUserInfo();
    }

    @Override // X.AbstractC1587520rIx
    public final boolean LIZJ() {
        ICommunityUser iCommunityUser;
        if (LJJIIJZLJL()) {
            IBaseUser iBaseUserLJJIFFI = LJJIFFI();
            if (iBaseUserLJJIFFI == null || (iCommunityUser = (ICommunityUser) iBaseUserLJJIFFI.castToOrNull(ICommunityUser.class)) == null || iCommunityUser.getPublicAreaBadgeInfo() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1587520rIx
    public final Spannable LJ() {
        return C1587660rJB.LJFF(((IAudioChatMessage) this.LIZIZ).getUserInfo(), LJJIZ());
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        Spannable spannableLJFF = C1587660rJB.LJFF(((IAudioChatMessage) this.LIZIZ).getUserInfo(), LJJIZ());
        Intrinsics.checkNotNullExpressionValue(spannableLJFF, "getNameSpannableWithSplit(...)");
        return spannableLJFF;
    }

    public final int LJJIZ() {
        MessageSceneType mSceneType = this.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(mSceneType, "mSceneType");
        C1587460rIr.LIZ(mSceneType);
        return C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
    }

    @Override // X.AbstractC1587520rIx
    public final void LJJIJIIJI() {
        String strLIZLLL;
        if (LJJIFFI() == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(LJJIFFI());
        userProfileEvent.setClickUserPosition("personal_profile");
        userProfileEvent.mSource = "personal_profile";
        userProfileEvent.mReportTypeForLog = "data_card_audience";
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        if (this.LIZIZ != 0) {
            IBaseUser iBaseUserLJJIFFI = LJJIFFI();
            Intrinsics.checkNotNull(iBaseUserLJJIFFI);
            String webcastId = null;
            if (TextUtils.isEmpty(iBaseUserLJJIFFI.getSecUid())) {
                String strLJJII = LJJII();
                String content = ((IAudioChatMessage) this.LIZIZ).getContent();
                long messageId = this.LIZIZ.getMessageId();
                IBaseUser iBaseUserLJJIFFI2 = LJJIFFI();
                if (iBaseUserLJJIFFI2 != null) {
                    webcastId = iBaseUserLJJIFFI2.getWebcastId();
                }
                userProfileEvent.mCommentReportModel = new C076L(strLJJII, content, messageId, 1, webcastId);
            } else {
                IBaseUser iBaseUserLJJIFFI3 = LJJIFFI();
                Intrinsics.checkNotNull(iBaseUserLJJIFFI3);
                String secUid = iBaseUserLJJIFFI3.getSecUid();
                String content2 = ((IAudioChatMessage) this.LIZIZ).getContent();
                long messageId2 = this.LIZIZ.getMessageId();
                IBaseUser iBaseUserLJJIFFI4 = LJJIFFI();
                if (iBaseUserLJJIFFI4 != null) {
                    webcastId = iBaseUserLJJIFFI4.getWebcastId();
                }
                userProfileEvent.mCommentReportModel = new C076L(secUid, content2, messageId2, 1, webcastId);
            }
            C076L c076l = userProfileEvent.mCommentReportModel;
            C1577500r2n c1577500r2n = InterfaceC1594020rTR.LLLII;
            T mMessage = this.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(mMessage, "mMessage");
            c1577500r2n.getClass();
            InterfaceC1594020rTR interfaceC1594020rTRLIZ = C1577500r2n.LIZ(mMessage);
            if (interfaceC1594020rTRLIZ == null || (strLIZLLL = interfaceC1594020rTRLIZ.LIZLLL()) == null) {
                strLIZLLL = "";
            }
            c076l.LJII(strLIZLLL);
        }
        RxBus.LIZJ().LIZ(userProfileEvent);
        LJJIL("default_user");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioChatTextMessage(IAudioChatMessage message, MessageSceneType sceneType) {
        super(message, sceneType, 6);
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
    }
}
