package X;

import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.formatapi.roomenter.FormatLivePreviewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277361DyF {
    public static final boolean LIZIZ(C2277931DzA c2277931DzA) {
        Intrinsics.checkNotNullParameter(c2277931DzA, "<this>");
        if (c2277931DzA.Bl1().getValue().intValue() == FormatLivePreviewType.MANUFACTURE_EDIT.getType()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(C2277931DzA c2277931DzA) {
        Intrinsics.checkNotNullParameter(c2277931DzA, "<this>");
        if (c2277931DzA.Al1().getValue().intValue() == FormatLiveRoom.PlayType.V3.getType()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(C2277931DzA c2277931DzA) {
        Intrinsics.checkNotNullParameter(c2277931DzA, "<this>");
        if (LIZLLL(c2277931DzA)) {
            if (c2277931DzA.Pl1().getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        if (LIZJ(c2277931DzA) && C2278361Dzr.LJII(c2277931DzA.el1().getValue()) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(C2277931DzA c2277931DzA) {
        Intrinsics.checkNotNullParameter(c2277931DzA, "<this>");
        Integer value = c2277931DzA.Gl1().getValue();
        int value2 = FormatLiveRoomType.SHARED.getValue();
        if (value != null && value.intValue() == value2) {
            return true;
        }
        return false;
    }
}
