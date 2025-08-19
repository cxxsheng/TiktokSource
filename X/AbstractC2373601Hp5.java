package X;

/* renamed from: X.1Hp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373601Hp5 implements InterfaceC2372911Hny {
    public final C2374471HqU a;
    public final C2373121HoJ b;
    public final C2372881Hnv c;
    public final C2373401Hol d;

    public abstract void LIZ(InterfaceC2373711HpG interfaceC2373711HpG);

    public abstract InterfaceC2373251HoW LIZJ();

    public String LIZLLL() {
        return null;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        String strLIZLLL = LIZLLL();
        StringBuilder sb = new StringBuilder(80);
        sb.append(this.b);
        sb.append(": ");
        C2374471HqU c2374471HqU = this.a;
        String string = c2374471HqU.LJI;
        if (string == null) {
            string = c2374471HqU.toString();
        }
        sb.append(string);
        if (strLIZLLL != null) {
            sb.append("(");
            sb.append(strLIZLLL);
            sb.append(")");
        }
        if (this.c == null) {
            sb.append(" .");
        } else {
            sb.append(" ");
            sb.append(this.c.LJI(true));
        }
        sb.append(" <-");
        int length = this.d.b.length;
        if (length == 0) {
            sb.append(" .");
        } else {
            int i = 0;
            do {
                sb.append(" ");
                sb.append(this.d.LJI(i).LJI(true));
                i++;
            } while (i < length);
        }
        return sb.toString();
    }

    public final String toString() {
        String strLIZLLL = LIZLLL();
        StringBuilder sb = new StringBuilder(80);
        sb.append("Insn{");
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.a);
        if (strLIZLLL != null) {
            sb.append(' ');
            sb.append(strLIZLLL);
        }
        sb.append(" :: ");
        C2372881Hnv c2372881Hnv = this.c;
        if (c2372881Hnv != null) {
            sb.append(c2372881Hnv);
            sb.append(" <- ");
        }
        sb.append(this.d);
        sb.append('}');
        return sb.toString();
    }

    public AbstractC2373601Hp5(C2374471HqU c2374471HqU, C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv, C2373401Hol c2373401Hol) {
        if (c2374471HqU != null) {
            if (c2373121HoJ != null) {
                if (c2373401Hol != null) {
                    this.a = c2374471HqU;
                    this.b = c2373121HoJ;
                    this.c = c2372881Hnv;
                    this.d = c2373401Hol;
                    return;
                }
                throw new NullPointerException("sources == null");
            }
            throw new NullPointerException("position == null");
        }
        throw new NullPointerException("opcode == null");
    }
}
