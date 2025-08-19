package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_read_mediafile_location")
/* renamed from: X.019O, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019O {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_read_mediafile_location", 31744, true);
    }
}
