package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1288120jW3 extends AbstractC1288080jVz {
    public final String LIZIZ = C1288110jW2.LIZJ("ro.build.version.emui");

    @Override // X.AbstractC1288080jVz
    public final String LIZ() {
        if (!TextUtils.isEmpty(this.LIZIZ) && this.LIZIZ.toLowerCase(AbstractC1288080jVz.LIZ).contains("emotionui")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append("_");
            sb.append(Build.DISPLAY);
            return StringBuilderCache.release(sb);
        }
        String str = Build.DISPLAY;
        if (str == null) {
            return "unknown";
        }
        return str;
    }
}
