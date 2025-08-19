package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageCodecType;
import com.ss.android.ugc.aweme.miniluna.util.image.ImageTemplateType;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370051HjM extends AbstractC1770460w41 {
    public final Integer LIZ = null;
    public final Integer LIZIZ = null;

    @Override // X.AbstractC1770460w41
    public final String LIZIZ(String hostUrl, String uri) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(hostUrl, "hostUrl");
        Intrinsics.checkNotNullParameter(uri, "uri");
        int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 4;
        ImageCodecType.Companion.getClass();
        String staticSuffix = ImageCodecType.WEBP.getStaticSuffix();
        String value = ImageTemplateType.CROP_CENTER.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(value);
        sb.append(':');
        Integer num = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = screenWidth;
        }
        sb.append(iIntValue);
        sb.append(':');
        Integer num2 = this.LIZIZ;
        if (num2 != null) {
            screenWidth = num2.intValue();
        }
        sb.append(screenWidth);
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
