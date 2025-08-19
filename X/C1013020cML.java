package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013020cML {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String action, int i, String enterFrom, String word, boolean z, Boolean bool, Map params, int i2) {
        String str;
        if ((i2 & 8) != 0) {
            word = "";
        }
        if ((i2 & 32) != 0) {
            bool = null;
        }
        if ((i2 & 64) != 0) {
            params = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action", action);
        eventMapBuilderNewBuilder.appendParam("fetch_type", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("word", word);
        eventMapBuilderNewBuilder.appendParam("is_default_word", bool);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cache_word", str);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) params);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("search_groupbuy_outerbar_wordinfo", mapBuilder);
    }
}
