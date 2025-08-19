package X;

import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1288130jW4 extends AbstractC1288080jVz {
    public final String LIZIZ = C1288110jW2.LIZJ("ro.letv.release.version");

    @Override // X.AbstractC1288080jVz
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eui_");
        sb.append(this.LIZIZ);
        sb.append("_");
        sb.append(Build.DISPLAY);
        return StringBuilderCache.release(sb);
    }
}
