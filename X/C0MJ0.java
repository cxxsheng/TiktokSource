package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0MJ0, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MJ0 {
    public static boolean LIZ(Message message) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message.getLocalExt().get("local_poi_play_status");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (numValueOf == null || numValueOf.intValue() == 2) {
            return false;
        }
        return true;
    }
}
