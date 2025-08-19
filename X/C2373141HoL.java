package X;

import com.android.dx.util.MutabilityException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373141HoL implements InterfaceC2373151HoM {
    public final int LIZ;
    public final C2373161HoN LIZIZ;
    public final C2372971Ho4 LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // X.InterfaceC2373151HoM
    public final int getLabel() {
        return this.LIZ;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(C2374501HqX.LIZJ(this.LIZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2373141HoL(int i, C2373161HoN c2373161HoN, C2372971Ho4 c2372971Ho4, int i2) {
        int i3;
        int i4;
        if (i >= 0) {
            try {
                if (!c2373161HoN.a) {
                    int length = c2373161HoN.b.length;
                    if (length != 0) {
                        for (int i5 = length - 2; i5 >= 0; i5--) {
                            if (c2373161HoN.LJI(i5).a.LJ != 1) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("insns[");
                                sb.append(i5);
                                sb.append("] is a branch or can throw");
                                throw new IllegalArgumentException(StringBuilderCache.release(sb));
                            }
                        }
                        if (c2373161HoN.LJI(length - 1).a.LJ != 1) {
                            try {
                                if (!c2372971Ho4.a) {
                                    if (i2 >= -1) {
                                        if (i2 >= 0) {
                                            int i6 = c2372971Ho4.c;
                                            if (!c2372971Ho4.d) {
                                                i3 = 0;
                                                while (true) {
                                                    if (i3 < i6) {
                                                        if (c2372971Ho4.b[i3] == i2) {
                                                            break;
                                                        } else {
                                                            i3++;
                                                        }
                                                    } else {
                                                        i3 = -i6;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i7 = -1;
                                                i3 = i6;
                                                while (i3 > i7 + 1) {
                                                    int i8 = ((i3 - i7) >> 1) + i7;
                                                    if (i2 <= c2372971Ho4.b[i8]) {
                                                        i3 = i8;
                                                    } else {
                                                        i7 = i8;
                                                    }
                                                }
                                                if (i3 != i6) {
                                                    if (i2 != c2372971Ho4.b[i3]) {
                                                        i4 = -i3;
                                                    }
                                                } else {
                                                    i4 = -i6;
                                                }
                                                i3 = i4 - 1;
                                            }
                                            if (i3 < 0) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("primarySuccessor ");
                                                sb2.append(i2);
                                                sb2.append(" not in successors ");
                                                sb2.append(c2372971Ho4);
                                                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                            }
                                        }
                                        this.LIZ = i;
                                        this.LIZIZ = c2373161HoN;
                                        this.LIZJ = c2372971Ho4;
                                        this.LIZLLL = i2;
                                        return;
                                    }
                                    throw new IllegalArgumentException("primarySuccessor < -1");
                                }
                                throw new MutabilityException("mutable instance");
                            } catch (NullPointerException unused) {
                                throw new NullPointerException("successors == null");
                            }
                        }
                        throw new IllegalArgumentException("insns does not end with a branch or throwing instruction");
                    }
                    throw new IllegalArgumentException("insns.size() == 0");
                }
                throw new MutabilityException("mutable instance");
            } catch (NullPointerException unused2) {
                throw new NullPointerException("insns == null");
            }
        }
        throw new IllegalArgumentException("label < 0");
    }
}
