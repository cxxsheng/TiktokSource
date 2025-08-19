package X;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.View;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.AbsDrawLineHandler;
import com.dragon.reader.lib.drawlevel.span.ImageSpan;
import com.dragon.reader.lib.parserlevel.model.line.AbsKeywordAdLine;
import com.dragon.reader.lib.parserlevel.model.line.LineType;
import com.dragon.reader.parser.normal.delegate.IDrawLineHandler;
import io.reactivex.Single;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216051BhY extends AbsDrawLineHandler implements IDrawLineHandler {
    @Override // com.dragon.reader.lib.drawlevel.AbsDrawLineHandler, com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int getColor(String str, int i) {
        return -1;
    }

    @Override // com.dragon.reader.lib.drawlevel.AbsDrawLineHandler, com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int[] getDisplaySize(String str, ImageSpan imageSpan, int i, int i2) {
        return new int[0];
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final AbsKeywordAdLine getKeywordAdLine(String str, String str2, Map<String, String> map) {
        return null;
    }

    @Override // com.dragon.reader.lib.drawlevel.AbsDrawLineHandler, com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final int[] getOriginalSize(String str, ImageSpan imageSpan) {
        return new int[0];
    }

    @Override // com.dragon.reader.lib.drawlevel.AbsDrawLineHandler, com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final Typeface getTypeFace(String str, LineType lineType) {
        return null;
    }

    @Override // com.dragon.reader.lib.drawlevel.AbsDrawLineHandler, com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final View getView(String str, ImageSpan imageSpan, int i, int i2) {
        return null;
    }

    public C2216051BhY(ReaderClient readerClient) {
        super(readerClient);
    }

    @Override // com.dragon.reader.parser.normal.delegate.IDrawLineHandler
    public final Single<Bitmap> getBitmap(String str, String str2) {
        Single<Bitmap> singleError = Single.error(new NotImplementedError(null, 1, null));
        Intrinsics.checkExpressionValueIsNotNull(singleError, "Single.error(NotImplementedError())");
        return singleError;
    }
}
