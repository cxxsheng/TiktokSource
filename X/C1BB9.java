package X;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BB9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BB9 {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"static_video", "static_photo", "static_live", "playable_video", "playable_live", "playable_photos", "long_article"});

    public static final int LIZIZ(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (!Intrinsics.areEqual(cardType, "static_video") && !Intrinsics.areEqual(cardType, "playable_video")) {
            if (!Intrinsics.areEqual(cardType, "static_photo") && !Intrinsics.areEqual(cardType, "playable_photos")) {
                if (!Intrinsics.areEqual(cardType, "static_live") && !Intrinsics.areEqual(cardType, "playable_live")) {
                    if (Intrinsics.areEqual(cardType, "long_article")) {
                        return 3;
                    }
                    return -1;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static final int LIZ(C1BBI c1bbi, boolean z) {
        if (c1bbi == null || z) {
            return -1;
        }
        return c1bbi.LJ + 1 + c1bbi.LJII;
    }
}
