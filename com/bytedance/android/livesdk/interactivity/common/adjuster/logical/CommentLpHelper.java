package com.bytedance.android.livesdk.interactivity.common.adjuster.logical;

import X.C061G;
import X.C0ZOY;
import X.C1503405np;
import X.C1563605xX;
import X.C1593310rSI;
import X.C1593530rSe;
import X.C1598090ra0;
import X.C1621630sBy;
import X.C1685206c3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1593430rSU;
import X.InterfaceC903120ZOh;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.interactivity.common.adjuster.layoutadjust.adapter.LiveRoomEnvStateHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CommentLpHelper {
    public static final float LIZ = C1621630sBy.LIZIZ(80.0f);
    public static final int LIZIZ = C1621630sBy.LIZJ(80.0f);
    public static final int LIZJ = C1621630sBy.LIZJ(120.0f);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(319));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(320));
    public static final C1598090ra0 LJFF = new C1598090ra0(-10086, 1);

    public static int LIZ() {
        if (PadConfigUtils.LIZJ()) {
            return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd2);
        }
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd1);
    }

    public static int LIZIZ() {
        if (PadConfigUtils.LIZJ()) {
            return ((Number) LJ.getValue()).intValue();
        }
        return ((Number) LIZLLL.getValue()).intValue();
    }

    @JvmStatic
    public static final C1593310rSI LIZJ(int i, InterfaceC1593430rSU uiContext, Room room) {
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(room, "room");
        int interactLayerHeight = uiContext.getInteractLayerHeight();
        int videoBottom = uiContext.getVideoBottom();
        if (videoBottom < (interactLayerHeight * 0.2d) + ((C1621630sBy.LJJI() / 4.0d) * 3) && uiContext.isPortraitView() && videoBottom > 0) {
            return new C1593310rSI((int) (((interactLayerHeight - videoBottom) - LIZ) - i), 0, 14);
        }
        return null;
    }

    public static C1593310rSI LIZLLL(int i, InterfaceC1593430rSU uiContext, LiveRoomEnvStateHolder roomStatus) {
        C1685206c3 c1685206c3LIZLLL;
        ILivePlayerExtraRenderController.EventHub eventHubLIZLLL;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        int iLIZ;
        int videoBottom;
        int iIntValue;
        int iIntValue2;
        int i2;
        int i3;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl12;
        int iLJIIIIZZ;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl13;
        Context contextLJI;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        C0ZOY c0zoyGameExtraRenderController;
        InterfaceC1162204Zt<C1598090ra0> interfaceC1162204ZtDl14;
        Intrinsics.checkNotNullParameter(uiContext, "uiContext");
        Intrinsics.checkNotNullParameter(roomStatus, "roomStatus");
        if (PadConfigUtils.LIZJ() && OrientationUtils.LJIIL()) {
            ALogger.i("HORIZONTAL_HEIGHT_OPT", "pad horizontal use fixed height");
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ = C061G.LIZ();
            if (c1593530rSeLIZ != null && (interfaceC1162204ZtDl14 = c1593530rSeLIZ.dl1()) != null) {
                interfaceC1162204ZtDl14.setValue(LJFF);
            }
            return new C1593310rSI(LIZIZ(), 0, 14);
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (c0zoyGameExtraRenderController = currentClient.gameExtraRenderController()) != null) {
            c1685206c3LIZLLL = c0zoyGameExtraRenderController.LIZLLL();
        } else {
            c1685206c3LIZLLL = null;
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (iLivePlayerExtraRenderControllerExtraRenderController = currentClient2.extraRenderController()) != null) {
            eventHubLIZLLL = iLivePlayerExtraRenderControllerExtraRenderController.LIZLLL();
        } else {
            eventHubLIZLLL = null;
        }
        ILivePlayerClient currentClient3 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient3 != null) {
            interfaceC903120ZOhMultiRenderController = currentClient3.multiRenderController();
        } else {
            interfaceC903120ZOhMultiRenderController = null;
        }
        if (C1503405np.LIZJ() && (contextLJI = C1621630sBy.LJI()) != null) {
            iLIZ = C1503405np.LIZ(contextLJI);
        } else {
            iLIZ = 0;
        }
        float fLJIJJ = C1621630sBy.LJIJJ();
        if (interfaceC903120ZOhMultiRenderController != null && interfaceC903120ZOhMultiRenderController.isEnable()) {
            Integer value = interfaceC903120ZOhMultiRenderController.LIZLLL().LIZIZ.getValue();
            if (value != null) {
                videoBottom = value.intValue() - iLIZ;
            } else {
                videoBottom = uiContext.getVideoBottom();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multi render，videoBottom: ");
            sb.append(videoBottom / fLJIJJ);
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb));
        } else if (c1685206c3LIZLLL != null && Intrinsics.areEqual(c1685206c3LIZLLL.LIZ.getValue(), Boolean.TRUE)) {
            Integer value2 = c1685206c3LIZLLL.LIZIZ.getValue();
            if (value2 != null) {
                iIntValue2 = value2.intValue() - iLIZ;
            } else {
                iIntValue2 = 0;
            }
            videoBottom = Math.max(iIntValue2, uiContext.getVideoBottom());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("double screen，videoBottom: ");
            sb2.append(videoBottom / fLJIJJ);
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb2));
        } else if (eventHubLIZLLL != null && Intrinsics.areEqual(eventHubLIZLLL.LIZ().getValue(), Boolean.TRUE)) {
            Integer value3 = eventHubLIZLLL.getExtraViewBottom().getValue();
            if (value3 != null) {
                iIntValue = value3.intValue() - iLIZ;
            } else {
                iIntValue = 0;
            }
            videoBottom = Math.max(iIntValue, uiContext.getVideoBottom());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("double screen，videoBottom: ");
            sb3.append(videoBottom / fLJIJJ);
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb3));
        } else {
            videoBottom = uiContext.getVideoBottom() - iLIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("horizontal video，videoBottom: ");
            sb4.append(videoBottom / fLJIJJ);
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb4));
        }
        int interactLayerHeight = uiContext.getInteractLayerHeight() - iLIZ;
        float f = videoBottom;
        if (f < C1563605xX.LIZ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("videoBottom: ");
            sb5.append(f / fLJIJJ);
            sb5.append("，video bottom too high, use vertical logic");
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb5));
            return null;
        }
        int i4 = interactLayerHeight - videoBottom;
        if (i4 - LIZ() < i) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("bottom too low, use vertical logic. videoBottom: ");
            sb6.append(f / fLJIJJ);
            sb6.append("， interactivityLayerHeight: ");
            sb6.append(interactLayerHeight / fLJIJJ);
            sb6.append("，currentMarginBottom: ");
            sb6.append(i / fLJIJJ);
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb6));
            return null;
        }
        if (roomStatus.x) {
            i2 = roomStatus.y;
        } else {
            i2 = 0;
        }
        int i5 = i4 - i;
        int iLIZ2 = (i5 - LIZ()) - i2;
        if (PadConfigUtils.LIZJ()) {
            i3 = LIZJ;
        } else {
            i3 = LIZIZ;
        }
        if (iLIZ2 <= i3) {
            int iLIZIZ = LIZIZ();
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
            if (c1593530rSeLIZ2 != null && (interfaceC1162204ZtDl13 = c1593530rSeLIZ2.dl1()) != null) {
                interfaceC1162204ZtDl13.setValue(LJFF);
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("interactivityLayerHeight:");
            sb7.append(interactLayerHeight / fLJIJJ);
            sb7.append(", currentMarginBottom: ");
            sb7.append(i / fLJIJJ);
            sb7.append(", usableHeight: ");
            sb7.append(iLIZ2 / fLJIJJ);
            sb7.append("< minHeight, use fixed height");
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb7));
            return new C1593310rSI(iLIZIZ, 0, 14);
        }
        int iLIZ3 = i5 - LIZ();
        C1593530rSe.A.getClass();
        int i6 = C1593530rSe.D;
        int i7 = (iLIZ3 - i6) - i2;
        int i8 = i6 + i7;
        if (i7 > LIZIZ()) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("interactivityLayerHeight:");
            sb8.append(interactLayerHeight / fLJIJJ);
            sb8.append(",currentMarginBottom:");
            sb8.append(i / fLJIJJ);
            sb8.append(",visible Height:");
            sb8.append(i7 / fLJIJJ);
            sb8.append(" > threshold, tray down}");
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb8));
            C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
            if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtDl12 = c1593530rSeLIZ3.dl1()) != null) {
                if (PadConfigUtils.LIZJ()) {
                    iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd4);
                } else {
                    iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bd3);
                }
                interfaceC1162204ZtDl12.setValue(new C1598090ra0(i8 - iLJIIIIZZ, 2));
            }
        } else {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("interactivityLayerHeight:");
            sb9.append(interactLayerHeight / fLJIJJ);
            sb9.append(", currentMarginBottom:");
            sb9.append(i / fLJIJJ);
            sb9.append(",visible Height:");
            sb9.append(i7 / fLJIJJ);
            sb9.append(", < threshold, tray up}");
            ALogger.i("HORIZONTAL_HEIGHT_OPT", StringBuilderCache.release(sb9));
            C1593530rSe c1593530rSeLIZ4 = C061G.LIZ();
            if (c1593530rSeLIZ4 != null && (interfaceC1162204ZtDl1 = c1593530rSeLIZ4.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(LJFF);
            }
        }
        return new C1593310rSI(i8, 0, 14);
    }
}
