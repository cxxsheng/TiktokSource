package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_composer_migration")
/* renamed from: X.0GqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432070GqA {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_composer_migration", 31744, false);
    }
}
