package X;

import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentFunctionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1633406Kz {
    @JvmStatic
    public static final boolean LIZIZ(IRoom iRoom) {
        C1633806Ld c1633806Ld = new C1633806Ld(iRoom);
        if (c1633806Ld.LIZIZ && c1633806Ld.LIZJ && c1633806Ld.LIZLLL) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Room room) {
        String functionId;
        ClientComponent clientComponent;
        Map<String, ClientComponentInfo> landscapeComponentMap;
        ClientComponentInfo clientComponentInfo;
        ClientComponentFunctionInfo functionDetail;
        if (room != null && (clientComponent = room.clientComponentData) != null && (landscapeComponentMap = clientComponent.getLandscapeComponentMap()) != null && (clientComponentInfo = landscapeComponentMap.get("con_2_20")) != null && (functionDetail = clientComponentInfo.getFunctionDetail()) != null) {
            functionId = functionDetail.getFunctionId();
        } else {
            functionId = null;
        }
        return Intrinsics.areEqual(functionId, "public_screen");
    }
}
