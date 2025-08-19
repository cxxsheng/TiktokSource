package X;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1F6U, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6U implements Runnable {
    public static final C1F6U a = new C1F6U();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (C1F6T.x) {
            HashMap map = new HashMap();
            int size = C1F6T.u.size() - 1;
            if (size >= 0) {
                int i = 0;
                while (true) {
                    ConcurrentHashMap<String, HashMap<Integer, SparseArray<List<View>>>> concurrentHashMap = C1F6T.s;
                    ArrayList<String> arrayList = C1F6T.u;
                    if (concurrentHashMap.get(arrayList.get(i)) != null) {
                        map.put(arrayList.get(i), concurrentHashMap.get(arrayList.get(i)));
                    }
                    C1F6W c1f6w = C1F6W.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("put remain ");
                    sb.append(arrayList.get(i));
                    StringBuilderCache.release(sb);
                    c1f6w.getClass();
                    Nita.INSTANCE.getClass();
                    Nita.LJII();
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            C1F6W c1f6w2 = C1F6W.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("clear all ");
            ConcurrentHashMap<String, HashMap<Integer, SparseArray<List<View>>>> concurrentHashMap2 = C1F6T.s;
            sb2.append(concurrentHashMap2.size());
            StringBuilderCache.release(sb2);
            c1f6w2.getClass();
            Nita.INSTANCE.getClass();
            Nita.LJII();
            concurrentHashMap2.clear();
            concurrentHashMap2.putAll(map);
        }
    }
}
