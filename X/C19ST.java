package X;

import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ST, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19ST {
    public final List<InterfaceC21585219St> LIZ = new ArrayList();

    public final void LIZ(MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Iterator<InterfaceC21585219St> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(mensaContext);
        }
    }

    public final boolean LIZIZ(C19SN event, MensaContext mensaContext) {
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC21585219St) it.next()).LIZIZ(event, mensaContext)) {
                z = true;
            }
        }
        return z;
    }
}
