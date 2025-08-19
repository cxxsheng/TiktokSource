package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c32, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001050c32 {
    public final Context LIZ;
    public final List<InterfaceC1002360c59> LIZIZ = new ArrayList();

    public final C1001060c33 LIZIZ() {
        C1001060c33 c1001060c33 = new C1001060c33(this.LIZ);
        c1001060c33.LIZIZ.addAll(this.LIZIZ);
        return c1001060c33;
    }

    public C1001050c32(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(InterfaceC1002360c59 eventTrackNode) {
        Intrinsics.checkNotNullParameter(eventTrackNode, "eventTrackNode");
        ((ArrayList) this.LIZIZ).add(eventTrackNode);
    }
}
