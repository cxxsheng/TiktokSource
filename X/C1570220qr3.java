package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570220qr3 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("AdBaseLogHelper", "FeedRawAdLogUtils", "AdLogService", "AdLogSwitchHelper", "AppLogDependImpl", "AdProductLogHelper", "AdCardDependImpl", "ALog", "CommonLogUtils", "AutoTrackerHostTrackService", "SplashAdServiceImpl");

    @JvmStatic
    public static final C19818112Zc LIZ(String tag, String label, String creativeId, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        return new C19818112Zc(tag, label, creativeId, str2, str, z);
    }
}
