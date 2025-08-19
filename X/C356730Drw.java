package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356730Drw<DATA> extends C356740Drx<DATA> {
    public C356730Drw(DATA data) {
        super(data);
    }

    public static boolean LIZIZ(Object obj) {
        if (!(obj instanceof Integer) && !(obj instanceof Boolean) && !(obj instanceof Long) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Short) && !(obj instanceof Byte) && !(obj instanceof Character)) {
            return true;
        }
        return false;
    }

    public final void LIZJ(DATA data) {
        DATA data2 = this.LIZ;
        this.LIZ = data;
        if (!LIZIZ(data2) && !LIZIZ(data)) {
            if (Intrinsics.areEqual(data2, data)) {
                return;
            }
        } else if (data2 == data) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC356900DsD) it.next()).onChanged(this.LIZ);
        }
    }
}
