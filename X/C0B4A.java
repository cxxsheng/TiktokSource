package X;

import android.app.Activity;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0B4A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B4A {
    public static final Set<Class<? extends Activity>> LIZ;

    static {
        new SettingKey("enable_slide_finish", Boolean.FALSE, "右滑退出页面");
        LIZ = new HashSet();
    }
}
