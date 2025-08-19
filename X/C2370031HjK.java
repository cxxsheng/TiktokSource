package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageCodecType;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370031HjK extends AbstractC1770460w41 {
    public final InterfaceC2370081HjP LIZ;
    public final ImageTemplateType LIZIZ;

    public C2370031HjK(AbstractC2195881Aq7 size, ImageTemplateType type) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = size;
        this.LIZIZ = type;
    }

    @Override // X.AbstractC1770460w41
    public final String LIZIZ(String hostUrl, String uri) {
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ImageCodecType.Companion.getClass();
        String staticSuffix = ImageCodecType.WEBP.getStaticSuffix();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(':');
        sb.append(this.LIZ.width());
        sb.append(':');
        sb.append(this.LIZ.height());
        sb.append('.');
        sb.append(staticSuffix);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(hostUrl);
        sb2.append(uri);
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }
}
