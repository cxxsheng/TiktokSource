package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1625406Hx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DataCenter dataCenter) {
        Room room = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        }
        if (dataCenter != null) {
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool) && ((room == null || !room.isMediaRoom()) && C1625506Hy.LIZ.getValue().intValue() > 0)) {
                return true;
            }
        }
        return false;
    }
}
