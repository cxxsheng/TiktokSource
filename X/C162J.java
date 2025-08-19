package X;

import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;

/* renamed from: X.162J, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C162J<T> implements ByteXGenericLifecycleObserver {
    public TransmitHandler b;
    public boolean c;
    public C162T<T> e;
    public final long a = 500;
    public final ArrayList<C162P<T>> d = new ArrayList<>();
    public final ConcurrentHashSet<String> f = new ConcurrentHashSet<>();
    public final C162K g = new C162K(this);

    public final void LIZ() {
        TransmitHandler transmitHandler;
        if (this.c && (transmitHandler = this.b) != null) {
            transmitHandler.postDelayed(this.g, this.a);
        }
    }
}
