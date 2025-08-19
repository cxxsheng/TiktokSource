package X;

import android.content.Context;
import android.text.Spannable;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.report.ReportObject;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587580rJ3 extends AbstractC1587520rIx<InterfaceC1587830rJS> implements InterfaceC1587490rIu {
    @Override // X.AbstractC1587520rIx
    public Spannable LJFF() {
        return null;
    }

    @Override // X.AbstractC1587520rIx
    public final boolean LJJIJIL(Context context) {
        return false;
    }

    @Override // X.AbstractC1587520rIx
    public final IBaseUser LJJIFFI() {
        return ((InterfaceC1587830rJS) this.LIZIZ).getUser();
    }

    public C1587580rJ3(InterfaceC1587830rJS interfaceC1587830rJS) {
        super(interfaceC1587830rJS, 0);
    }

    @Override // X.AbstractC1587520rIx
    public final void LJIIJ(HashMap<String, String> extra) {
        String str;
        IPublicAreaCommon orInitPublicAreaCommon;
        Map<String, String> trackingParams;
        Intrinsics.checkNotNullParameter(extra, "extra");
        IPublicScreenMessage iPublicScreenMessage = (IPublicScreenMessage) this.LIZIZ;
        if (iPublicScreenMessage == null || (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) == null || (trackingParams = orInitPublicAreaCommon.getTrackingParams()) == null || (str = trackingParams.get("msg_show_type")) == null) {
            str = "public_screen_similar_gather";
        }
        extra.put("msg_show_type", str);
    }

    @Override // X.InterfaceC1587490rIu
    public final void LIZ(IBaseUser user, ReportObject report, boolean z) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(report, "report");
        LJJIL("text_user");
        UserProfileEvent userProfileEvent = new UserProfileEvent(user);
        userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_PUBLIC_SCREEN));
        RxBus.LIZJ().LIZ(userProfileEvent);
    }
}
