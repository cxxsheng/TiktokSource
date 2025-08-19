package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C408401bb {
    public static final void LIZ(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            bArr[i2] = 0;
            i++;
            i2++;
        }
    }

    public static final boolean LIZIZ(Map<String, String> map, Map<String, String> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        while (true) {
            boolean z = true;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!z || !Intrinsics.areEqual(entry.getValue(), map2.get(entry.getKey()))) {
                    z = false;
                }
            }
            return z;
        }
    }
}
