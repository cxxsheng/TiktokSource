package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295550BbS {
    public static final void LIZ(String uid, boolean z) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<LinkPlayerInfo> listLIZ;
        String str;
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null && (linkUserInfoCenter = interfaceC314030CCoLIZ.getLinkUserInfoCenter()) != null && (listLIZ = KotlinTypeUtilsKt.LIZ(linkUserInfoCenter.LIZ())) != null) {
            boolean z2 = true;
            if (!listLIZ.isEmpty()) {
                for (LinkPlayerInfo linkPlayerInfo : listLIZ) {
                    IBaseUser user = linkPlayerInfo.getUser();
                    if (user != null && Intrinsics.areEqual(uid, user.getIdString())) {
                        InterfaceC314030CCo.LJIIIZ.getClass();
                        InterfaceC314030CCo interfaceC314030CCoLIZ2 = C313870CBy.LIZ();
                        if (interfaceC314030CCoLIZ2 != null) {
                            interfaceC314030CCoLIZ2.accept(user);
                            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                            String idString = user.getIdString();
                            if (z) {
                                str = "anchor";
                            } else {
                                str = "administrator";
                            }
                            List<KtvMusic> list = linkPlayerInfo.songList;
                            WaitingListUserInfo waitingListUserInfo = linkPlayerInfo.waitingListUserInfo;
                            if (waitingListUserInfo == null || TextUtils.isEmpty(waitingListUserInfo.applyReason)) {
                                z2 = false;
                            }
                            TalkRoomLogUtils.LJJLL(talkRoomLogUtils, idString, str, list, "up_link", z2, null, null, null, null, user.isSubscriber(), Long.valueOf(linkPlayerInfo.getLinkMicPosTagType()), null, 2528);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
