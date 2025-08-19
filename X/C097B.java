package X;

import com.ss.android.ugc.aweme.feed.denoise.FeedDenoiseCocreatorUIOpt;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.097B, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C097B {
    public static final Set<String> LIZ;

    static {
        Set<String> setMutableSetOf = SetsKt__SetsKt.mutableSetOf("homepage_hot");
        UseDetailTimePagesSetting.LIZ.getClass();
        CollectionsKt__MutableCollectionsKt.addAll(setMutableSetOf, (Object[]) UseDetailTimePagesSetting.LIZJ.getValue());
        LIZ = setMutableSetOf;
    }

    public static boolean LIZ(String str) {
        if (((Number) FeedDenoiseCocreatorUIOpt.LIZ.getValue()).intValue() == 2 && CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (((Number) FeedDenoiseCocreatorUIOpt.LIZ.getValue()).intValue() != 0 && CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            return true;
        }
        return false;
    }
}
