package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("push_custom_google_permission_dialog_config")
/* renamed from: X.0HZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447410HZo {

    @Group(english = "default", isDefault = true, value = "默认")
    public static final C447390HZm LIZ = new C447390HZm();

    @JvmStatic
    public static final C447390HZm LIZ() {
        return (C447390HZm) ABManager.getInstance().getValueSafely(true, "push_custom_google_permission_dialog_config", 31744, C447390HZm.class, LIZ);
    }
}
