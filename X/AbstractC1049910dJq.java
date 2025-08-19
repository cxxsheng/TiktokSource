package X;

import X.AbstractC1049810dJg;
import X.AbstractC1049910dJq;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;

/* renamed from: X.0dJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1049910dJq<T extends AbstractC1049810dJg, B extends AbstractC1049910dJq<T, B>> {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public List<? extends TextExtraStruct> LIZLLL;
    public String LJ;
    public String LJI;
    public int LJFF = -1;
    public String LJII = "";

    public abstract C1049900dJp LIZ();

    public final B LIZIZ(int i) {
        this.LJFF = i;
        return LIZ();
    }

    public final B LIZJ(String str) {
        this.LJI = str;
        return LIZ();
    }

    public final B LIZLLL(String str) {
        this.LIZJ = str;
        return LIZ();
    }

    public final B LJ(String str) {
        this.LJ = str;
        return LIZ();
    }

    public final B LJFF(String str) {
        this.LIZIZ = str;
        return LIZ();
    }
}
