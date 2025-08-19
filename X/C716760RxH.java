package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.StringName;
import com.bytedance.objectcontainer.exceptions.DependencyDuplicateException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0RxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716760RxH {
    public final ObjectContainer.Name LIZ;
    public final ObjectContainer LIZIZ;
    public final Map<C550301yU, AbstractC716790RxK<?>> LIZJ;
    public final Map<Class<Object>, Object> LIZLLL;
    public final Map<C02ZU, Map<?, AbstractC716790RxK<?>>> LJ;
    public final Map<C02OH, Set<AbstractC716790RxK<?>>> LJFF;
    public final Map<C02OG, List<AbstractC716790RxK<?>>> LJI;
    public boolean LJII;

    public C716760RxH() {
        this(new StringName(""), null);
    }

    public final ObjectContainer LIZ() {
        return new ObjectContainer(this.LIZ, this.LIZIZ, this.LJII, this);
    }

    public C716760RxH(StringName stringName, ObjectContainer objectContainer) {
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LIZ = stringName;
        this.LIZIZ = objectContainer;
        if (objectContainer != null) {
            stringName.LIZIZ = objectContainer.LIZ;
        }
    }

    public final C716680Rx9 LIZJ(Class cls, final Object obj, String str) {
        return LIZIZ(cls, str, new C716770RxI(new AbstractC716790RxK<Object>() { // from class: X.0Rn1
            @Override // X.AbstractC716790RxK
            public final Object LIZIZ(ObjectContainer objectContainer) {
                return obj;
            }
        }));
    }

    public final <T> C716680Rx9<T> LIZLLL(Class<T> cls, String str, AbstractC716790RxK<T> abstractC716790RxK) {
        return LIZIZ(cls, str, new C716770RxI(abstractC716790RxK));
    }

    public final <T> C716680Rx9<T> LIZIZ(Class<T> cls, String str, AbstractC716790RxK<T> abstractC716790RxK) {
        C550301yU c550301yU = new C550301yU(str, cls);
        if (!this.LIZJ.containsKey(c550301yU)) {
            this.LIZJ.put(c550301yU, abstractC716790RxK);
            return (C716680Rx9<T>) new C716670Rx8<CHILD>(this, cls, str) { // from class: X.0Rx9
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("duplicate already contain ");
        sb.append(cls.toString());
        sb.append(" ");
        sb.append(((LinkedHashMap) this.LIZJ).get(c550301yU));
        throw new DependencyDuplicateException(StringBuilderCache.release(sb));
    }
}
