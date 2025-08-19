package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.028v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5826028v {
    @JvmStatic
    public static final int LIZ() {
        int iIntValue = 0;
        try {
            Integer num = (Integer) LiveLifeSaaSUtil.LJII(Integer.TYPE, 0, "live_goods_detail_stream_auto");
            if (num != null) {
                iIntValue = num.intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.ex.liv350", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iIntValue;
    }
}
