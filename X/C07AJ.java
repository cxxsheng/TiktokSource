package X;

import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.android.live.user.monitor.DataType;
import com.bytedance.android.live.user.monitor.EndType;
import com.bytedance.android.live.user.monitor.UserMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AJ {
    public static final /* synthetic */ int LIZJ = 0;
    public final UserMonitor LIZ;
    public final Map<String, String> LIZIZ = new LinkedHashMap();

    public final void LIZ(EndType endType) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        DataType dataType = DataType.EndType;
        LIZIZ(dataType, endType.getKey());
        LIZIZ(dataType, Long.valueOf(System.currentTimeMillis()));
        UserMonitor userMonitor = this.LIZ;
        userMonitor.getClass();
        String string = this.LIZIZ.toString();
        UserMonitor.LIZ(string);
        if (userMonitor.LIZIZ == null) {
            userMonitor.LIZIZ = new ArrayList();
        }
        List<String> list = userMonitor.LIZIZ;
        if (list != null) {
            ((ArrayList) list).add(string);
        }
        List<String> list2 = userMonitor.LIZIZ;
        if (list2 != null && ((ArrayList) list2).size() >= 4) {
            userMonitor.LJ(false);
        }
    }

    public final void LIZIZ(DataType dataType, Object obj) {
        String str;
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        if (obj instanceof Boolean) {
            String key = dataType.getKey();
            C07AP c07ap = DataType.Companion;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            c07ap.getClass();
            if (zBooleanValue) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            this.LIZIZ.put(key, str);
            return;
        }
        if (obj instanceof Number) {
            this.LIZIZ.put(dataType.getKey(), obj.toString());
        } else if (obj instanceof String) {
            this.LIZIZ.put(dataType.getKey(), obj);
        } else if (obj == null) {
            this.LIZIZ.put(dataType.getKey(), "");
        } else {
            this.LIZIZ.put(dataType.getKey(), obj.toString());
        }
    }

    public C07AJ(UserMonitor userMonitor, UpdateUserReason updateUserReason, Room room) {
        this.LIZ = userMonitor;
    }
}
