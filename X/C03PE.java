package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.search.SearchInfoConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03PE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PE extends AbstractC8318036r {
    public static final C03PE b = new C03PE();
    public static final String c = "search";
    public static final C8147030c d = C8146030b.LIZ;
    public static final String e = "search_keyword";

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return d;
    }

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return e;
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return c;
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        final String strOptString;
        if (jSONObject == null || (strOptString = jSONObject.optString("search_keyword")) == null || strOptString.length() > ((SearchInfoConfigData) SearchInfoConfig.LIZIZ.getValue()).getKeywordLengthLimit()) {
            return;
        }
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03PQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C03PE.b.a.LIZ(strOptString);
                C03PR c03pr = C03PR.c;
                String searchKeyword = strOptString;
                c03pr.getClass();
                Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
                ThreadSafeLinkedHashMap<String, Object> threadSafeLinkedHashMap = C03PR.e;
                threadSafeLinkedHashMap.put(searchKeyword, null);
                int size = threadSafeLinkedHashMap.size();
                String[] strArr = new String[size];
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    strArr[i2] = "";
                }
                for (Map.Entry<String, Object> entry : C03PR.e.entrySet()) {
                    if (i < size) {
                        strArr[i] = entry.getKey();
                        i++;
                    }
                }
                C03PR.d.storeStringArray("words", strArr);
            }
        });
    }
}
