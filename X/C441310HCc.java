package X;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441310HCc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, String id) {
        List<ShortcutInfo> pinnedShortcuts;
        String id2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        C439810H6i.LIZ.getClass();
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager != null && (pinnedShortcuts = shortcutManager.getPinnedShortcuts()) != null) {
            for (Object obj : pinnedShortcuts) {
                ShortcutInfo shortcutInfo = (ShortcutInfo) obj;
                if (shortcutInfo != null) {
                    id2 = shortcutInfo.getId();
                } else {
                    id2 = null;
                }
                if (Intrinsics.areEqual(id2, id)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
