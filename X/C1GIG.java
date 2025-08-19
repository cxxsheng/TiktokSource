package X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1GIG, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1GIG extends AbstractC725402ld {
    public abstract C1GIA LIZJ(Collection<String> collection);

    @Override // X.AbstractC725402ld
    public final List<C1GIA> LIZIZ(C725102la c725102la, C724902lY c724902lY, int i) {
        Collection<String> collectionAsList;
        List<C1GIA> listLIZIZ = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(0), i);
        List<C1GIA> listLIZIZ2 = C725002lZ.LIZIZ(c725102la, c724902lY.LIZIZ.get(1), i);
        C1GIA c1gia = listLIZIZ.get(0);
        C725602lf c725602lf = (C725602lf) listLIZIZ2.get(0);
        Object obj = c725602lf.LIZJ;
        if (obj instanceof String) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c725602lf.LIZJ);
            collectionAsList = arrayList;
        } else if (obj instanceof String[]) {
            collectionAsList = Arrays.asList((Object[]) obj);
        } else if (obj instanceof Collection) {
            collectionAsList = (Collection) obj;
        } else {
            throw new IllegalArgumentException();
        }
        C1GIA c1giaLIZJ = LIZJ(collectionAsList);
        c1gia.LIZ(c1giaLIZJ);
        return Collections.singletonList(c1giaLIZJ);
    }
}
