package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageCodecType;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1HjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370061HjN extends AbstractC1770460w41 {
    @Override // X.AbstractC1770460w41
    public final String LIZIZ(String hostUrl, String uri) {
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ImageCodecType.Companion.getClass();
        String staticSuffix = ImageCodecType.WEBP.getStaticSuffix();
        String value = ImageTemplateType.CROP_CENTER.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(value);
        sb.append(':');
        sb.append(iRoundToInt);
        sb.append(':');
        sb.append(iRoundToInt);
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
