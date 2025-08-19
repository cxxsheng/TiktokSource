package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.18CQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CQ {
    public static final boolean LIZ;

    static {
        boolean z;
        C18CR value = C18CW.LIZ.getValue();
        if (new SSettingKey<Boolean>() { // from class: X.0Old
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && !value.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
    }
}
