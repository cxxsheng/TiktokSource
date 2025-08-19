package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TXT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXT {
    public final List<Object> LIZ = new ArrayList();

    public final void LIZ(final C0TYY compiler) {
        Intrinsics.checkNotNullParameter(compiler, "compiler");
        ((ArrayList) this.LIZ).remove(compiler);
        C531930Kmq.LIZ.execute(new Runnable() { // from class: X.0TXU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                compiler.destroy();
            }
        });
    }
}
