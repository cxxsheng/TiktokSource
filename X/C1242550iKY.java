package X;

import com.bytedance.timonbase.v2.kit.AbsBusinessFrame;
import com.bytedance.timonbase.v2.kit.ITimonSystem;
import com.bytedance.timonbase.v2.kit.Stage;
import com.bytedance.timonbase.v2.kit.providers.IDataProvider;
import com.bytedance.timonbase.v2.kit.providers.SessionProvider;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iKY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242550iKY<T> {
    public final T LIZ;
    public boolean LIZIZ;
    public volatile int LIZJ;
    public final CopyOnWriteArrayList<String> LIZLLL = new CopyOnWriteArrayList<>();
    public final Map<String, ITimonSystem.ExecuteResult> LJ = new ConcurrentHashMap();
    public final Map<String, Object> LJFF = new HashMap();
    public final Map<String, Long> LJI = new LinkedHashMap();
    public final Map<String, Long> LJII = new LinkedHashMap();
    public Stage LJIIIIZZ;
    public final AbsBusinessFrame<T> LJIIIZ;

    public final Object LIZ(String str) {
        Object objLIZIZ;
        if (!((HashMap) this.LJFF).containsKey(str) && this.LJIIIZ.LIZ.containsKey(str)) {
            IDataProvider<T> iDataProvider = this.LJIIIZ.LIZ.get(str);
            Map<String, Object> map = this.LJFF;
            if (iDataProvider != null) {
                objLIZIZ = iDataProvider.LIZIZ(this);
            } else {
                objLIZIZ = null;
            }
            ((HashMap) map).put(str, objLIZIZ);
        }
        return ((HashMap) this.LJFF).get(str);
    }

    public final void LIZIZ(String str, ITimonSystem.ExecuteResult executeResult) {
        ((ConcurrentHashMap) this.LJ).put(str, executeResult);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1242550iKY(AbsBusinessFrame absBusinessFrame, AbstractC1249960iWV abstractC1249960iWV) {
        this.LJIIIZ = absBusinessFrame;
        this.LIZ = abstractC1249960iWV;
        absBusinessFrame.LIZ.put("session_id", new SessionProvider());
    }

    public final void LIZJ(int i, String str) {
        if (this.LIZJ != 0) {
            int i2 = this.LIZJ;
            if (1 > i || i2 <= i) {
                if (i != this.LIZJ) {
                    return;
                }
                this.LIZLLL.add(str);
                return;
            }
        }
        this.LIZJ = i;
        this.LIZLLL.clear();
        this.LIZLLL.add(str);
    }
}
