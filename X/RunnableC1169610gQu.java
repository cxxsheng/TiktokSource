package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.prefetch.SearchIntermediatePrefetcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1169610gQu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C1169560gQp b;

    public RunnableC1169610gQu(String str, C1169560gQp c1169560gQp) {
        this.a = str;
        this.b = c1169560gQp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MutableLiveData<Map<String, C1169560gQp>> mutableLiveData = SearchIntermediatePrefetcher.LIZLLL;
        Map<String, C1169560gQp> value = mutableLiveData.getValue();
        if (value != null) {
            linkedHashMap.putAll(value);
        }
        linkedHashMap.put(this.a, this.b);
        mutableLiveData.setValue(linkedHashMap);
    }
}
