package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.ArraysKt___ArraysKt;

@SettingsKey("im_leak_opt_wyh_1")
/* renamed from: X.01G3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01G3 {

    @Group(isDefault = true, value = "关闭")
    public static final int[] LIZ = new int[0];

    public static boolean LIZ(int i) {
        int[] iArr = (int[]) SettingsManager.getInstance().getValueSafely("im_leak_opt_wyh_1", int[].class, LIZ);
        if (iArr != null && ArraysKt___ArraysKt.contains(iArr, i)) {
            return true;
        }
        return false;
    }
}
