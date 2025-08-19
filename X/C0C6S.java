package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6S {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        return C668970Q5s.LJI().slowFunctionOpt();
    }

    public static boolean LIZ() {
        if (LIZIZ() && C668970Q5s.LJI().asyncLoadLynx()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        Boolean value = C307580Bur.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static boolean LIZIZ() {
        LiveMode streamType;
        IRoom value;
        boolean zLIZJ = C0Q4F.LIZJ();
        boolean zIsTotalEnable = C668970Q5s.LJI().isTotalEnable();
        boolean zAreEqual = Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            streamType = value.getStreamType();
        } else {
            streamType = null;
        }
        if (zLIZJ && zIsTotalEnable && !zAreEqual && streamType != LiveMode.THIRD_PARTY) {
            return true;
        }
        return false;
    }
}
