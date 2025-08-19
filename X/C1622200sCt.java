package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622200sCt {
    public static final C1622270sD0 LIZ = new SettingKey<C1622270sD0>() { // from class: X.0sCu
        {
            new C1622270sD0();
            new C1622270sD0();
        }
    }.getValue();
    public static final Boolean LIZIZ = new SettingKey<Boolean>() { // from class: X.081C
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final Boolean LIZJ = new SettingKey<Boolean>() { // from class: X.081E
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        if ((dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) || !LIZ.LIZIZ()) {
            return false;
        }
        return true;
    }
}
