package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1CB6, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CB6 {
    public final C1CBB LIZ;
    public ViewGroup LIZIZ;
    public boolean LIZJ;

    public C1CB6(C1CBB c1cbb) {
        this.LIZ = c1cbb;
    }

    public final void LIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVideoSize: ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        AppBrandLogger.d("PAdLayout", StringBuilderCache.release(sb));
    }
}
