package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_pre_publish_start_h")
/* renamed from: X.00kF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207200kF {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "enable_pre_publish_start_h", 31744, -1);
    }
}
