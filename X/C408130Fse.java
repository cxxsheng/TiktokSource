package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408130Fse {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        List<String> value = new SettingKey<List<String>>() { // from class: X.0Fps
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
        if (value != null && (!value.isEmpty())) {
            return value.contains(enterMethod);
        }
        if (Intrinsics.areEqual(enterMethod, "game_center") || Intrinsics.areEqual(enterMethod, "cg_desktop")) {
            return true;
        }
        return false;
    }
}
