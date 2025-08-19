package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;

/* renamed from: X.0IPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C470290IPo {
    public final CodecStrategy.Dimension LIZ;
    public final InterfaceC470380IPx LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolveResult{vid=");
        this.LIZIZ.vid();
        sb.append((String) null);
        sb.append(", sourceType=");
        sb.append(this.LIZIZ.type());
        sb.append(", dimension=");
        sb.append(this.LIZ);
        sb.append(", correctedDimension=");
        sb.append((Object) null);
        sb.append(", urlItem=");
        sb.append((Object) null);
        sb.append(", requestItem=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C470290IPo(C470320IPr c470320IPr, CodecStrategy.Dimension dimension) {
        this.LIZIZ = c470320IPr;
        this.LIZ = dimension;
    }
}
