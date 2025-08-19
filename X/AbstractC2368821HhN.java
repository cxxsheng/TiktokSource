package X;

import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.SVG;
import com.lynx.component.svg.parser.SVGParseException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2368821HhN extends AbstractC2368961Hhb implements InterfaceC2369061Hhl {
    public List<C2369071Hhm> LJI = new ArrayList();
    public Boolean LJII;
    public Matrix LJIIIIZZ;
    public SVG.GradientSpread LJIIIZ;
    public String LJIIJ;

    @Override // X.InterfaceC2369061Hhl
    public final List<C2369071Hhm> getChildren() {
        return this.LJI;
    }

    @Override // X.InterfaceC2369061Hhl
    public final void LIZIZ(AbstractC2368961Hhb abstractC2368961Hhb) throws SVGParseException {
        if (abstractC2368961Hhb instanceof C2368871HhS) {
            this.LJI.add(abstractC2368961Hhb);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Gradient elements cannot contain ");
        sb.append(abstractC2368961Hhb);
        sb.append(" elements.");
        throw new SVGParseException(StringBuilderCache.release(sb));
    }
}
