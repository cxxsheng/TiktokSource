package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880220yv3 {
    public final String LIZ;
    public final Context LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final InterfaceC1880350yvG LJFF;
    public final ArrayList<C0QQ5<?>> LJI;
    public boolean LJII;
    public final ArrayList<InterfaceC1880320yvD> LJIIIIZZ;

    public final void LIZ() {
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        Iterator it = new ArrayList(this.LJIIIIZZ).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC1880320yvD) it.next()).onCancel();
        }
    }

    public C1880220yv3(String creationId, Context context, Integer num, String str, Boolean bool, InterfaceC1880350yvG interfaceC1880350yvG) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = creationId;
        this.LIZIZ = context;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = bool;
        this.LJFF = interfaceC1880350yvG;
        this.LJI = new ArrayList<>();
        this.LJIIIIZZ = new ArrayList<>();
    }
}
