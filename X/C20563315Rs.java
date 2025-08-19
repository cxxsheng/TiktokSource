package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20563315Rs {
    public static final Map<?, ?> LIZ(IAction iAction) {
        Intrinsics.checkNotNullParameter(iAction, "<this>");
        if (!(iAction instanceof SlcCommonAction)) {
            return null;
        }
        Object obj = ((SlcCommonAction) iAction).getData().get("fields");
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public static final Map<?, ?> LIZIZ(IAction iAction) {
        Object obj;
        Intrinsics.checkNotNullParameter(iAction, "<this>");
        if (!(iAction instanceof SlcCommonAction)) {
            return null;
        }
        Map<?, ?> mapLIZ = LIZ(iAction);
        if (mapLIZ != null) {
            obj = mapLIZ.get("incoming_data");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map)) {
            return null;
        }
        return (Map) obj;
    }

    public static final String LIZJ(IAction iAction) {
        Map<?, ?> mapLIZ;
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(iAction, "<this>");
        if (!(iAction instanceof SlcCommonAction) || (mapLIZ = LIZ(iAction)) == null || (obj = mapLIZ.get("slice_id")) == null || (string = obj.toString()) == null || string.length() == 0) {
            return null;
        }
        return string;
    }
}
