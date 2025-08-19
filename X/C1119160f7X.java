package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;

/* renamed from: X.0f7X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119160f7X {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i) {
        if (C017B.LIZ()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search widget start: ");
            sb.append(jCurrentTimeMillis);
            sb.append(", from: ");
            sb.append(i);
            C1181130gjU.LIZJ("SearchWidget", StringBuilderCache.release(sb));
            SearchWidgetKevaHelper.LIZ().storeInt("keva_key_widget_start_from", i);
            Keva kevaLIZ = SearchWidgetKevaHelper.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keva_key_widget_start_timestamp_");
            sb2.append(i);
            kevaLIZ.storeLong(StringBuilderCache.release(sb2), jCurrentTimeMillis);
        }
    }
}
