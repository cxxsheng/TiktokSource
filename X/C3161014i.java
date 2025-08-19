package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("disable_edit_page_auto_music_selection_for_single_photo")
/* renamed from: X.014i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3161014i {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "disable_edit_page_auto_music_selection_for_single_photo", 31744, 0);
    }
}
