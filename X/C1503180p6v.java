package X;

import com.bytedance.forest.model.PreloadType;
import com.bytedance.forest.model.Scene;

/* renamed from: X.0p6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503180p6v {
    public static final Scene LIZ(PreloadType preloadType) {
        if (C1503170p6u.LIZ[preloadType.ordinal()] == 1) {
            return Scene.WEB_MAIN_DOCUMENT;
        }
        return Scene.LYNX_TEMPLATE;
    }
}
