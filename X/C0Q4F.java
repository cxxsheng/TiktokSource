package X;

import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4F, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q4F {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        boolean zLIZJ = LIZJ();
        boolean zIsInitFastModeEnable = C668970Q5s.LJJJJL().isInitFastModeEnable();
        if (zLIZJ && zIsInitFastModeEnable) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (LIZJ() && C668970Q5s.LJJJJL().enablePreFetchListData() && ((BackendSwitchConfig) C0Q6Z.LJIIIZ.getValue(null, C0Q6Z.LIZ[8])).getMultiLinkListV2()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        boolean zAreEqual;
        LiveMode streamType;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        boolean zIsTotalEnable = C668970Q5s.LJJJJL().isTotalEnable();
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJIIJ.isAnchor(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ2 = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ2 != null && (room = interfaceC1591810rPsLJIIJ2.getRoom()) != null && (value = room.getValue()) != null) {
            streamType = value.getStreamType();
        } else {
            streamType = null;
        }
        if (!zIsTotalEnable || zAreEqual || streamType == LiveMode.THIRD_PARTY) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String step, String content) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!C668970Q5s.LJJJJ().LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkLoadWidget, printKeyLog: step = ");
            sb.append(step);
            sb.append(", content = ");
            sb.append(content);
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        }
    }

    public static void LJ(String step, String content) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!C668970Q5s.LJJJJ().LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MultiLinkLoadWidget, printKeyLog: step = ");
            sb.append(step);
            sb.append(", content = ");
            sb.append(content);
            ALogger.i("ttlive_link", StringBuilderCache.release(sb));
        }
    }
}
