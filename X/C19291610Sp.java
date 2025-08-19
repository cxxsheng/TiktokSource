package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19291610Sp {
    public TransmitHandler LIZ;
    public final List<Runnable> LIZIZ = new ArrayList();
    public boolean LIZJ;

    public final synchronized void LIZ() {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            Runnable runnable = (Runnable) it.next();
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            TransmitHandler transmitHandler = this.LIZ;
            if (transmitHandler != null) {
                transmitHandler.post(runnable);
            }
        }
        ((ArrayList) this.LIZIZ).clear();
        this.LIZJ = true;
    }
}
