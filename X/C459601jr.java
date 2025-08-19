package X;

import com.bytedance.android.livesdk.config.LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C459601jr {
    @JvmStatic
    public static final boolean LIZ(String str) {
        List<? extends String> value = LIVE_ACTIVITY_ENTERT_ROOM_REPORT_ACCESS_LIST.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return CollectionsKt___CollectionsKt.contains(value, str);
    }
}
