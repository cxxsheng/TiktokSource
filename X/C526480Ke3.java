package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Ke3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526480Ke3 {
    public static final int LIZ(XReadableMap xReadableMap, String str) {
        Integer intOrNull;
        if (!xReadableMap.hasKey(str)) {
            return 0;
        }
        XDynamic xDynamic = xReadableMap.get(str);
        int i = C526490Ke4.LIZJ[xDynamic.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(xDynamic.asString())) == null) {
                    return 0;
                }
                return intOrNull.intValue();
            }
            return (int) xDynamic.asDouble();
        }
        return xDynamic.asInt();
    }
}
