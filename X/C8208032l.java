package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.032l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8208032l {
    public static final ArrayList<Integer> LIZ = CollectionsKt__CollectionsKt.arrayListOf(1, 2, 14);
    public static final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_notification", 1), TuplesKt.to("homepage_profile", 2));
    public static final Map<String, Integer> LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_follow", 1), TuplesKt.to("homepage_hot", 2), TuplesKt.to("homepage_nearby", 3), TuplesKt.to("homepage_mall", 4), TuplesKt.to("homepage_hangout", 5), TuplesKt.to("homepage_tablive", 6), TuplesKt.to("homepage_pad_hot", 8), TuplesKt.to("homepage_learning", 9), TuplesKt.to("homepage_familiar", 10), TuplesKt.to("homepage_groupon", 12), TuplesKt.to("homepage_mediumvideo", 13), TuplesKt.to("homepage_square", 14));

    public static int LIZ(String str) {
        Integer num = LIZJ.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
