package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("push_gif_permission_animator_config")
/* renamed from: X.0156, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0156 {

    @Group(english = "default", isDefault = true, value = "默认")
    public static final AnonymousClass0157 LIZ = new AnonymousClass0157();

    @JvmStatic
    public static final AnonymousClass0157 LIZ() {
        return (AnonymousClass0157) ABManager.getInstance().getValueSafely(true, "push_gif_permission_animator_config", 31744, AnonymousClass0157.class, LIZ);
    }
}
