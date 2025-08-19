package X;

import com.bytedance.kmp.live.base.RoomBaseContext;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0bGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970950bGU {
    public static RoomBaseContext LIZ(String str) {
        boolean z;
        C970930bGS c970930bGS;
        C970930bGS c970930bGS2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C970930bGS c970930bGS3 = null;
        if (!z) {
            C970970bGW c970970bGW = C970960bGV.LIZ.LIZ.get(str);
            if (c970970bGW != null) {
                c970930bGS2 = c970970bGW.LIZ;
            } else {
                c970930bGS2 = null;
            }
            if (!(c970930bGS2 instanceof RoomBaseContext)) {
                c970930bGS2 = null;
            }
            RoomBaseContext roomBaseContext = (RoomBaseContext) c970930bGS2;
            if (roomBaseContext != null) {
                return roomBaseContext;
            }
        }
        C970970bGW c970970bGW2 = C970960bGV.LIZ.LIZ.get(Reflection.getOrCreateKotlinClass(RoomBaseContext.class).getSimpleName());
        if (c970970bGW2 != null) {
            c970930bGS = c970970bGW2.LIZ;
        } else {
            c970930bGS = null;
        }
        if (c970930bGS instanceof RoomBaseContext) {
            c970930bGS3 = c970930bGS;
        }
        return (RoomBaseContext) c970930bGS3;
    }
}
