package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1576505zc {
    public static final C060E LIZ;

    public static int LIZ() {
        C060E c060e = LIZ;
        if (c060e.LIZIZ()) {
            return c060e.LIZJ();
        }
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    static {
        C060E value = new SSettingKey<C060E>() { // from class: X.05zd
            {
                new C060E(false, 150, 2.0f, CameraPositionSearchWaitTime.DEFAULT, false, false);
                new C060E(false, 150, 2.0f, CameraPositionSearchWaitTime.DEFAULT, false, false);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
    }
}
