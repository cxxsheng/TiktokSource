package X;

import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0naU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444630naU {
    public static final RoomCreateInfo.BlockDetail LIZ(RoomCreateInfo roomCreateInfo, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(roomCreateInfo, "<this>");
        List<RoomCreateInfo.BlockDetail> list = roomCreateInfo.I;
        Object obj = null;
        if (list == null || liveMode == null) {
            return null;
        }
        int i = C1134104Oy.LIZ[liveMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return null;
                        }
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((RoomCreateInfo.BlockDetail) next).a == RoomCreateInfo.LiveTabEnum.MediaTab.getValue()) {
                                obj = next;
                                break;
                            }
                        }
                        return (RoomCreateInfo.BlockDetail) obj;
                    }
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (((RoomCreateInfo.BlockDetail) next2).a == RoomCreateInfo.LiveTabEnum.ThirdPartyTab.getValue()) {
                            obj = next2;
                            break;
                        }
                    }
                    return (RoomCreateInfo.BlockDetail) obj;
                }
                Iterator<T> it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next3 = it3.next();
                    if (((RoomCreateInfo.BlockDetail) next3).a == RoomCreateInfo.LiveTabEnum.ScreenShotTab.getValue()) {
                        obj = next3;
                        break;
                    }
                }
                return (RoomCreateInfo.BlockDetail) obj;
            }
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next4 = it4.next();
                if (((RoomCreateInfo.BlockDetail) next4).a == RoomCreateInfo.LiveTabEnum.AudioTab.getValue()) {
                    obj = next4;
                    break;
                }
            }
            return (RoomCreateInfo.BlockDetail) obj;
        }
        Iterator<T> it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next5 = it5.next();
            if (((RoomCreateInfo.BlockDetail) next5).a == RoomCreateInfo.LiveTabEnum.NormalTab.getValue()) {
                obj = next5;
                break;
            }
        }
        return (RoomCreateInfo.BlockDetail) obj;
    }
}
