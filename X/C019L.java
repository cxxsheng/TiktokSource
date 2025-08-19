package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_mediastore_file_exist_charge")
/* renamed from: X.019L, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019L {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_mediastore_file_exist_charge", 31744, false);
    }
}
