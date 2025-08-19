package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.search.bytesync.BytesyncStreamDataManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;

/* renamed from: X.0IPP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPP implements Runnable {
    public static final C0IPP a = new C0IPP();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        if (((List) BytesyncStreamDataManager.LIZIZ.getValue()).isEmpty()) {
            return;
        }
        Lazy lazy = BytesyncStreamDataManager.LIZJ;
        if (((ConcurrentHashMap) lazy.getValue()).isEmpty()) {
            return;
        }
        Iterator it = ((ConcurrentHashMap) lazy.getValue()).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            boolean z = false;
            if (list != null && !list.isEmpty()) {
                Iterator it2 = ((List) BytesyncStreamDataManager.LIZIZ.getValue()).iterator();
                while (it2.hasNext()) {
                    C0IPQ c0ipq = (C0IPQ) ((Reference) it2.next()).get();
                    if (c0ipq != null && TextUtils.equals(c0ipq.LIZ(), str)) {
                        Iterator<T> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next();
                        }
                        c0ipq.LIZIZ(list);
                        z = true;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }
}
