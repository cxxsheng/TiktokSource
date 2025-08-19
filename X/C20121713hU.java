package X;

import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13hU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20121713hU {
    public final SimDataBuilder LIZ;
    public String LIZIZ;
    public int LIZJ;
    public List<String> LIZLLL = new ArrayList();
    public long LJ;
    public C20121913hW LJFF;

    public final SimDataBuilder LIZ() {
        List<String> list;
        if (this.LIZIZ == null && (list = this.LIZLLL) != null && list.size() != 0) {
            this.LIZIZ = C0HGA.LIZ(this.LIZLLL.get(0));
        }
        this.LIZ.add(this);
        return this.LIZ;
    }

    public C20121713hU(SimDataBuilder simDataBuilder) {
        this.LIZ = simDataBuilder;
    }

    public final void LIZIZ(String str) {
        this.LIZLLL.clear();
        this.LIZLLL.add(str);
    }
}
