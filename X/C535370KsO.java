package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.sticker.ab.StickerDynamicCoverShrinkExperiment;

/* renamed from: X.0KsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535370KsO {
    public static final String LIZIZ() {
        int i;
        if (((Boolean) StickerDynamicCoverShrinkExperiment.LIZ.getValue()).booleanValue()) {
            if (AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density > 320.0f) {
                i = 201;
            } else {
                i = CameraPositionSearchWaitTime.DEFAULT;
            }
            int[] iArrLIZ = C10K4.LIZ(i);
            if (iArrLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iArrLIZ[0]);
                sb.append('_');
                sb.append(iArrLIZ[1]);
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    return strRelease;
                }
            }
        }
        return "";
    }

    public static final int LIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return R.drawable.__res_0x7f08036b;
            }
            if (num.intValue() == 1) {
                return R.drawable.__res_0x7f08036a;
            }
            return R.drawable.__res_0x7f08036c;
        }
        return R.drawable.__res_0x7f08036c;
    }
}
