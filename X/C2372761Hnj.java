package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1Hnj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372761Hnj implements InterfaceC2372871Hnu, Comparable<C2372761Hnj> {
    public static final C2372761Hnj A;
    public static final C2372761Hnj B;
    public static final C2372761Hnj C;
    public static final C2372761Hnj D;
    public static final C2372761Hnj E;
    public static final C2372761Hnj F;
    public static final C2372761Hnj G;
    public static final C2372761Hnj H;
    public static final C2372761Hnj I;

    /* renamed from: J, reason: collision with root package name */
    public static final C2372761Hnj f4997J;
    public static final C2372761Hnj K;
    public static final C2372761Hnj L;
    public static final C2372761Hnj M;
    public static final C2372761Hnj N;

    /* renamed from: O, reason: collision with root package name */
    public static final C2372761Hnj f4998O;
    public static final C2372761Hnj P;
    public static final ConcurrentMap<String, C2372761Hnj> f = new ConcurrentHashMap(10000, 0.75f);
    public static final C2372761Hnj g;
    public static final C2372761Hnj h;
    public static final C2372761Hnj i;
    public static final C2372761Hnj j;
    public static final C2372761Hnj k;
    public static final C2372761Hnj l;

    /* renamed from: m, reason: collision with root package name */
    public static final C2372761Hnj f4999m;
    public static final C2372761Hnj n;
    public static final C2372761Hnj o;
    public static final C2372761Hnj p;
    public static final C2372761Hnj q;
    public static final C2372761Hnj r;
    public static final C2372761Hnj s;

    /* renamed from: t, reason: collision with root package name */
    public static final C2372761Hnj f5000t;
    public static final C2372761Hnj u;
    public static final C2372761Hnj v;
    public static final C2372761Hnj w;
    public static final C2372761Hnj x;
    public static final C2372761Hnj y;
    public static final C2372761Hnj z;
    public final String a;
    public final int b;
    public String c;
    public C2372761Hnj d;
    public C2372761Hnj e;

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return this;
    }

    @Override // X.InterfaceC2372871Hnu
    public final int LIZIZ() {
        return this.b;
    }

    public final String toString() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final int LIZLLL() {
        int i2 = this.b;
        if (i2 != 4 && i2 != 7) {
            return 1;
        }
        return 2;
    }

    public final int LIZJ() {
        int i2 = this.b;
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 6 || i2 == 8) {
            return 6;
        }
        return i2;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        switch (this.b) {
            case 0:
                return "void";
            case 1:
                return "boolean";
            case 2:
                return "byte";
            case 3:
                return "char";
            case 4:
                return "double";
            case 5:
                return "float";
            case 6:
                return "int";
            case 7:
                return "long";
            case 8:
                return "short";
            case 9:
                if (this.a.charAt(0) == '[') {
                    StringBuilder sb = StringBuilderCache.get();
                    if (this.e == null) {
                        if (this.a.charAt(0) == '[') {
                            this.e = LJ(this.a.substring(1));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("not an array type: ");
                            sb2.append(this.a);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                        }
                    }
                    sb.append(this.e.toHuman());
                    sb.append("[]");
                    return StringBuilderCache.release(sb);
                }
                if (this.c == null) {
                    if (this.b == 9) {
                        if (this.a.charAt(0) == '[') {
                            this.c = this.a;
                        } else {
                            String str = this.a;
                            this.c = str.substring(1, str.length() - 1);
                        }
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("not an object type: ");
                        sb3.append(this.a);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                    }
                }
                return this.c.replace("/", ".");
            default:
                return this.a;
        }
    }

    static {
        C2372761Hnj c2372761Hnj = new C2372761Hnj("Z", 1);
        g = c2372761Hnj;
        C2372761Hnj c2372761Hnj2 = new C2372761Hnj("B", 2);
        h = c2372761Hnj2;
        C2372761Hnj c2372761Hnj3 = new C2372761Hnj("C", 3);
        i = c2372761Hnj3;
        C2372761Hnj c2372761Hnj4 = new C2372761Hnj("D", 4);
        j = c2372761Hnj4;
        C2372761Hnj c2372761Hnj5 = new C2372761Hnj("F", 5);
        k = c2372761Hnj5;
        C2372761Hnj c2372761Hnj6 = new C2372761Hnj("I", 6);
        l = c2372761Hnj6;
        C2372761Hnj c2372761Hnj7 = new C2372761Hnj("J", 7);
        f4999m = c2372761Hnj7;
        C2372761Hnj c2372761Hnj8 = new C2372761Hnj("S", 8);
        n = c2372761Hnj8;
        o = new C2372761Hnj("V", 0);
        p = new C2372761Hnj("<null>", 9);
        q = new C2372761Hnj("<addr>", 10);
        C2372761Hnj c2372761Hnj9 = new C2372761Hnj("Ljava/lang/annotation/Annotation;", 9);
        C2372761Hnj c2372761Hnj10 = new C2372761Hnj("Ljava/lang/Class;", 9);
        r = c2372761Hnj10;
        C2372761Hnj c2372761Hnj11 = new C2372761Hnj("Ljava/lang/Cloneable;", 9);
        C2372761Hnj c2372761Hnj12 = new C2372761Hnj("Ljava/lang/invoke/MethodHandle;", 9);
        s = c2372761Hnj12;
        f5000t = new C2372761Hnj("Ljava/lang/invoke/MethodType;", 9);
        C2372761Hnj c2372761Hnj13 = new C2372761Hnj("Ljava/lang/invoke/VarHandle;", 9);
        u = c2372761Hnj13;
        C2372761Hnj c2372761Hnj14 = new C2372761Hnj("Ljava/lang/Object;", 9);
        v = c2372761Hnj14;
        C2372761Hnj c2372761Hnj15 = new C2372761Hnj("Ljava/io/Serializable;", 9);
        C2372761Hnj c2372761Hnj16 = new C2372761Hnj("Ljava/lang/String;", 9);
        w = c2372761Hnj16;
        C2372761Hnj c2372761Hnj17 = new C2372761Hnj("Ljava/lang/Throwable;", 9);
        x = c2372761Hnj17;
        C2372761Hnj c2372761Hnj18 = new C2372761Hnj("Ljava/lang/Boolean;", 9);
        y = c2372761Hnj18;
        C2372761Hnj c2372761Hnj19 = new C2372761Hnj("Ljava/lang/Byte;", 9);
        z = c2372761Hnj19;
        C2372761Hnj c2372761Hnj20 = new C2372761Hnj("Ljava/lang/Character;", 9);
        A = c2372761Hnj20;
        C2372761Hnj c2372761Hnj21 = new C2372761Hnj("Ljava/lang/Double;", 9);
        B = c2372761Hnj21;
        C2372761Hnj c2372761Hnj22 = new C2372761Hnj("Ljava/lang/Float;", 9);
        C = c2372761Hnj22;
        C2372761Hnj c2372761Hnj23 = new C2372761Hnj("Ljava/lang/Integer;", 9);
        D = c2372761Hnj23;
        C2372761Hnj c2372761Hnj24 = new C2372761Hnj("Ljava/lang/Long;", 9);
        E = c2372761Hnj24;
        C2372761Hnj c2372761Hnj25 = new C2372761Hnj("Ljava/lang/Short;", 9);
        F = c2372761Hnj25;
        C2372761Hnj c2372761Hnj26 = new C2372761Hnj("Ljava/lang/Void;", 9);
        G = c2372761Hnj26;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append("Z");
        C2372761Hnj c2372761Hnj27 = new C2372761Hnj(StringBuilderCache.release(sb), 9);
        H = c2372761Hnj27;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[");
        sb2.append("B");
        C2372761Hnj c2372761Hnj28 = new C2372761Hnj(StringBuilderCache.release(sb2), 9);
        I = c2372761Hnj28;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[");
        sb3.append("C");
        C2372761Hnj c2372761Hnj29 = new C2372761Hnj(StringBuilderCache.release(sb3), 9);
        f4997J = c2372761Hnj29;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[");
        sb4.append("D");
        C2372761Hnj c2372761Hnj30 = new C2372761Hnj(StringBuilderCache.release(sb4), 9);
        K = c2372761Hnj30;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[");
        sb5.append("F");
        C2372761Hnj c2372761Hnj31 = new C2372761Hnj(StringBuilderCache.release(sb5), 9);
        L = c2372761Hnj31;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[");
        sb6.append("I");
        C2372761Hnj c2372761Hnj32 = new C2372761Hnj(StringBuilderCache.release(sb6), 9);
        M = c2372761Hnj32;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("[");
        sb7.append("J");
        C2372761Hnj c2372761Hnj33 = new C2372761Hnj(StringBuilderCache.release(sb7), 9);
        N = c2372761Hnj33;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("[");
        sb8.append("Ljava/lang/Object;");
        C2372761Hnj c2372761Hnj34 = new C2372761Hnj(StringBuilderCache.release(sb8), 9);
        f4998O = c2372761Hnj34;
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("[");
        sb9.append("S");
        C2372761Hnj c2372761Hnj35 = new C2372761Hnj(StringBuilderCache.release(sb9), 9);
        P = c2372761Hnj35;
        LJFF(c2372761Hnj);
        LJFF(c2372761Hnj2);
        LJFF(c2372761Hnj3);
        LJFF(c2372761Hnj4);
        LJFF(c2372761Hnj5);
        LJFF(c2372761Hnj6);
        LJFF(c2372761Hnj7);
        LJFF(c2372761Hnj8);
        LJFF(c2372761Hnj9);
        LJFF(c2372761Hnj10);
        LJFF(c2372761Hnj11);
        LJFF(c2372761Hnj12);
        LJFF(c2372761Hnj13);
        LJFF(c2372761Hnj14);
        LJFF(c2372761Hnj15);
        LJFF(c2372761Hnj16);
        LJFF(c2372761Hnj17);
        LJFF(c2372761Hnj18);
        LJFF(c2372761Hnj19);
        LJFF(c2372761Hnj20);
        LJFF(c2372761Hnj21);
        LJFF(c2372761Hnj22);
        LJFF(c2372761Hnj23);
        LJFF(c2372761Hnj24);
        LJFF(c2372761Hnj25);
        LJFF(c2372761Hnj26);
        LJFF(c2372761Hnj27);
        LJFF(c2372761Hnj28);
        LJFF(c2372761Hnj29);
        LJFF(c2372761Hnj30);
        LJFF(c2372761Hnj31);
        LJFF(c2372761Hnj32);
        LJFF(c2372761Hnj33);
        LJFF(c2372761Hnj34);
        LJFF(c2372761Hnj35);
    }

    public static C2372761Hnj LJFF(C2372761Hnj c2372761Hnj) {
        C2372761Hnj c2372761HnjPutIfAbsent = f.putIfAbsent(c2372761Hnj.a, c2372761Hnj);
        if (c2372761HnjPutIfAbsent != null) {
            return c2372761HnjPutIfAbsent;
        }
        return c2372761Hnj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2372761Hnj c2372761Hnj) {
        return this.a.compareTo(c2372761Hnj.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372761Hnj)) {
            return false;
        }
        return this.a.equals(((C2372761Hnj) obj).a);
    }

    public static C2372761Hnj LJ(String str) {
        C2372761Hnj c2372761Hnj = (C2372761Hnj) ((ConcurrentHashMap) f).get(str);
        if (c2372761Hnj != null) {
            return c2372761Hnj;
        }
        try {
            char cCharAt = str.charAt(0);
            if (cCharAt == '[') {
                C2372761Hnj c2372761HnjLJ = LJ(str.substring(1));
                if (c2372761HnjLJ.d == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(c2372761HnjLJ.a);
                    c2372761HnjLJ.d = LJFF(new C2372761Hnj(StringBuilderCache.release(sb), 9));
                }
                return c2372761HnjLJ.d;
            }
            int length = str.length();
            if (cCharAt == 'L') {
                int i2 = length - 1;
                if (str.charAt(i2) == ';') {
                    for (int i3 = 1; i3 < i2; i3++) {
                        char cCharAt2 = str.charAt(i3);
                        if (cCharAt2 != '(' && cCharAt2 != ')' && cCharAt2 != '.') {
                            if (cCharAt2 != '/') {
                                if (cCharAt2 == ';' || cCharAt2 == '[') {
                                }
                            } else if (i3 == 1 || i3 == i2 || str.charAt(i3 - 1) == '/') {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("bad descriptor: ");
                                sb2.append(str);
                                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("bad descriptor: ");
                        sb3.append(str);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
                    }
                    return LJFF(new C2372761Hnj(str, 9));
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("bad descriptor: ");
            sb4.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb4));
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("descriptor is empty");
        } catch (NullPointerException unused2) {
            throw new NullPointerException("descriptor == null");
        }
    }

    public C2372761Hnj(String str, int i2) {
        if (str != null) {
            if (i2 >= 0 && i2 < 11) {
                this.a = str;
                this.b = i2;
                this.d = null;
                this.e = null;
                return;
            }
            throw new IllegalArgumentException("bad basicType");
        }
        throw new NullPointerException("descriptor == null");
    }
}
