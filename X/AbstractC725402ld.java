package X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.02ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC725402ld {
    public abstract List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i);

    public final List<C1GIA> LIZ(C725102la c725102la, C724902lY c724902lY, int i) {
        List<C1GIA> listLIZIZ = LIZIZ(c725102la, c724902lY, i);
        Iterator<C1GIA> it = listLIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(i);
        }
        return listLIZIZ;
    }
}
