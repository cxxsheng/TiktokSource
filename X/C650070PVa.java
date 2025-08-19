package X;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650070PVa {
    public final InterfaceC639450Ovs LIZ;
    public final C650120PVf LIZIZ;

    public C650070PVa(InterfaceC639450Ovs liveStream, C650120PVf c650120PVf) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
        this.LIZIZ = c650120PVf;
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        C650120PVf c650120PVf = this.LIZIZ;
        if (c650120PVf != null) {
            if ((!AnonymousClass0775.LIZIZ || c650120PVf.LIZIZ) && jSONObject != null) {
                jSONObject.put("sync_index", C650120PVf.LIZJ.incrementAndGet());
            }
            Iterator<AnonymousClass0776> it = c650120PVf.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AnonymousClass0776 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZ(str, jSONObject);
            }
            return;
        }
        this.LIZ.addSeiField(str, jSONObject, 1, false, false);
    }
}
