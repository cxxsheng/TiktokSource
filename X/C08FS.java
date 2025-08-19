package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

@SettingsKey("search_byte_sync_card_list")
/* renamed from: X.08FS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08FS {
    public static final Set<String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Set] */
    static {
        HashSet hashSetHashSetOf = SetsKt__SetsKt.hashSetOf("ai", "ai_chat");
        ?? r0 = (Set) SettingsManager.getInstance().getValueSafely("search_byte_sync_card_list", HashSet.class, hashSetHashSetOf);
        if (r0 != 0) {
            hashSetHashSetOf = r0;
        }
        LIZ = hashSetHashSetOf;
    }
}
