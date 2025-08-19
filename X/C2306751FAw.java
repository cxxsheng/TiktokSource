package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.CompensationSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306751FAw {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Function1<Integer, Unit> LJFF;
    public final InterfaceC2306631FAk LJI;
    public final CompensationSource LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;
    public final MallBubbleMessage LJIIJ;

    public final String LIZ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", componentId=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", has compensateListener=");
        if (this.LJI != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", compensationSource=");
        sb.append(this.LJII.getSource());
        sb.append(", requestID=");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public C2306751FAw(Integer num, String str, String componentId, String bizId, String source, Function1 function1, InterfaceC2306631FAk interfaceC2306631FAk, CompensationSource compensationSource, MallBubbleMessage mallBubbleMessage, int i) {
        long jCurrentTimeMillis;
        boolean z;
        bizId = (i & 8) != 0 ? "homepage_mall" : bizId;
        interfaceC2306631FAk = (i & 64) != 0 ? null : interfaceC2306631FAk;
        compensationSource = (i & 128) != 0 ? CompensationSource.NOT_COMPENSATION : compensationSource;
        if ((i & 256) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i & 512) != 0) {
            z = true;
        } else {
            z = false;
        }
        mallBubbleMessage = (i & 1024) != 0 ? null : mallBubbleMessage;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(compensationSource, "compensationSource");
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = componentId;
        this.LIZLLL = bizId;
        this.LJ = source;
        this.LJFF = function1;
        this.LJI = interfaceC2306631FAk;
        this.LJII = compensationSource;
        this.LJIIIIZZ = jCurrentTimeMillis;
        this.LJIIIZ = z;
        this.LJIIJ = mallBubbleMessage;
    }
}
