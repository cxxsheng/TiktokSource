package X;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.1Hnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372781Hnl implements Comparable<C2372781Hnl> {
    public static final ConcurrentMap<String, C2372781Hnl> e = new ConcurrentHashMap(10000, 0.75f);
    public final String a;
    public final C2372761Hnj b;
    public final C2374481HqV c;
    public C2374481HqV d;

    public final String toString() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final C2374481HqV LIZLLL() {
        if (this.d == null) {
            int length = this.c.b.length;
            C2374481HqV c2374481HqV = new C2374481HqV(length);
            boolean z = false;
            for (int i = 0; i < length; i++) {
                C2372761Hnj c2372761HnjLJI = this.c.LJI(i);
                int i2 = c2372761HnjLJI.b;
                if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 6 || i2 == 8) {
                    c2372761HnjLJI = C2372761Hnj.l;
                    z = true;
                }
                c2374481HqV.LJ(i, c2372761HnjLJI);
            }
            if (!z) {
                c2374481HqV = this.c;
            }
            this.d = c2374481HqV;
        }
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372781Hnl)) {
            return false;
        }
        return this.a.equals(((C2372781Hnl) obj).a);
    }

    public static C2372781Hnl LJ(String str) {
        if (str != null) {
            ConcurrentMap<String, C2372781Hnl> concurrentMap = e;
            C2372781Hnl c2372781Hnl = (C2372781Hnl) ((ConcurrentHashMap) concurrentMap).get(str);
            if (c2372781Hnl != null) {
                return c2372781Hnl;
            }
            C2372781Hnl c2372781HnlLIZJ = LIZJ(str);
            C2372781Hnl c2372781Hnl2 = (C2372781Hnl) ((ConcurrentHashMap) concurrentMap).putIfAbsent(c2372781HnlLIZJ.a, c2372781HnlLIZJ);
            if (c2372781Hnl2 != null) {
                return c2372781Hnl2;
            }
            return c2372781HnlLIZJ;
        }
        throw new NullPointerException("descriptor == null");
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2372781Hnl c2372781Hnl) {
        if (this == c2372781Hnl) {
            return 0;
        }
        int iCompareTo = this.b.a.compareTo(c2372781Hnl.b.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int length = this.c.b.length;
        int length2 = c2372781Hnl.c.b.length;
        int iMin = Math.min(length, length2);
        for (int i = 0; i < iMin; i++) {
            int iCompareTo2 = this.c.LJI(i).a.compareTo(c2372781Hnl.c.LJI(i).a);
            if (iCompareTo2 != 0) {
                return iCompareTo2;
            }
        }
        if (length < length2) {
            return -1;
        }
        if (length <= length2) {
            return 0;
        }
        return 1;
    }

    public static C2372781Hnl LIZJ(String str) {
        C2372761Hnj c2372761HnjLJ;
        int i;
        C2372781Hnl c2372781Hnl = (C2372781Hnl) ((ConcurrentHashMap) e).get(str);
        if (c2372781Hnl != null) {
            return c2372781Hnl;
        }
        int length = str.length();
        if (str.charAt(0) == '(') {
            int i2 = 0;
            int i3 = 1;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                char cCharAt = str.charAt(i3);
                if (cCharAt == ')') {
                    if (i3 != 0 && i3 != length - 1) {
                        if (str.indexOf(41, i3 + 1) == -1) {
                            C2372761Hnj[] c2372761HnjArr = new C2372761Hnj[i2];
                            int i4 = 0;
                            int i5 = 1;
                            while (true) {
                                char cCharAt2 = str.charAt(i5);
                                if (cCharAt2 == ')') {
                                    String strSubstring = str.substring(i5 + 1);
                                    ConcurrentMap<String, C2372761Hnj> concurrentMap = C2372761Hnj.f;
                                    try {
                                        if (strSubstring.equals("V")) {
                                            c2372761HnjLJ = C2372761Hnj.o;
                                        } else {
                                            c2372761HnjLJ = C2372761Hnj.LJ(strSubstring);
                                        }
                                        C2374481HqV c2374481HqV = new C2374481HqV(i4);
                                        for (int i6 = 0; i6 < i4; i6++) {
                                            c2374481HqV.LJ(i6, c2372761HnjArr[i6]);
                                        }
                                        return new C2372781Hnl(str, c2372761HnjLJ, c2374481HqV);
                                    } catch (NullPointerException unused) {
                                        throw new NullPointerException("descriptor == null");
                                    }
                                }
                                int i7 = i5;
                                while (cCharAt2 == '[') {
                                    i7++;
                                    cCharAt2 = str.charAt(i7);
                                }
                                if (cCharAt2 == 'L') {
                                    int iIndexOf = str.indexOf(59, i7);
                                    if (iIndexOf != -1) {
                                        i = iIndexOf + 1;
                                    } else {
                                        throw new IllegalArgumentException("bad descriptor");
                                    }
                                } else {
                                    i = i7 + 1;
                                }
                                c2372761HnjArr[i4] = C2372761Hnj.LJ(str.substring(i5, i));
                                i4++;
                                i5 = i;
                            }
                        } else {
                            throw new IllegalArgumentException("bad descriptor");
                        }
                    }
                } else {
                    if (cCharAt >= 'A' && cCharAt <= 'Z') {
                        i2++;
                    }
                    i3++;
                }
            }
            throw new IllegalArgumentException("bad descriptor");
        }
        throw new IllegalArgumentException("bad descriptor");
    }

    public C2372781Hnl(String str, C2372761Hnj c2372761Hnj, C2374481HqV c2374481HqV) {
        if (str != null) {
            if (c2372761Hnj != null) {
                this.a = str;
                this.b = c2372761Hnj;
                this.c = c2374481HqV;
                this.d = null;
                return;
            }
            throw new NullPointerException("returnType == null");
        }
        throw new NullPointerException("descriptor == null");
    }
}
