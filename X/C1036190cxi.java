package X;

import com.bytedance.keva.Keva;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036190cxi {
    public static Keva LIZ;

    public static void LIZ(String str) {
        if (str == null) {
            return;
        }
        if (LIZ == null) {
            LIZ = Keva.getRepo("poi_comment_block_list");
        }
        Keva keva = LIZ;
        if (keva != null) {
            Set<String> stringSet = keva.getStringSet("poi_comment_id_set", SetsKt__SetsKt.emptySet());
            Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(stringSet);
            mutableSet.add(str);
            keva.storeStringSet("poi_comment_id_set", mutableSet);
        }
    }

    public static boolean LIZIZ(String str) {
        Set<String> stringSet;
        if (str == null) {
            return false;
        }
        if (LIZ == null) {
            LIZ = Keva.getRepo("poi_comment_block_list");
        }
        Keva keva = LIZ;
        if (keva == null || (stringSet = keva.getStringSet("poi_comment_id_set", null)) == null) {
            return false;
        }
        return stringSet.contains(str);
    }
}
