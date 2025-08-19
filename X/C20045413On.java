package X;

import com.ss.android.ugc.aweme.playerkit.configpickerimpl.data.ConditionConfig;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.13On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20045413On implements C13N4 {
    public final C20046013Ot LIZ = new C20046013Ot();
    public final C20045813Or LIZIZ = new C20045813Or();

    @Override // X.C13N4
    public final <T> List<T> LIZ(final C20046313Ow c20046313Ow, final Type type) {
        return (List) C20044513Oe.LIZ("match total time cost", new InterfaceC20044413Od() { // from class: X.13Oq
            @Override // X.InterfaceC20044413Od
            public final Object execute() {
                C20045413On c20045413On = this.LIZ;
                C20046313Ow c20046313Ow2 = c20046313Ow;
                Type type2 = type;
                synchronized (c20045413On) {
                    c20045413On.LIZ.LIZJ(c20046313Ow2);
                    C20045813Or c20045813Or = c20045413On.LIZIZ;
                    c20045813Or.LIZ = c20046313Ow2;
                    if (c20045813Or.LIZJ == null) {
                        c20045813Or.LIZ();
                    }
                    ArrayList arrayList = (ArrayList) c20045413On.LIZ.LIZIZ(c20045813Or.LIZJ);
                    if (arrayList.size() == 0) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(C423301e0.LIZ(((ConditionConfig) it.next()).LIZIZ(), type2));
                    }
                    return arrayList2;
                }
            }
        });
    }
}
