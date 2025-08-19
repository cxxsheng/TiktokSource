package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0WGI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WGI {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;
    public static final List<List<String>> LJ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        LIZ = listListOf;
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"});
        LIZIZ = listListOf2;
        List<String> listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"});
        LIZJ = listListOf3;
        List<String> listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CONTACTS", "android.permission.READ_CONTACTS"});
        LIZLLL = listListOf4;
        LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new List[]{listListOf, listListOf2, listListOf3, listListOf4});
    }
}
