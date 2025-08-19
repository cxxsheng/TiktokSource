package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.03PR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PR extends AbstractC8145030a {
    public static final C03PR c = new C03PR();
    public static final Keva d;
    public static final ThreadSafeLinkedHashMap<String, Object> e;
    public static final String f;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return f;
    }

    static {
        Keva repo = Keva.getRepo("search_keyword_sequence");
        d = repo;
        e = new ThreadSafeLinkedHashMap<>(((SearchInfoConfigData) SearchInfoConfig.LIZIZ.getValue()).getKeywordSequenceSize());
        String[] stringArray = repo.getStringArray("words", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        Iterator it = ArraysKt___ArraysKt.toList(stringArray).iterator();
        while (it.hasNext()) {
            e.put(it.next(), null);
        }
        f = "search_keyword_list";
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONArray jSONArray = new JSONArray();
        Iterator<Map.Entry<String, Object>> it = e.entrySet().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getKey());
        }
        this.a.LIZ(jSONArray);
    }
}
