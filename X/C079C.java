package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.079C, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079C {
    public static final IRoom LIZ = (IRoom) ((FlexModel) C21248617yr.LIZLLL(IRoom.class));

    public static final IRoom LJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<this>");
        Object obj = dataCenter.get("data_room", (String) LIZ);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (IRoom) obj;
    }

    public static final boolean LIZ(DataCenter dataCenter, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (dataCenter != null) {
            Object obj = null;
            Object obj2 = dataCenter.get("data_is_anchor", (String) null);
            if (obj2 instanceof Boolean) {
                obj = obj2;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                boolValueOf = bool;
            }
        }
        return boolValueOf.booleanValue();
    }

    public static final boolean LIZJ(DataCenter dataCenter, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (dataCenter != null) {
            Object obj = null;
            Object obj2 = dataCenter.get("data_is_portrait", (String) null);
            if (obj2 instanceof Boolean) {
                obj = obj2;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                boolValueOf = bool;
            }
        }
        return boolValueOf.booleanValue();
    }
}
