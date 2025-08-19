package X;

import com.dragon.reader.lib.parserlevel.model.line.IDragonLine;
import com.dragon.reader.parser.normal.line.BackgroundLine;
import com.dragon.reader.parser.normal.page.PageData;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Bh7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2215781Bh7 {
    public int LIZ;
    public BackgroundLine LIZIZ;
    public List<IDragonLine> LIZJ = new ArrayList();

    public final boolean LIZIZ() {
        if (this.LIZIZ == null && this.LIZJ.size() <= 0) {
            return false;
        }
        return true;
    }

    public final PageData LIZJ() {
        int i = this.LIZ;
        this.LIZ = i + 1;
        PageData pageData = new PageData(i, this.LIZJ);
        BackgroundLine backgroundLine = this.LIZIZ;
        if (backgroundLine != null) {
            backgroundLine.parentPage = pageData;
        }
        pageData.setBackgroundLine(backgroundLine);
        this.LIZIZ = null;
        this.LIZJ = new ArrayList();
        return pageData;
    }

    public C2215781Bh7(int i) {
        this.LIZ = i;
    }

    public final void LIZ(IDragonLine iDragonLine) {
        if (iDragonLine instanceof BackgroundLine) {
            this.LIZIZ = (BackgroundLine) iDragonLine;
        } else {
            ((ArrayList) this.LIZJ).add(iDragonLine);
        }
    }
}
