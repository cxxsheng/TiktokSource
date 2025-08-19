package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1Hso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375911Hso {
    public static final Set LJI = new HashSet(Arrays.asList("xml:lang", "rdf:resource", "rdf:ID", "rdf:bagID", "rdf:nodeID"));
    public C2375811Hse LIZ;
    public C2221671Bqc LIZIZ;
    public OutputStreamWriter LIZJ;
    public C2376001Hsx LIZLLL;
    public int LJ = 1;
    public int LJFF;

    public final void LJIIJJI(int i) throws IOException {
        this.LIZJ.write(i);
    }

    public final void LJIIL(String str) throws IOException {
        this.LIZJ.write(str);
    }

    public final void LJIILJJIL() throws IOException {
        this.LIZJ.write(this.LIZLLL.LIZLLL);
    }

    public final void LJIILL() throws IOException {
        LJIIJJI(34);
        String str = this.LIZ.a.a;
        if (str != null) {
            LIZIZ(str, true);
        }
        LJIIJJI(34);
    }

    public final void LIZLLL() throws XMPException {
        boolean z;
        C2376001Hsx c2376001Hsx = this.LIZLLL;
        int i = c2376001Hsx.LIZ;
        boolean z2 = true;
        if ((i & 3) == 2) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 3) != 3) {
            z2 = false;
        }
        if (z | z2) {
            this.LJ = 2;
        }
        if (c2376001Hsx.LIZLLL(512)) {
            if (!(this.LIZLLL.LIZLLL(16) | this.LIZLLL.LIZLLL(256))) {
                if ((this.LIZLLL.LIZJ & (this.LJ - 1)) != 0) {
                    throw new XMPException("Exact size must be a multiple of the Unicode element", 103);
                }
                return;
            }
            throw new XMPException("Inconsistent options for exact size serialize", 103);
        }
        if (this.LIZLLL.LIZLLL(32)) {
            if (this.LIZLLL.LIZLLL(16) | this.LIZLLL.LIZLLL(256)) {
                throw new XMPException("Inconsistent options for read-only packet", 103);
            }
        } else if (this.LIZLLL.LIZLLL(16)) {
            if (this.LIZLLL.LIZLLL(256)) {
                throw new XMPException("Inconsistent options for non-packet serialize", 103);
            }
        } else {
            if (this.LJFF == 0) {
                this.LJFF = this.LJ * 2048;
            }
            if (this.LIZLLL.LIZLLL(256) && !this.LIZ.LJJJLIIL("http://ns.adobe.com/xap/1.0/", "Thumbnails")) {
                this.LJFF += this.LJ * 10000;
                return;
            }
            return;
        }
        this.LJFF = 0;
    }

    /* JADX WARN: Type inference failed for: r0v69, types: [X.1Ht4] */
    public final String LJII() throws XMPException, IOException {
        int i;
        String str;
        char c;
        C2376071Ht4 c2376071Ht4;
        if (!this.LIZLLL.LIZLLL(16)) {
            LJIILIIL(0);
            LJIIL("<?xpacket begin=\"\ufeff\" id=\"W5M0MpCehiHzreSzNTczkc9d\"?>");
            LJIILJJIL();
        }
        boolean zLJIIIZ = true;
        if (!this.LIZLLL.LIZLLL(4096)) {
            LJIILIIL(0);
            LJIIL("<x:xmpmeta xmlns:x=\"adobe:ns:meta/\" x:xmptk=\"");
            this.LIZLLL.getClass();
            C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
            synchronized (C21742819wN.class) {
                if (C21742819wN.LIZIZ == null) {
                    try {
                        C21742819wN.LIZIZ = new Object() { // from class: X.1Ht4
                            public final String toString() {
                                return "Adobe XMP Core 5.1.0-jc003";
                            }
                        };
                    } catch (Throwable th) {
                        System.out.println(th);
                    }
                }
                c2376071Ht4 = C21742819wN.LIZIZ;
            }
            c2376071Ht4.getClass();
            LJIIL("Adobe XMP Core 5.1.0-jc003");
            LJIIL("\">");
            LJIILJJIL();
            i = 1;
        } else {
            i = 0;
        }
        LJIILIIL(i);
        LJIIL("<rdf:RDF xmlns:rdf=\"http://www.w3.org/1999/02/22-rdf-syntax-ns#\">");
        LJIILJJIL();
        if (this.LIZLLL.LIZLLL(128)) {
            if (this.LIZ.a.LJIIIIZZ() > 0) {
                C2375881Hsl c2375881Hsl = this.LIZ.a;
                int i2 = i + 1;
                LJIILIIL(i2);
                LJIIL("<rdf:Description rdf:about=");
                LJIILL();
                HashSet hashSet = new HashSet();
                hashSet.add("xml");
                hashSet.add("rdf");
                LJFF(c2375881Hsl, hashSet, i + 3);
                LJIIJJI(62);
                LJIILJJIL();
                Iterator itLJIILJJIL = this.LIZ.a.LJIILJJIL();
                while (itLJIILJJIL.hasNext()) {
                    Iterator itLJIILJJIL2 = ((C2375881Hsl) itLJIILJJIL.next()).LJIILJJIL();
                    while (itLJIILJJIL2.hasNext()) {
                        LJIIIIZZ((C2375881Hsl) itLJIILJJIL2.next(), this.LIZLLL.LIZLLL(128), false, i + 2);
                    }
                }
                LJIILIIL(i2);
                LJIIL("</rdf:Description>");
                LJIILJJIL();
            } else {
                LJIILIIL(i + 1);
                LJIIL("<rdf:Description rdf:about=");
                LJIILL();
                LJIIL("/>");
                LJIILJJIL();
            }
        } else {
            int i3 = i + 1;
            LJIILIIL(i3);
            LJIIL("<rdf:Description rdf:about=");
            LJIILL();
            HashSet hashSet2 = new HashSet();
            hashSet2.add("xml");
            hashSet2.add("rdf");
            Iterator itLJIILJJIL3 = this.LIZ.a.LJIILJJIL();
            while (itLJIILJJIL3.hasNext()) {
                LJFF((C2375881Hsl) itLJIILJJIL3.next(), hashSet2, i + 3);
            }
            Iterator itLJIILJJIL4 = this.LIZ.a.LJIILJJIL();
            while (itLJIILJJIL4.hasNext()) {
                zLJIIIZ &= LJIIIZ(i + 2, (C2375881Hsl) itLJIILJJIL4.next());
            }
            if (!zLJIIIZ) {
                LJIIJJI(62);
                LJIILJJIL();
                Iterator itLJIILJJIL5 = this.LIZ.a.LJIILJJIL();
                while (itLJIILJJIL5.hasNext()) {
                    LJIIJ(i + 2, (C2375881Hsl) itLJIILJJIL5.next());
                }
                LJIILIIL(i3);
                str = "</rdf:Description>";
            } else {
                str = "/>";
            }
            LJIIL(str);
            LJIILJJIL();
        }
        LJIILIIL(i);
        LJIIL("</rdf:RDF>");
        LJIILJJIL();
        if (!this.LIZLLL.LIZLLL(4096)) {
            LJIILIIL(i - 1);
            LJIIL("</x:xmpmeta>");
            LJIILJJIL();
        }
        String strRelease = "";
        if (this.LIZLLL.LIZLLL(16)) {
            return "";
        }
        for (int i4 = this.LIZLLL.LJFF; i4 > 0; i4--) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(this.LIZLLL.LJ);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("<?xpacket end=\"");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        if (this.LIZLLL.LIZLLL(32)) {
            c = 'r';
        } else {
            c = 'w';
        }
        sb3.append(c);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        sb4.append("\"?>");
        return StringBuilderCache.release(sb4);
    }

    public final void LJIILIIL(int i) throws IOException {
        for (int i2 = this.LIZLLL.LJFF + i; i2 > 0; i2--) {
            this.LIZJ.write(this.LIZLLL.LJ);
        }
    }

    public static boolean LIZJ(C2375881Hsl c2375881Hsl) {
        if (!c2375881Hsl.LJIILIIL() && !c2375881Hsl.LJIIIZ().LIZLLL(2) && !c2375881Hsl.LJIIIZ().LJIIJ() && !"[]".equals(c2375881Hsl.a)) {
            return true;
        }
        return false;
    }

    public final void LIZ(int i) throws XMPException, IOException {
        if (this.LIZLLL.LIZLLL(512)) {
            int i2 = this.LIZIZ.b + (i * this.LJ);
            int i3 = this.LJFF;
            if (i2 <= i3) {
                this.LJFF = i3 - i2;
            } else {
                throw new XMPException("Can't fit into specified packet size", 107);
            }
        }
        this.LJFF /= this.LJ;
        int length = this.LIZLLL.LIZLLL.length();
        int i4 = this.LJFF;
        if (i4 >= length) {
            int i5 = i4 - length;
            while (true) {
                this.LJFF = i5;
                int i6 = 100;
                int i7 = length + 100;
                if (i5 < i7) {
                    break;
                }
                do {
                    this.LIZJ.write(32);
                    i6--;
                } while (i6 > 0);
                LJIILJJIL();
                i5 = this.LJFF - i7;
            }
            while (i5 > 0) {
                this.LIZJ.write(32);
                i5--;
            }
            LJIILJJIL();
            return;
        }
        while (i4 > 0) {
            this.LIZJ.write(32);
            i4--;
        }
    }

    public final boolean LJIIIZ(int i, C2375881Hsl c2375881Hsl) throws IOException {
        Iterator itLJIILJJIL = c2375881Hsl.LJIILJJIL();
        boolean z = true;
        while (itLJIILJJIL.hasNext()) {
            C2375881Hsl c2375881Hsl2 = (C2375881Hsl) itLJIILJJIL.next();
            if (LIZJ(c2375881Hsl2)) {
                LJIILJJIL();
                LJIILIIL(i);
                LJIIL(c2375881Hsl2.a);
                LJIIL("=\"");
                LIZIZ(c2375881Hsl2.b, true);
                LJIIJJI(34);
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void LIZIZ(String str, boolean z) throws IOException {
        String str2;
        if (str == null) {
            str = "";
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '<' || cCharAt == '>' || cCharAt == '&' || cCharAt == '\t' || cCharAt == '\n' || cCharAt == '\r' || (z && cCharAt == '\"')) {
                StringBuffer stringBuffer = new StringBuffer((str.length() * 4) / 3);
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 != '\t' && cCharAt2 != '\n' && cCharAt2 != '\r') {
                        if (cCharAt2 != '\"') {
                            if (cCharAt2 != '&') {
                                if (cCharAt2 != '<') {
                                    if (cCharAt2 == '>') {
                                        str2 = "&gt;";
                                    }
                                } else {
                                    str2 = "&lt;";
                                }
                            } else {
                                str2 = "&amp;";
                            }
                        } else if (z) {
                            str2 = "&quot;";
                        } else {
                            str2 = "\"";
                        }
                        stringBuffer.append(str2);
                    } else {
                        stringBuffer.append("&#x");
                        stringBuffer.append(Integer.toHexString(cCharAt2).toUpperCase());
                        cCharAt2 = ';';
                    }
                    stringBuffer.append(cCharAt2);
                }
                str = stringBuffer.toString();
                LJIIL(str);
            }
        }
        LJIIL(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(int r12, X.C2375881Hsl r13) throws com.adobe.xmp.XMPException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375911Hso.LJIIJ(int, X.1Hsl):void");
    }

    public final void LJFF(C2375881Hsl c2375881Hsl, Set set, int i) throws IOException {
        if (c2375881Hsl.LJIIIZ().LJIIJJI()) {
            LJ(i, c2375881Hsl.b.substring(0, r2.length() - 1), c2375881Hsl.a, set);
        } else if (c2375881Hsl.LJIIIZ().LIZLLL(256)) {
            Iterator itLJIILJJIL = c2375881Hsl.LJIILJJIL();
            while (itLJIILJJIL.hasNext()) {
                LJ(i, ((C2375881Hsl) itLJIILJJIL.next()).a, null, set);
            }
        }
        Iterator itLJIILJJIL2 = c2375881Hsl.LJIILJJIL();
        while (itLJIILJJIL2.hasNext()) {
            LJFF((C2375881Hsl) itLJIILJJIL2.next(), set, i);
        }
        Iterator itLJIILL = c2375881Hsl.LJIILL();
        while (itLJIILL.hasNext()) {
            C2375881Hsl c2375881Hsl2 = (C2375881Hsl) itLJIILL.next();
            LJ(i, c2375881Hsl2.a, null, set);
            LJFF(c2375881Hsl2, set, i);
        }
    }

    public final void LJI(int i, C2375881Hsl c2375881Hsl, boolean z) throws IOException {
        String str;
        String str2;
        String str3;
        if (z || c2375881Hsl.LJIIL()) {
            LJIILIIL(i);
            if (z) {
                str = "<rdf:";
            } else {
                str = "</rdf:";
            }
            LJIIL(str);
            if (c2375881Hsl.LJIIIZ().LIZLLL(2048)) {
                str2 = "Alt";
            } else if (c2375881Hsl.LJIIIZ().LIZLLL(1024)) {
                str2 = "Seq";
            } else {
                str2 = "Bag";
            }
            LJIIL(str2);
            if (z && !c2375881Hsl.LJIIL()) {
                str3 = "/>";
            } else {
                str3 = ">";
            }
            LJIIL(str3);
            LJIILJJIL();
        }
    }

    public final void LJ(int i, String str, String str2, Set set) throws IOException {
        if (str2 == null) {
            C2369161Hhv c2369161Hhv = new C2369161Hhv(str);
            String str3 = c2369161Hhv.LIZ;
            if (str3 != null && str3.length() > 0) {
                str = c2369161Hhv.LIZ;
                C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(Constants.COLON_SEPARATOR);
                str2 = c2375931Hsq.LIZIZ(StringBuilderCache.release(sb));
                LJ(i, str, str2, set);
            } else {
                return;
            }
        }
        HashSet hashSet = (HashSet) set;
        if (!hashSet.contains(str)) {
            LJIILJJIL();
            LJIILIIL(i);
            LJIIL("xmlns:");
            LJIIL(str);
            LJIIL("=\"");
            LJIIL(str2);
            LJIIJJI(34);
            hashSet.add(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cf A[PHI: r7
      0x01cf: PHI (r7v4 int) = (r7v1 int), (r7v6 int) binds: [B:77:0x01ca, B:79:0x01cd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C2375881Hsl r18, boolean r19, boolean r20, int r21) throws com.adobe.xmp.XMPException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375911Hso.LJIIIIZZ(X.1Hsl, boolean, boolean, int):void");
    }
}
