package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587480rIt extends AbstractC1587520rIx<InterfaceC2498009jr> implements InterfaceC1587490rIu {
    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        IText displayText;
        ICommonMessageData baseMessage;
        T t2 = this.LIZIZ;
        if (t2 != 0 && (baseMessage = t2.getBaseMessage()) != null) {
            displayText = baseMessage.getDisplayText();
        } else {
            displayText = null;
        }
        Spannable spannableLJII = C1596160rWt.LJII(displayText, "", false);
        Intrinsics.checkNotNullExpressionValue(spannableLJII, "parsePatternAndGetSpannable(...)");
        return spannableLJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1587480rIt(InterfaceC2498009jr message) {
        super(message, 0);
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC1587490rIu
    public final void LIZ(IBaseUser user, ReportObject report, boolean z) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(report, "report");
        LJJIL("text_user");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        userProfileEvent.setClickUserPosition("anchor_public_screen_helper_ai_msg_user");
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
