package X;

/* renamed from: X.1Hnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2372861Hnt implements InterfaceC2372911Hny, Comparable<AbstractC2372861Hnt> {
    public abstract int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt);

    public abstract String LJ();

    @Override // java.lang.Comparable
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(AbstractC2372861Hnt abstractC2372861Hnt) {
        Class<?> cls = getClass();
        Class<?> cls2 = abstractC2372861Hnt.getClass();
        if (cls != cls2) {
            return cls.getName().compareTo(cls2.getName());
        }
        return LIZLLL(abstractC2372861Hnt);
    }
}
