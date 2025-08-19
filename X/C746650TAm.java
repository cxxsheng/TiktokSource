package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_publish_declare_in_adavanced_settings")
/* renamed from: X.0TAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746650TAm {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_publish_declare_in_adavanced_settings", 31744, false);
    }
}
