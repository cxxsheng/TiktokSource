package X;

import com.bytedance.android.live.commonui.LIVE_COMMUNITY_FOLD_FIX_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593460rSX {
    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIVE_COMMUNITY_FOLD_FIX_CONFIG.INSTANCE.getValue().getEnableInteractivity() && C1593380rSP.LIZ.getValue().LIZIZ) {
            return true;
        }
        return false;
    }

    public static int LIZLLL() {
        if (PublicScreenABHelper.LJJIJL && !FoldScreenUtils.LJFF()) {
            return ((Number) PublicScreenABHelper.LJJIJLIJ.getValue()).intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZ(LiveRoomEnvStateHolder roomStatus, InterfaceC1593430rSU uiContext) {
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        if (roomStatus.LJIIJJI() || !C1869107Dq.LIZ().LIZ || !uiContext.isPortraitView()) {
            return false;
        }
        if (PadConfigUtils.LIZJ() && roomStatus.LLFZ()) {
            return false;
        }
        if (roomStatus.LJJIJIIJI() && ((!roomStatus.LJJJLZIJ() || roomStatus.LJII() != 8) && !roomStatus.LJJIIJ())) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZJ(int i, InterfaceC1593430rSU uiContext, LiveRoomEnvStateHolder roomStatus, AbstractC1592670rRG heightSettingStrategy) {
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        Intrinsics.checkNotNullParameter(heightSettingStrategy, "heightSettingStrategy");
        int interactLayerHeight = uiContext.getInteractLayerHeight();
        int iIntValue = heightSettingStrategy.LIZIZ(heightSettingStrategy.LIZ().LIZIZ()).intValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjuster use height: ");
        sb.append(iIntValue);
        String string = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(string, "string");
        ALogger.i("PublicScreenStyleSetting", string);
        int i2 = C1593480rSZ.LIZ;
        int iMax = interactLayerHeight - ((iIntValue + i) + i2);
        if (roomStatus.LJJ()) {
            iMax = Math.max(iMax, C1601180rez.LJ);
        }
        if (roomStatus.LJJJJL()) {
            iMax = Math.max(iMax, roomStatus.LJIIIIZZ() + C1593480rSZ.LIZIZ);
        }
        if (roomStatus.LJIILIIL()) {
            iMax = Math.max(iMax, roomStatus.LJ());
        }
        return ((interactLayerHeight - iMax) - i2) - i;
    }
}
