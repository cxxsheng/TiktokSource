package X;

import O.O;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiActionAndPriorityMessageBuffer;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiQueueWaitMessageBufferV2;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589600rMJ {
    public static C1588480rKV LIZJ(IRoom iRoom) {
        C1588480rKV c1588480rKV = new C1588480rKV();
        c1588480rKV.LIZ = (int) (C1621630sBy.LJJIIZ() * 14.0f);
        c1588480rKV.LIZIZ = Typeface.DEFAULT_BOLD;
        c1588480rKV.LIZLLL = new Rect(8, PublicScreenABHelper.LJIIJ().LIZ, 8, PublicScreenABHelper.LJIIJ().LIZ);
        c1588480rKV.LIZJ = (int) (C1621630sBy.LJJIIZ() * 24.0f);
        c1588480rKV.LJIIL = MessageSceneType.PUBLIC_SCREEN;
        c1588480rKV.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        c1588480rKV.LJIIIIZZ = C1621630sBy.LIZJ(13.0f);
        c1588480rKV.LJIIJ = C1621630sBy.LIZJ(24.0f);
        c1588480rKV.LJIIJJI = R.drawable.__res_0x7f086378;
        LIZ(c1588480rKV, iRoom);
        return c1588480rKV;
    }

    public static void LIZ(C1588480rKV c1588480rKV, IRoom iRoom) {
        RoomPublicScreenInfo roomPublicScreenInfoLIZIZ;
        if (iRoom != null && C2498109js.LIZ().LIZJ && (roomPublicScreenInfoLIZIZ = C0AGY.LIZIZ(iRoom)) != null) {
            String str = roomPublicScreenInfoLIZIZ.backgroundColor;
            if (str != null) {
                try {
                    c1588480rKV.LJ = true;
                    c1588480rKV.LJI = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.con1.tex40", "conmebacol", "java/lang/Exception", ProfileManager.VERSION);
                    c1588480rKV.LJ = false;
                    ALogger.e("TextMessageTracer", O.C("parse bg color ", str, " failed"), e);
                }
            }
            String str2 = roomPublicScreenInfoLIZIZ.longPressColor;
            if (str != null) {
                try {
                    c1588480rKV.LJFF = true;
                    c1588480rKV.LJII = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.int.pub.con1.tex40", "conmebacol", "java/lang/Exception", ProfileManager.VERSION);
                    c1588480rKV.LJFF = false;
                    ALogger.e("TextMessageTracer", O.C("parse pressed bg color ", str2, " failed"), e2);
                }
            }
        }
    }

    public static C1589640rMN LIZIZ(IRoom iRoom, boolean z) {
        int i;
        boolean zIsMediaRoom;
        boolean zIsMediaRoom2;
        C1590400rNb c1590400rNb;
        AbstractC1590110rN8 multiQueueWaitMessageBufferV2;
        IRoomAuthStatus roomAuthStatus;
        C1590400rNb c1590400rNb2;
        C1590310rNS c1590310rNS;
        int iIntValue;
        C1589640rMN c1589640rMN = new C1589640rMN();
        c1589640rMN.LIZIZ = !z;
        if (iRoom != null) {
            c1589640rMN.LIZ = !iRoom.isStar();
        }
        c1589640rMN.LIZLLL = z;
        c1589640rMN.LIZJ = z;
        c1589640rMN.LJ = !z;
        c1589640rMN.LJFF = !z;
        c1589640rMN.LJI = !z;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        c1589640rMN.LJII = i;
        c1589640rMN.LJIIIZ = !z;
        C1588480rKV c1588480rKV = new C1588480rKV();
        c1588480rKV.LIZ = (int) (C1621630sBy.LJJIIZ() * 14.0f);
        c1588480rKV.LIZIZ = Typeface.DEFAULT_BOLD;
        c1588480rKV.LIZJ = C1621630sBy.LIZJ(21.0f);
        c1588480rKV.LIZLLL = new Rect(8, 3, 8, 3);
        c1588480rKV.LJIIL = MessageSceneType.PUBLIC_SCREEN;
        c1588480rKV.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        c1588480rKV.LJIIIIZZ = C1621630sBy.LIZJ(13.0f);
        c1588480rKV.LJIIJ = C1621630sBy.LIZJ(24.0f);
        c1588480rKV.LJIIJJI = R.drawable.__res_0x7f086378;
        LIZ(c1588480rKV, iRoom);
        c1589640rMN.LJIIJJI = c1588480rKV;
        c1589640rMN.LJIIJ = LIZJ(iRoom);
        if (iRoom != null) {
            c1589640rMN.LJIIIIZZ = z;
            if (iRoom.isVsRoom()) {
                iIntValue = new SettingKey<Integer>() { // from class: X.04Vf
                }.getValue().intValue();
            } else if (z) {
                iIntValue = new SettingKey<Integer>() { // from class: X.04Vz
                }.getValue().intValue();
            } else {
                iIntValue = new SettingKey<Integer>() { // from class: X.04Vg
                }.getValue().intValue();
            }
            c1589640rMN.LJIILIIL = iIntValue;
            zIsMediaRoom = iRoom.isMediaRoom();
        } else {
            zIsMediaRoom = false;
        }
        c1589640rMN.LJIILL = zIsMediaRoom;
        c1589640rMN.LJIILLIIL = z;
        if (iRoom == null) {
            zIsMediaRoom2 = false;
        } else {
            zIsMediaRoom2 = iRoom.isMediaRoom();
        }
        c1589640rMN.LJIJ = new C1588910rLC(new C1589030rLO(c1589640rMN, zIsMediaRoom2, z));
        c1589640rMN.LJIJI = new C1588910rLC(new C1588920rLD(c1589640rMN));
        if (PublicScreenABHelper.LJIIIIZZ(z).LJFF) {
            multiQueueWaitMessageBufferV2 = new MultiQueueWaitMessageBufferV2(PublicScreenABHelper.LJIIIZ(z), PublicScreenABHelper.LJFF(z), iRoom, z);
        } else {
            if (z) {
                Object value = PublicScreenABHelper.LJIJJLI.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                c1590400rNb = (C1590400rNb) value;
            } else {
                Object value2 = PublicScreenABHelper.LJIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                c1590400rNb = (C1590400rNb) value2;
            }
            if (c1590400rNb.LIZ && iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.isPublicScreenMessageHeatStrategyEnable()) {
                if (z) {
                    Object value3 = PublicScreenABHelper.LJIJJLI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    c1590400rNb2 = (C1590400rNb) value3;
                    Object value4 = PublicScreenABHelper.LJJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    c1590310rNS = (C1590310rNS) value4;
                } else {
                    Object value5 = PublicScreenABHelper.LJIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    c1590400rNb2 = (C1590400rNb) value5;
                    Object value6 = PublicScreenABHelper.LJJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                    c1590310rNS = (C1590310rNS) value6;
                }
                multiQueueWaitMessageBufferV2 = new MultiActionAndPriorityMessageBuffer(c1590400rNb2, c1590310rNS, z, iRoom);
            } else {
                multiQueueWaitMessageBufferV2 = new MultiQueueWaitMessageBufferV2(PublicScreenABHelper.LJIIIZ(z), PublicScreenABHelper.LJFF(z), iRoom, z);
            }
        }
        c1589640rMN.LJIJJLI = multiQueueWaitMessageBufferV2;
        c1589640rMN.LJIJJ = new DynamicSpeedMessageUpdaterV2(iRoom, PublicScreenABHelper.LIZLLL(z), z);
        return c1589640rMN;
    }
}
