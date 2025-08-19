package X;

import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabId;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13K4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13K4 {
    public static final boolean LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (LIZ(str) != null) {
            return true;
        }
        return false;
    }

    public static final String LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        for (TabId tabId : TabId.values()) {
            if (Intrinsics.areEqual(tabId.getValue(), str)) {
                return tabId.getValue();
            }
        }
        return null;
    }
}
