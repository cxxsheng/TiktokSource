package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("album_selection_mode")
/* renamed from: X.019A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019A {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "album_selection_mode", 31744, 0);
    }
}
