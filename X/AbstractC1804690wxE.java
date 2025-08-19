package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/* renamed from: X.0wxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1804690wxE<T> {
    public final int LIZ = 16;
    public final Queue<T> LIZIZ = new LinkedList();

    public abstract T LIZ();

    public abstract T LIZIZ(T t2);

    /* JADX WARN: Multi-variable type inference failed */
    public final T LIZJ() {
        if (((LinkedList) this.LIZIZ).size() == 0) {
            return (T) LIZ();
        }
        try {
            return (T) LIZIZ(((LinkedList) this.LIZIZ).poll());
        } catch (NoSuchElementException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.ObjectsPool", "tak", "java/util/NoSuchElementException", ProfileManager.VERSION);
            return (T) LIZ();
        }
    }
}
