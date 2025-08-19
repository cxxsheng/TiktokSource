package X;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.emoji2.text.TypefaceEmojiRasterizer;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1EpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297271EpG {
    public final C0FJB LIZ;
    public final C2297251EpE LIZIZ;
    public final C1A2I LIZJ;

    public C2297271EpG(C2297251EpE c2297251EpE, C1A2O c1a2o, C1A2H c1a2h, Set set) {
        this.LIZ = c1a2o;
        this.LIZIZ = c2297251EpE;
        this.LIZJ = c1a2h;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                int[] iArr = (int[]) it.next();
                final String str = new String(iArr, 0, iArr.length);
                LIZIZ(str, 0, str.length(), 1, true, new C0FOS<C0FOR>(str) { // from class: X.0FOR
                    public final String LIZ;

                    @Override // X.C0FOS
                    public final C0FOR getResult() {
                        return this;
                    }

                    {
                        this.LIZ = str;
                    }

                    @Override // X.C0FOS
                    public final boolean LIZ(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
                        if (TextUtils.equals(((String) charSequence).subSequence(i, i2), this.LIZ)) {
                            typefaceEmojiRasterizer.LIZJ = (typefaceEmojiRasterizer.LIZJ & 3) | 4;
                            return false;
                        }
                        return true;
                    }
                });
            }
        }
    }

    public final boolean LIZ(CharSequence charSequence, int i, int i2, TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        int i3;
        if ((typefaceEmojiRasterizer.LIZJ & 3) == 0) {
            C1A2I c1a2i = this.LIZJ;
            C2297321EpL c2297321EpLLIZJ = typefaceEmojiRasterizer.LIZJ();
            int iLIZ = c2297321EpLLIZJ.LIZ(8);
            if (iLIZ != 0) {
                c2297321EpLLIZJ.LIZIZ.getShort(iLIZ + c2297321EpLLIZJ.LIZ);
            }
            C1A2H c1a2h = (C1A2H) c1a2i;
            c1a2h.getClass();
            ThreadLocal<StringBuilder> threadLocal = C1A2H.LIZIZ;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(((String) charSequence).charAt(i));
                i++;
            }
            boolean zLIZ = C2297311EpK.LIZ(c1a2h.LIZ, sb.toString());
            int i4 = typefaceEmojiRasterizer.LIZJ & 4;
            if (zLIZ) {
                i3 = i4 | 2;
            } else {
                i3 = i4 | 1;
            }
            typefaceEmojiRasterizer.LIZJ = i3;
        }
        if ((typefaceEmojiRasterizer.LIZJ & 3) != 2) {
            return false;
        }
        return true;
    }

    public final <T> T LIZIZ(CharSequence charSequence, int i, int i2, int i3, boolean z, C0FOS<T> c0fos) {
        int i4;
        char c;
        C2297261EpF c2297261EpF = null;
        C2297281EpH c2297281EpH = new C2297281EpH(this.LIZIZ.LIZJ, false, null);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zLIZ = true;
        loop0: while (true) {
            i4 = i;
            while (i < i2 && i5 < i3 && zLIZ) {
                SparseArray<C2297261EpF> sparseArray = c2297281EpH.LIZJ.LIZ;
                if (sparseArray != null) {
                    c2297261EpF = sparseArray.get(iCodePointAt);
                }
                if (c2297281EpH.LIZ != 2) {
                    if (c2297261EpF == null) {
                        c2297281EpH.LIZ();
                        c = 1;
                    } else {
                        c2297281EpH.LIZ = 2;
                        c2297281EpH.LIZJ = c2297261EpF;
                        c2297281EpH.LJFF = 1;
                        c = 2;
                    }
                } else {
                    if (c2297261EpF != null) {
                        c2297281EpH.LIZJ = c2297261EpF;
                        c2297281EpH.LJFF++;
                    } else {
                        if (iCodePointAt == 65038) {
                            c2297281EpH.LIZ();
                        } else if (iCodePointAt != 65039) {
                            C2297261EpF c2297261EpF2 = c2297281EpH.LIZJ;
                            if (c2297261EpF2.LIZIZ != null) {
                                if (c2297281EpH.LJFF == 1) {
                                    if (c2297281EpH.LIZIZ()) {
                                        c2297281EpH.LIZLLL = c2297281EpH.LIZJ;
                                        c2297281EpH.LIZ();
                                    } else {
                                        c2297281EpH.LIZ();
                                    }
                                } else {
                                    c2297281EpH.LIZLLL = c2297261EpF2;
                                    c2297281EpH.LIZ();
                                }
                                c = 3;
                            } else {
                                c2297281EpH.LIZ();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                }
                c2297281EpH.LJ = iCodePointAt;
                if (c != 1) {
                    if (c != 2) {
                        if (z || !LIZ(charSequence, i4, i, c2297281EpH.LIZLLL.LIZIZ)) {
                            zLIZ = c0fos.LIZ(charSequence, i4, i, c2297281EpH.LIZLLL.LIZIZ);
                            i5++;
                        }
                        i4 = i;
                    } else {
                        i += Character.charCount(iCodePointAt);
                        if (i < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, i);
                        }
                    }
                    c2297261EpF = null;
                } else {
                    i = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, i);
                    }
                    c2297261EpF = null;
                }
            }
            break loop0;
        }
        if (c2297281EpH.LIZ == 2 && c2297281EpH.LIZJ.LIZIZ != null && ((c2297281EpH.LJFF > 1 || c2297281EpH.LIZIZ()) && i5 < i3 && zLIZ && (z || !LIZ(charSequence, i4, i, c2297281EpH.LIZJ.LIZIZ)))) {
            c0fos.LIZ(charSequence, i4, i, c2297281EpH.LIZJ.LIZIZ);
        }
        return c0fos.getResult();
    }
}
