package X;

import bytedance.jvm.time.chrono.IsoChronology;
import bytedance.jvm.time.format.SignStyle;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.ChronoField;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1HrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374911HrC implements InterfaceC2374831Hr4 {
    public final InterfaceC2375211Hrg a;
    public final TextStyle b;
    public final C2375021HrN c;
    public volatile C2374861Hr7 d;

    public final String toString() {
        if (this.b == TextStyle.FULL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Text(");
            sb.append(this.a);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Text(");
        sb2.append(this.a);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(this.b);
        sb2.append(")");
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC2374831Hr4
    public final boolean format(C2375041HrP c2375041HrP, StringBuilder sb) {
        String strLIZJ;
        Long lLIZ = c2375041HrP.LIZ(this.a);
        if (lLIZ == null) {
            return false;
        }
        InterfaceC2375281Hrn interfaceC2375281Hrn = (InterfaceC2375281Hrn) c2375041HrP.LIZ.query(C2375101HrV.LIZIZ);
        if (interfaceC2375281Hrn != null && interfaceC2375281Hrn != IsoChronology.INSTANCE) {
            strLIZJ = this.c.LIZIZ(interfaceC2375281Hrn, this.a, lLIZ.longValue(), this.b, c2375041HrP.LIZIZ.LIZIZ);
        } else {
            strLIZJ = this.c.LIZJ(this.a, lLIZ.longValue(), this.b, c2375041HrP.LIZIZ.LIZIZ);
        }
        if (strLIZJ == null) {
            if (this.d == null) {
                this.d = new C2374861Hr7(this.a, 1, 19, SignStyle.NORMAL);
            }
            return this.d.format(c2375041HrP, sb);
        }
        sb.append(strLIZJ);
        return true;
    }

    public C2374911HrC(ChronoField chronoField, TextStyle textStyle, C2375021HrN c2375021HrN) {
        this.a = chronoField;
        this.b = textStyle;
        this.c = c2375021HrN;
    }

    @Override // X.InterfaceC2374831Hr4
    public final int parse(C2374881Hr9 c2374881Hr9, CharSequence charSequence, int i) {
        TextStyle textStyle;
        Iterator<Map.Entry<String, Long>> itLJ;
        int length = charSequence.length();
        if (i >= 0 && i <= length) {
            if (c2374881Hr9.LIZJ) {
                textStyle = this.b;
            } else {
                textStyle = null;
            }
            InterfaceC2375281Hrn interfaceC2375281Hrn = c2374881Hr9.LIZJ().c;
            if (interfaceC2375281Hrn == null && (interfaceC2375281Hrn = c2374881Hr9.LIZ.LJFF) == null) {
                interfaceC2375281Hrn = IsoChronology.INSTANCE;
            }
            if (interfaceC2375281Hrn != null && interfaceC2375281Hrn != IsoChronology.INSTANCE) {
                itLJ = this.c.LIZLLL(interfaceC2375281Hrn, this.a, textStyle, c2374881Hr9.LIZ.LIZIZ);
            } else {
                itLJ = this.c.LJ(this.a, textStyle, c2374881Hr9.LIZ.LIZIZ);
            }
            if (itLJ != null) {
                while (itLJ.hasNext()) {
                    Map.Entry<String, Long> next = itLJ.next();
                    String key = next.getKey();
                    if (c2374881Hr9.LJI(key, 0, charSequence, i, key.length())) {
                        return c2374881Hr9.LJFF(this.a, next.getValue().longValue(), i, i + key.length());
                    }
                }
                if (this.a == ChronoField.ERA && !c2374881Hr9.LIZJ) {
                    Iterator<InterfaceC2374931HrE> it = interfaceC2375281Hrn.eras().iterator();
                    while (it.hasNext()) {
                        String string = it.next().toString();
                        if (c2374881Hr9.LJI(string, 0, charSequence, i, string.length())) {
                            return c2374881Hr9.LJFF(this.a, r1.getValue(), i, i + string.length());
                        }
                    }
                }
                if (c2374881Hr9.LIZJ) {
                    return ~i;
                }
            }
            if (this.d == null) {
                this.d = new C2374861Hr7(this.a, 1, 19, SignStyle.NORMAL);
            }
            return this.d.parse(c2374881Hr9, charSequence, i);
        }
        throw new IndexOutOfBoundsException();
    }
}
