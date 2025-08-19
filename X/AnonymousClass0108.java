package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ABKey("share_to_story_music_opt_id")
/* renamed from: X.0108, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0108 {
    @JvmStatic
    public static final String LIZ() {
        String stringValue = ABManager.getInstance().getStringValue(true, "share_to_story_music_opt_id", 31744, "11316495");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        }
        Intrinsics.checkNotNull(stringValue);
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue);
        if (intOrNull != null) {
            intOrNull.intValue();
        }
        return stringValue;
    }
}
