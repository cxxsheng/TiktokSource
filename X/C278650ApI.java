package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ApI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278650ApI implements InterfaceC947230aeE {
    public final Map<String, String> LIZ;
    public final ILiveLogFilter LIZIZ;

    @Override // X.InterfaceC947230aeE
    public final void getRequestId() {
    }

    @Override // X.InterfaceC947230aeE
    public final String getActionType() {
        String str = this.LIZ.get("action_type");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC947230aeE
    public final String getDistributeSource() {
        ILiveLogFilter iLiveLogFilter = this.LIZIZ;
        if (iLiveLogFilter instanceof IMiddlewarePageFilter) {
            return ((IMiddlewarePageFilter) iLiveLogFilter).getDistributeSource();
        }
        return null;
    }

    @Override // X.InterfaceC947230aeE
    public final String getEnterFromMerge() {
        String str = this.LIZ.get("enter_from_merge");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC947230aeE
    public final String getEnterMethod() {
        String str = this.LIZ.get("enter_method");
        if (str == null) {
            return "";
        }
        return str;
    }

    public C278650ApI(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        Map<String, String> map = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap();
        this.LIZ = map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        this.LIZIZ = filter;
        map.get("enter_from");
        map.get("enter_from_merge");
        map.get("enter_method");
        map.get("action_type");
        if (filter instanceof IMiddlewarePageFilter) {
            ((IMiddlewarePageFilter) filter).getDistributeSource();
        }
    }
}
