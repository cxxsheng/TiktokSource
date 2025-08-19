package X;

import android.graphics.Canvas;
import android.text.TextPaint;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.PageView;
import com.dragon.reader.lib.interfaces.IDragonRenderArgs;

/* renamed from: X.1Bhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216321Bhz implements IDragonRenderArgs {
    public final ReaderClient LIZ;
    public PageView LIZIZ;
    public Canvas LIZJ;
    public TextPaint LIZLLL;

    @Override // com.dragon.reader.lib.interfaces.IDragonRenderArgs
    public final Canvas getCanvas() {
        return this.LIZJ;
    }

    @Override // com.dragon.reader.lib.interfaces.IDragonRenderArgs
    public final TextPaint getPaint() {
        return this.LIZLLL;
    }

    @Override // com.dragon.reader.lib.interfaces.IDragonRenderArgs
    public final PageView getParent() {
        return this.LIZIZ;
    }

    @Override // com.dragon.reader.lib.interfaces.IDragonRenderArgs
    public final ReaderClient getReaderClient() {
        return this.LIZ;
    }

    public C2216321Bhz(ReaderClient readerClient, PageView pageView, Canvas canvas, TextPaint textPaint) {
        this.LIZ = readerClient;
        this.LIZIZ = pageView;
        this.LIZJ = canvas;
        this.LIZLLL = textPaint;
    }
}
