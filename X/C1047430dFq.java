package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("cmt_input_text_sync")
/* renamed from: X.0dFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047430dFq {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("cmt_input_text_sync", 1);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
