package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0B3A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3A {
    public static final List<String> LIZ = new ArrayList(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "push", "drawer_follow", "moment", "homepage_moment", "drawer_moment", "homepage_follow_ecom", "homepage_ecom_follow"}));
    public static final List<String> LIZIZ = new ArrayList(Arrays.asList("homepage_fresh", "drawer_city", "city", "drawer_fresh"));
    public static final List<String> LIZJ = new ArrayList(Arrays.asList("goods", "drawer_goods"));

    public static boolean LIZ(String str) {
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            return true;
        }
        return false;
    }
}
