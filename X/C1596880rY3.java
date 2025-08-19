package X;

import com.bytedance.live.richcontent.model.style.ImageStyle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1596880rY3 implements InterfaceC1589480rM7 {
    public final C039O LIZ;
    public final ImageStyle LIZIZ;
    public final InterfaceC1586960rI3 LIZJ;

    public InterfaceC1586960rI3 LIZIZ() {
        return this.LIZJ;
    }

    public C039O LIZJ() {
        return this.LIZ;
    }

    public ImageStyle LIZLLL() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageContent[");
        sb.append(LIZJ());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1596880rY3(C039O payload, ImageStyle imageStyle, InterfaceC1586960rI3 interfaceC1586960rI3) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZ = payload;
        this.LIZIZ = imageStyle;
        this.LIZJ = interfaceC1586960rI3;
    }
}
