package X;

import com.minigame.merge.miniapp.business.rank.RelationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C2M, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C2M {
    public static RelationType LIZ(String str) {
        for (RelationType relationType : RelationType.values()) {
            if (Intrinsics.areEqual(relationType.getContent(), str)) {
                return relationType;
            }
        }
        return RelationType.OTHER;
    }
}
