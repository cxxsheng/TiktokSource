package X;

import com.bytedance.livesdk.preinit.LiveInitOptNewABProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14NP, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14NP {
    public static final /* synthetic */ int LIZIZ = 0;
    public boolean LIZ;

    public final void LIZ() {
        C1295040jhD c1295040jhDLLJJJJ;
        boolean zBooleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check return isSettingEnable=");
        if (LiveInitOptNewABProxy.LIZ().LIZ()) {
            Object liveSettingValue = LiveOuterService.LLLLLLIL().getLiveSettingValue("live_plugin_preload", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
            zBooleanValue = ((Boolean) liveSettingValue).booleanValue();
        } else {
            if (LiveInitOptNewAB.LIZLLL()) {
                c1295040jhDLLJJJJ = LiveOuterService.LLLLLLIL().LLLLLIL().LIZ();
            } else {
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    c1295040jhDLLJJJJ = iLiveOuterServiceLLLLLLIL.LLJJJJ();
                }
                zBooleanValue = false;
            }
            if (c1295040jhDLLJJJJ != null) {
                Object objLIZ = c1295040jhDLLJJJJ.LIZ("live_plugin_preload", Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getLiveSettingValue(...)");
                zBooleanValue = ((Boolean) objLIZ).booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        sb.append(zBooleanValue);
        sb.append("  isFirstRefreshed =");
        sb.append(false);
        sb.append("  isLiveInit =");
        sb.append(this.LIZ);
        C14NQ.LIZ(StringBuilderCache.release(sb));
    }
}
