package X;

import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1759106ny implements InterfaceC1894107Ng, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1894107Ng
    public final <T> Map<String, String> LIZLLL(DataCenter dataCenter, Class<T> clazz) {
        ILiveLogFilter iLiveLogFilterLIZJ;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (dataCenter == null || (iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(clazz)) == null || (map = iLiveLogFilterLIZJ.getMap()) == null) {
            ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZIZ.LIZJ(clazz);
            if (iLiveLogFilterLIZJ2 == null) {
                return null;
            }
            return iLiveLogFilterLIZJ2.getMap();
        }
        return map;
    }

    @Override // X.InterfaceC1894107Ng
    public final <T> void LIZ(DataCenter dataCenter, Class<T> clazz, Map<String, String> map) {
        ILiveLogFilter iLiveLogFilterLIZJ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (dataCenter != null && (iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(clazz)) != null) {
            iLiveLogFilterLIZJ.putAll(map);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZIZ.LIZJ(clazz);
        if (iLiveLogFilterLIZJ2 != null) {
            iLiveLogFilterLIZJ2.putAll(map);
        }
    }

    @Override // X.InterfaceC1894107Ng
    public final <T> void LIZJ(DataCenter dataCenter, Class<T> clazz, Map<String, String> map) {
        ILiveLogFilter iLiveLogFilterLIZJ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (dataCenter != null && (iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(clazz)) != null) {
            iLiveLogFilterLIZJ.filter(map);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        ILiveLogFilter iLiveLogFilterLIZJ2 = C1721806hx.LIZIZ.LIZJ(clazz);
        if (iLiveLogFilterLIZJ2 != null) {
            iLiveLogFilterLIZJ2.filter(map);
        }
    }

    @Override // X.InterfaceC1894107Ng
    public final void LIZIZ(DataCenter dataCenter, String eventName, Map<String, String> map, Object... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LJ(eventName, map, args);
        } else {
            C1721806hx.LIZIZ.LJ(eventName, map, args);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseLoggerService
    public final void sendLog(DataCenter dataCenter, String eventName, Map<String, String> map, Object... args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(args, "args");
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LIZLLL(eventName, map, args);
        } else {
            C1721806hx.LIZIZ.LIZLLL(eventName, map, args);
        }
    }
}
