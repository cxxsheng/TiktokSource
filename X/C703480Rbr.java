package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("disable_edit_page_auto_music_selection")
/* renamed from: X.0Rbr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703480Rbr {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "disable_edit_page_auto_music_selection", 31744, false);
    }
}
