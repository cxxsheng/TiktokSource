package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfigData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* renamed from: X.03Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C880103Pg extends AbstractC8145030a {
    public static final C880103Pg c = new C880103Pg();
    public static final long d = ((StatisticConfigData) StatisticConfig.LIZIZ.getValue()).getSessionCycle();
    public static final Keva e;
    public static volatile List<Long> f;
    public static final String g;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return g;
    }

    static {
        Keva repo = Keva.getRepo("fanta_session_time");
        e = repo;
        f = CollectionsKt__CollectionsKt.emptyList();
        String[] stringArray = repo.getStringArray("session_time", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i = 0;
        while (true) {
            long j = 0;
            if (i >= length) {
                break;
            }
            String str = stringArray[i];
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                j = Long.parseLong(str);
            }
            arrayList.add(Long.valueOf(j));
            i++;
        }
        List list = CollectionsKt___CollectionsKt.toList(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).longValue() > 0) {
                arrayList2.add(obj);
            }
        }
        f = arrayList2;
        g = "session_start_timestamp_list";
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        List<Long> list = f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (jCurrentTimeMillis - ((Number) obj).longValue() <= d) {
                arrayList.add(obj);
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        CollectionsKt__MutableCollectionsJVMKt.sort(mutableList);
        this.a.LIZ(new JSONArray((Collection) mutableList));
    }
}
