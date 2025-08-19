package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_lc_message_handle_op_banned_sources")
/* renamed from: X.01Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C395901Za {
    public static final String[] LIZ = {"enter_chat_room", "enter_session_list", "live_room_stable_mode"};
    public static final String[] LIZIZ;

    static {
        String[] strArr = new String[0];
        String[] strArr2 = (String[]) SettingsManager.getInstance().getValueSafely("im_lc_message_handle_op_banned_sources", String[].class, strArr);
        if (strArr2 != null) {
            strArr = strArr2;
        }
        LIZIZ = strArr;
    }

    public static boolean LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!C208700kU.LIZ && ArraysKt___ArraysKt.contains(LIZ, from) && !ArraysKt___ArraysKt.contains(LIZIZ, from)) {
            return true;
        }
        return false;
    }
}
