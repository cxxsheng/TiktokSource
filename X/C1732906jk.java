package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1732906jk {
    public static final C06K8 LIZ = new SettingKey<C06K8>() { // from class: X.06K9
        {
            new C06K8(false, new ArrayList(), new ArrayList(), new ArrayList());
            new C06K8(false, new ArrayList(), new ArrayList(), new ArrayList());
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZIZ(LiveMode mode) {
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == LiveMode.SCREEN_RECORD) {
            C06K8 c06k8 = LIZ;
            if (c06k8.LIZIZ() && (listLIZLLL = c06k8.LIZLLL()) != null && listLIZLLL.contains("LivePaidPlayerContainer")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(IRoom iRoom, String widget) {
        List<String> listLIZJ;
        IBaseStreamUrl streamUrl;
        String rtmpPullUrl;
        int width;
        int height;
        List<String> listLIZLLL;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (iRoom == null || iRoom.isVsRoom() || iRoom.isMergeVSRoom() || iRoom.isMediaRoom()) {
            return false;
        }
        C06K8 c06k8 = LIZ;
        if (!c06k8.LIZIZ()) {
            return false;
        }
        if (!c06k8.LIZIZ() || iRoom.getLiveRoomMode() != LiveRoomMode.Screenshot.getValue() || (listLIZLLL = c06k8.LIZLLL()) == null || !listLIZLLL.contains(widget)) {
            if (!c06k8.LIZIZ() || iRoom.isGameRoom() != 1 || (listLIZJ = c06k8.LIZJ()) == null || !listLIZJ.contains(widget) || (streamUrl = iRoom.getStreamUrl()) == null || (rtmpPullUrl = streamUrl.getRtmpPullUrl()) == null || !StringsKt__StringsKt.contains$default((CharSequence) rtmpPullUrl, (CharSequence) "/thirdgame/", false, 2, (Object) null) || iRoom.getStreamUrl().getStreamOrientation() != 2) {
                return false;
            }
            IStreamUrlExtra extra = iRoom.getStreamUrl().getExtra();
            if (extra != null) {
                width = extra.getWidth();
            } else {
                width = 0;
            }
            IStreamUrlExtra extra2 = iRoom.getStreamUrl().getExtra();
            if (extra2 != null) {
                height = extra2.getHeight();
            } else {
                height = 0;
            }
            if (width <= height) {
                return false;
            }
        }
        return true;
    }
}
