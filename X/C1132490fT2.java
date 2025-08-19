package X;

import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132490fT2 {
    public static boolean LIZ(PendantBusinessType style) {
        Intrinsics.checkNotNullParameter(style, "style");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PendantBusinessType[]{PendantBusinessType.RED_PACKET_DEFAULT, PendantBusinessType.NEW_USER, PendantBusinessType.SCHEDULE, PendantBusinessType.VIDEO_TASK}).contains(style);
    }
}
