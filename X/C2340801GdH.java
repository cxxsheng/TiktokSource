package X;

import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.live.controller.LiveLocalLifeControllerProvider;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340801GdH {
    public static int LIZ = -1;
    public static boolean LIZIZ;

    public static void LIZ(int i, int i2, String uniqueKey, boolean z) {
        Object liveSettingValue;
        String string;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveSettingValue = liveService.getLiveSettingValue("live_local_life_clean_screen_enable", Boolean.FALSE)) != null) {
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(liveSettingValue, bool) && LIZ != i) {
                boolean z2 = false;
                if (i2 == 2 && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null && liveLocalLifeViewModelLIZ.ll1()) {
                    if (i != 1 && i != 4) {
                        if (i == 5) {
                            i = 3;
                        }
                    } else {
                        return;
                    }
                }
                LIZ = i;
                Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(uniqueKey);
                if (roomLIZLLL == null || (string = Long.valueOf(roomLIZLLL.getRoomId()).toString()) == null) {
                    string = "";
                }
                IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler = LiveLocalLifeControllerProvider.LIZ(string, uniqueKey).k;
                if (iBaseLiveRoomFunctionHandler != null) {
                    iBaseLiveRoomFunctionHandler.fullDialogHoverStateChange(i, z);
                }
                if (i != 4 && i != 5) {
                    MsgCenter msgCenter = MsgCenter.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("is_open", Boolean.TRUE);
                    msgCenter.LJFF(new C2236861Ca1("event_clear_screen_mode_change", linkedHashMap, null, 4));
                    z2 = true;
                } else {
                    MsgCenter msgCenter2 = MsgCenter.a;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("is_open", bool);
                    msgCenter2.LJFF(new C2236861Ca1("event_clear_screen_mode_change", linkedHashMap2, null, 4));
                }
                LIZIZ = z2;
            }
        }
    }
}
