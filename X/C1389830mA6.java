package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389830mA6 {
    public final String LIZ;
    public final Context LIZIZ;
    public final boolean LIZJ;
    public final List<InterfaceC1389850mA8> LIZLLL;
    public AbstractC1389860mA9 LJ;
    public boolean LJFF;

    public final void LIZ(InterfaceC1389850mA8 templateDownloadCallback) {
        Intrinsics.checkNotNullParameter(templateDownloadCallback, "templateDownloadCallback");
        synchronized (this) {
            if (this.LJFF) {
                return;
            }
            AbstractC1389860mA9 abstractC1389860mA9 = this.LJ;
            if (abstractC1389860mA9 instanceof C1389870mAA) {
                templateDownloadCallback.LIZ(((C1389870mAA) abstractC1389860mA9).LIZ, true);
            } else if (abstractC1389860mA9 instanceof C1389880mAB) {
                templateDownloadCallback.onError(((C1389880mAB) abstractC1389860mA9).LIZ, ((C1389880mAB) abstractC1389860mA9).LIZIZ);
            } else {
                ((ArrayList) this.LIZLLL).add(templateDownloadCallback);
            }
        }
    }

    public final void LIZIZ(String str) {
        synchronized (this) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1389850mA8) it.next()).onError(-1, str);
            }
            this.LJ = new C1389880mAB(str);
        }
    }

    public final void LIZJ(C1388330m7g c1388330m7g, boolean z) {
        synchronized (this) {
            Iterator it = ((ArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                ((InterfaceC1389850mA8) it.next()).LIZ(c1388330m7g, z);
            }
            this.LJ = new C1389870mAA(c1388330m7g);
        }
    }

    public C1389830mA6(String templateId, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = templateId;
        this.LIZIZ = context;
        this.LIZJ = z;
        this.LIZLLL = new ArrayList();
        this.LJ = C1389900mAD.LIZ;
    }
}
