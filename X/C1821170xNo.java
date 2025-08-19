package X;

import com.bytedance.ies.abmock.ConfigCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0xNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821170xNo {
    @JvmStatic
    public final synchronized C1821160xNn LIZ() {
        C1821160xNn c1821160xNn;
        try {
            Object valueSafely = ConfigCenter.getInstance().getValueSafely("xrtc_config_android", true, C1821160xNn.class, C1821200xNr.LIZ);
            if (!(valueSafely instanceof C1821160xNn) || (c1821160xNn = (C1821160xNn) valueSafely) == null) {
                c1821160xNn = C1821160xNn.LJFF;
            }
        } finally {
            return c1821160xNn;
        }
        return c1821160xNn;
    }
}
