package X;

import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Aje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275150Aje {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(LiveVerticalViewPager liveVerticalViewPager, String str, long j) {
        if (liveVerticalViewPager != null && C1149404Uv.LIZ.booleanValue() && liveVerticalViewPager.getOffscreenPageLimit() <= 0) {
            liveVerticalViewPager.setOffscreenPageLimit(1);
            if (j > 0) {
                Map<Long, C283180Awb> map = C283170Awa.LIZ;
                if (C283170Awa.LIZJ.booleanValue() && str != null) {
                    C283170Awa.LIZIZ.put(Long.valueOf(j), str);
                }
            }
        }
    }
}
