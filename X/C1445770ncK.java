package X;

import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ncK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445770ncK {
    public static final boolean LIZ(RoomCreateInfo roomCreateInfo, LiveMode mode) {
        Intrinsics.checkNotNullParameter(roomCreateInfo, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        RoomCreateInfo.BlockDetail blockDetailLIZIZ = LIZIZ(roomCreateInfo, mode);
        if ((blockDetailLIZIZ != null && blockDetailLIZIZ.b != 0) || roomCreateInfo.o != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(RoomCreateInfo roomCreateInfo, LiveMode mode) {
        boolean z;
        C1463550o50 c1463550o50LIZ;
        Intrinsics.checkNotNullParameter(roomCreateInfo, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        RoomCreateInfo.ActivityBanner activityBanner = roomCreateInfo.H;
        if (activityBanner != null && (c1463550o50LIZ = activityBanner.LIZ(mode)) != null) {
            z = !TextUtils.isEmpty(c1463550o50LIZ.a);
        } else {
            z = false;
        }
        if (roomCreateInfo.H != null && z && LIZ(roomCreateInfo, mode)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(RoomCreateInfo roomCreateInfo, LiveMode mode) {
        List<C1463550o50> listLIZIZ;
        Intrinsics.checkNotNullParameter(roomCreateInfo, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        RoomCreateInfo.ActivityBanner activityBanner = roomCreateInfo.H;
        if (activityBanner != null && (listLIZIZ = activityBanner.LIZIZ(mode)) != null) {
            Iterator<T> it = listLIZIZ.iterator();
            boolean z = false;
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(((C1463550o50) it.next()).a)) {
                    z = true;
                }
            }
            if (z && LIZ(roomCreateInfo, mode)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final RoomCreateInfo.BlockDetail LIZIZ(RoomCreateInfo roomCreateInfo, LiveMode mode) {
        Intrinsics.checkNotNullParameter(roomCreateInfo, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        List<RoomCreateInfo.BlockDetail> list = roomCreateInfo.I;
        Object obj = null;
        if (list == null) {
            return null;
        }
        int i = C1137004Qb.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((RoomCreateInfo.BlockDetail) next).a == RoomCreateInfo.LiveTabEnum.ScreenShotTab.getValue()) {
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
            if (((RoomCreateInfo.BlockDetail) next2).a == RoomCreateInfo.LiveTabEnum.AudioTab.getValue()) {
                obj = next2;
                break;
            }
        }
        return (RoomCreateInfo.BlockDetail) obj;
    }
}
