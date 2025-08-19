package X;

/* renamed from: X.19ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21732319ug {
    public static final C21732319ug LJFF;
    public boolean LIZ = true;
    public boolean LIZIZ = true;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;

    static {
        new C21732319ug();
        C21732319ug c21732319ug = new C21732319ug();
        LJFF = c21732319ug;
        c21732319ug.LIZ = true;
        c21732319ug.LIZIZ = true;
        c21732319ug.LIZJ = false;
        c21732319ug.LIZLLL = false;
        new C21732319ug();
    }

    public static String LIZ(Class cls, String str, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(LIZ(componentType, componentType.getName(), z));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        }
        if (z) {
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                str = str.substring(iLastIndexOf + 1);
            }
            return str.replace('$', '.');
        }
        return str.replace('$', '.');
    }
}
