package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_live_photo_static_duration")
/* renamed from: X.014U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014U {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "studio_live_photo_static_duration", 31744, 2500);
    }
}
