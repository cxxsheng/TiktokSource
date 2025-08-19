package X;

import android.content.SharedPreferences;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.14JS, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14JS {
    public final long LIZ;
    public final List<String> LIZIZ;
    public final Set<SharedPreferences.OnSharedPreferenceChangeListener> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final CountDownLatch LJ = new CountDownLatch(1);
    public volatile boolean LJFF = false;

    public C14JS(long j, List list, Set set, Map map) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = set;
        this.LIZLLL = map;
    }
}
