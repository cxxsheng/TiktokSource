package X;

import com.ss.android.ugc.aweme.search.performance.SearchAsyncInflater;
import com.ss.android.ugc.aweme.search.performance.SearchInflaterMonitorAB;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870190XyA {
    public static boolean LIZIZ;
    public static boolean LJ;
    public static final Set<SearchAsyncInflater> LIZ = new LinkedHashSet();
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static final List<String> LJFF = CollectionsKt__CollectionsKt.mutableListOf("140160", "6462592", "2534528", "7082624");

    public static void LIZ(String cardType) {
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (LJFF.contains(cardType) && SearchInflaterMonitorAB.LIZ()) {
            LIZIZ = true;
            LIZJ = cardType;
        }
    }
}
