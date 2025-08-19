package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409160mfH {
    public static final C1409180mfJ LIZ;
    public static final boolean LIZIZ;

    static {
        C1409180mfJ value = new SSettingKey<C1409180mfJ>() { // from class: X.0mfI
            {
                new C1409180mfJ();
                new C1409180mfJ();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0mfG
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.booleanValue();
    }

    public static boolean LIZ() {
        boolean z;
        if (LIZIZ && LIZ.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableNewActivity: ");
        sb.append(z);
        ALogger.i("RoomContainerConfig", StringBuilderCache.release(sb));
        return z;
    }

    public static boolean LIZIZ() {
        boolean z;
        if (LIZIZ && LIZ.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableNewContainer: ");
        sb.append(z);
        ALogger.i("RoomContainerConfig", StringBuilderCache.release(sb));
        return z;
    }
}
