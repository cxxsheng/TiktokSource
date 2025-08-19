package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1782806rn {
    @JvmStatic
    public static final void LIZ(C20675715oe builder, LiveShareType shareType, Room room, DataCenter dataCenter) {
        Integer value;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Map mapLIZ = C1796606u1.LIZ(room);
        if (LivePlatformPlayerManager.getCurrentClient() != null && (((value = C1656006Tr.LIZ.getValue()) == null || value.intValue() != 0) && Intrinsics.areEqual(ProfileManager.VERSION, mapLIZ.get("ShareStory")))) {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            builder.getClass();
            builder.LLI = new WeakReference<>(currentClient);
            if (shareType == LiveShareType.SHARE_DIRECT) {
                builder.LJLJJLL = "more";
            } else {
                builder.LJLJJLL = "click_share_button";
            }
        }
        if (C1782906ro.LIZ() && Intrinsics.areEqual(ProfileManager.VERSION, mapLIZ.get("ShareStory")) && dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true) && !C0C7H.LJIIJ().LJIIL()) {
            builder.LJLLJ = true;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() > 0 || (room != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue())) {
            builder.LJLLL = false;
        }
        builder.LJLJJL = String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_method"));
        builder.LJLJL = String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("enter_from_merge"));
        builder.LJLLILLLL = String.valueOf(C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap().get("action_type"));
    }
}
