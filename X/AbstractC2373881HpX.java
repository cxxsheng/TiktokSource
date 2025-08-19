package X;

import com.android.dex.DexIndexOverflowException;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373881HpX extends AbstractC2374021Hpl {
    @Override // X.AbstractC2374021Hpl
    public final void LJIIJ() {
        String str;
        String strReplace;
        int i = 0;
        if (LIZJ().size() > 65536) {
            TreeMap treeMap = new TreeMap();
            Iterator<? extends AbstractC2374541Hqb> it = LIZJ().iterator();
            while (it.hasNext()) {
                String str2 = ((AbstractC2374561Hqd) it.next()).b.LJFF().a;
                int iLastIndexOf = str2.lastIndexOf(47);
                int iLastIndexOf2 = str2.lastIndexOf(91);
                if (iLastIndexOf == -1) {
                    strReplace = "default";
                } else {
                    strReplace = str2.substring(iLastIndexOf2 + 2, iLastIndexOf).replace('/', '.');
                }
                AtomicInteger atomicInteger = (AtomicInteger) treeMap.get(strReplace);
                if (atomicInteger == null) {
                    atomicInteger = new AtomicInteger();
                    treeMap.put(strReplace, atomicInteger);
                }
                atomicInteger.incrementAndGet();
            }
            Formatter formatter = new Formatter();
            try {
                if (this instanceof C2373991Hpi) {
                    str = "method";
                } else {
                    str = "field";
                }
                formatter.format("Too many %1$s references to fit in one dex file: %2$d; max is %3$d.%nYou may try using multi-dex. If multi-dex is enabled then the list of classes for the main dex list is too large.%nReferences by package:", str, Integer.valueOf(LIZJ().size()), Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP));
                for (Map.Entry entry : treeMap.entrySet()) {
                    formatter.format("%n%6d %s", Integer.valueOf(((AtomicInteger) entry.getValue()).get()), entry.getKey());
                }
                String string = formatter.toString();
                formatter.close();
                throw new DexIndexOverflowException(string);
            } catch (Throwable th) {
                formatter.close();
                throw th;
            }
        }
        Iterator<? extends AbstractC2374541Hqb> it2 = LIZJ().iterator();
        while (it2.hasNext()) {
            ((AbstractC2374371HqK) it2.next()).LJII(i);
            i++;
        }
    }

    public AbstractC2373881HpX(String str, C2373841HpT c2373841HpT) {
        super(str, c2373841HpT, 4);
    }
}
