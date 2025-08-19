package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.03ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1031303ts {
    public static final String LIZ() {
        int i;
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density > 320.0f) {
            i = 201;
        } else {
            i = CameraPositionSearchWaitTime.DEFAULT;
        }
        int[] iArrLIZ = C10K4.LIZ(i);
        if (iArrLIZ == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append('_');
        sb.append(iArrLIZ[1]);
        return StringBuilderCache.release(sb);
    }
}
