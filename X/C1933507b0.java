package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.revenue.toolbar.BubbleOpenLocalPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.07b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1933507b0 extends AbstractC1934607bB {
    public final String LIZ;
    public final IText LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final IImageModel LJ;
    public final IImageModel LJFF;
    public final int LJI;
    public final int LJII;
    public final Map<String, String> LJIIIIZZ;
    public final int LJIIIZ;
    public final BubbleOpenLocalPanel LJIIJ;
    public final String LJIIJJI;
    public final IImageModel LJIIL;
    public final IImageModel LJIILIIL;

    public C1933507b0() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconBubbleCommand(scheme=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", actionType=");
        sb.append(this.LJI);
        sb.append(", messageType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1933507b0(String str, IText iText, String str2, int i, IImageModel iImageModel, IImageModel iImageModel2, int i2, int i3, Map map, int i4, BubbleOpenLocalPanel bubbleOpenLocalPanel, String str3, IImageModel iImageModel3, IImageModel iImageModel4, int i5) {
        String str4 = str2;
        int i6 = i;
        IImageModel iImageModel5 = iImageModel;
        IImageModel iImageModel6 = iImageModel2;
        int i7 = i2;
        int i8 = i4;
        Map mapEmptyMap = map;
        String str5 = str3;
        BubbleOpenLocalPanel bubbleOpenLocalPanel2 = bubbleOpenLocalPanel;
        IImageModel iImageModel7 = iImageModel3;
        IText iText2 = (i5 & 2) != 0 ? null : iText;
        str4 = (i5 & 4) != 0 ? null : str4;
        i6 = (i5 & 8) != 0 ? 5 : i6;
        iImageModel5 = (i5 & 16) != 0 ? null : iImageModel5;
        iImageModel6 = (i5 & 32) != 0 ? null : iImageModel6;
        i7 = (i5 & 64) != 0 ? 0 : i7;
        int i9 = (i5 & 128) == 0 ? i3 : 0;
        mapEmptyMap = (i5 & 256) != 0 ? MapsKt__MapsKt.emptyMap() : mapEmptyMap;
        i8 = (i5 & 512) != 0 ? 1 : i8;
        bubbleOpenLocalPanel2 = (i5 & 1024) != 0 ? null : bubbleOpenLocalPanel2;
        str5 = (i5 & 2048) != 0 ? null : str5;
        iImageModel7 = (i5 & 4096) != 0 ? null : iImageModel7;
        IImageModel iImageModel8 = (i5 & 8192) == 0 ? iImageModel4 : null;
        this.LIZ = str;
        this.LIZIZ = iText2;
        this.LIZJ = str4;
        this.LIZLLL = i6;
        this.LJ = iImageModel5;
        this.LJFF = iImageModel6;
        this.LJI = i7;
        this.LJII = i9;
        this.LJIIIIZZ = mapEmptyMap;
        this.LJIIIZ = i8;
        this.LJIIJ = bubbleOpenLocalPanel2;
        this.LJIIJJI = str5;
        this.LJIIL = iImageModel7;
        this.LJIILIIL = iImageModel8;
    }
}
