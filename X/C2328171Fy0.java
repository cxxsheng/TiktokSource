package X;

import java.util.regex.Pattern;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Fy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328171Fy0 extends AbstractC2328191Fy2 {
    public static final Pattern LJ = C2328221Fy5.LJIILJJIL;

    @Override // X.AbstractC2328191Fy2
    public final char LIZLLL() {
        return '\\';
    }

    @Override // X.AbstractC2328191Fy2
    public final Node LIZIZ() {
        this.LIZLLL++;
        if (LIZJ() == '\n') {
            C2328181Fy1 c2328181Fy1 = new C2328181Fy1();
            this.LIZLLL++;
            return c2328181Fy1;
        }
        if (this.LIZLLL < this.LIZJ.length()) {
            Pattern pattern = LJ;
            String str = this.LIZJ;
            int i = this.LIZLLL;
            if (pattern.matcher(str.substring(i, i + 1)).matches()) {
                String str2 = this.LIZJ;
                int i2 = this.LIZLLL;
                this.LIZ.getClass();
                Text text = new Text(str2.substring(i2, i2 + 1));
                this.LIZLLL++;
                return text;
            }
        }
        return LJFF("\\");
    }
}
