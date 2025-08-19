package X;

import com.bytedance.ies.ezdatanode.data.DataNodeMutationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ma0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405890ma0 {
    public static final boolean LIZ(DataNodeMutationType dataNodeMutationType) {
        Intrinsics.checkNotNullParameter(dataNodeMutationType, "<this>");
        switch (C1405870mZy.LIZ[dataNodeMutationType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public static final DataNodeMutationType LIZIZ(DataNodeMutationType dataNodeMutationType) {
        Intrinsics.checkNotNullParameter(dataNodeMutationType, "<this>");
        switch (C1405870mZy.LIZ[dataNodeMutationType.ordinal()]) {
            case 8:
                return DataNodeMutationType.INNER_RESET;
            case 9:
                return DataNodeMutationType.INNER_REQUEST;
            case 10:
                return DataNodeMutationType.INNER_REMOVE;
            case 11:
                return DataNodeMutationType.INNER_CACHE;
            case 12:
                return DataNodeMutationType.INNER_INSERT;
            case 13:
                return DataNodeMutationType.INNER_APPEND;
            case 14:
                return DataNodeMutationType.INNER_REPLACE;
            default:
                return dataNodeMutationType;
        }
    }
}
