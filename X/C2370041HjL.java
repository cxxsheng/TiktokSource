package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageCodecType;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370041HjL extends AbstractC1770460w41 {
    public final int LIZ;
    public final int LIZIZ;

    public C2370041HjL(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    @Override // X.AbstractC1770460w41
    public final String LIZIZ(String hostUrl, String uri) {
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ImageCodecType.Companion.getClass();
        String staticSuffix = ImageCodecType.WEBP.getStaticSuffix();
        String value = ImageTemplateType.CROP_CENTER.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(value);
        sb.append(':');
        sb.append(this.LIZ);
        sb.append(':');
        sb.append(this.LIZIZ);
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
