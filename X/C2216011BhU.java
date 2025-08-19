package X;

import com.dragon.reader.lib.parserlevel.processor.IPageResultProcessor;
import java.util.List;

/* renamed from: X.1BhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216011BhU implements IPageResultProcessor.Chain {
    public final IPageResultProcessor.Source LIZ;
    public final List<IPageResultProcessor> LIZIZ;
    public final int LIZJ;

    @Override // com.dragon.reader.lib.parserlevel.processor.IPageResultProcessor.Chain
    public final IPageResultProcessor.Source source() {
        return this.LIZ;
    }

    @Override // com.dragon.reader.lib.parserlevel.processor.IPageResultProcessor.Chain
    public final void proceed() {
        if (this.LIZJ >= this.LIZIZ.size()) {
            return;
        }
        this.LIZIZ.get(this.LIZJ).process(new C2216011BhU(this.LIZ, this.LIZIZ, this.LIZJ + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2216011BhU(IPageResultProcessor.Source source, List<? extends IPageResultProcessor> list, int i) {
        this.LIZ = source;
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
