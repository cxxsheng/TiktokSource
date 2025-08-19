package com.bytedance.android.livesdk.clearscreen.utils;

import X.C04YG;
import X.C06T7;
import X.C06TJ;
import X.C270180Abd;
import X.C919510ZvW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ClearScreenHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(266));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(261));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(262));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(259));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(260));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(264));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(265));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(263));

    public static final C06T7 LJIIJ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C06T7) value;
    }

    public static final C06TJ LJIIJJI() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C06TJ) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            boolean r0 = LIZIZ()
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L1c
            com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig$Companion r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.LJIIIIZZ
            r0.getClass()
            int r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.Companion.LIZ()
            if (r0 == r1) goto L1a
            int r1 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.Companion.LIZ()
            r0 = 3
            if (r1 != r0) goto L1c
        L1a:
            r2 = 1
        L1b:
            return r2
        L1c:
            X.06T7 r0 = LJIIJ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L1b
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZ():boolean");
    }

    public static boolean LIZIZ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            boolean r0 = LIZIZ()
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L2f
            com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig$Companion r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.LJIIIIZZ
            r0.getClass()
            int r0 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.Companion.LIZ()
            if (r0 == r1) goto L1a
            int r1 = com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveInnerMultiTabConfig.Companion.LIZ()
            r0 = 3
            if (r1 != r0) goto L2f
        L1a:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0ZvW r1 = (X.C919510ZvW) r1
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L2f
        L2d:
            r2 = 1
        L2e:
            return r2
        L2f:
            X.06T7 r0 = LJIIJ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L2e
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZLLL():boolean");
    }

    public static boolean LJII() {
        if (LIZIZ()) {
            LiveInnerMultiTabConfig.LJIIIIZZ.getClass();
            if (LiveInnerMultiTabConfig.Companion.LIZ() == 1) {
                Object value = LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (((C919510ZvW) value).LIZ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        if (!new SSettingKey<Boolean>() { // from class: X.06T9
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || dataCenter == null || !DataCenterExtensionsKt.isMergeVSRoom(dataCenter)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(DataCenter dataCenter) {
        if (LJIIL(dataCenter) && LJIIJ().LIZ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(DataCenter dataCenter) {
        if (LJIIL(dataCenter) && LJIIJ().LJII()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIIZ(DataCenter dataCenter) {
        if (LJIIL(dataCenter)) {
            Object value = LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (((Boolean) value).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIL(DataCenter dataCenter) {
        if (dataCenter == null) {
            return true;
        }
        if (DataCenterExtensionsKt.isPortrait(dataCenter, true) && !DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIILIIL(boolean z) {
        if (LIZLLL()) {
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(z, true));
        } else {
            RxBus.LIZJ().LIZ(new ToolbarClearScreenEvent(z, false));
        }
    }

    public static boolean LJIIIIZZ(DataCenter dataCenter) {
        C04YG c04yg;
        RoomContext roomContextLIZLLL;
        RoomContext roomContextLIZLLL2;
        InterfaceC1162204Zt<Integer> cleanMode;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYm1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        if (CleanScreenABUtils.canZoom() && (((roomContextLIZLLL = C04YG.LIZLLL((c04yg = RoomContext.R9), null, 0L, 3)) == null || (interfaceC1162204ZtYm1 = roomContextLIZLLL.ym1()) == null || !interfaceC1162204ZtYm1.getValue().booleanValue()) && (roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (cleanMode = roomContextLIZLLL2.getCleanMode()) != null && cleanMode.getValue().intValue() == ClearScreenConst$InteractType.PURE_CLEAR.getId() && new SSettingKey<Boolean>() { // from class: X.06T8
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue())) {
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            if (!C270180Abd.LIZ(iIntValue, 2) && !C270180Abd.LIZ(iIntValue, 4) && !C270180Abd.LIZ(iIntValue, 8) && !C270180Abd.LIZ(iIntValue, 16) && !C270180Abd.LIZ(iIntValue, 32) && !C270180Abd.LIZ(iIntValue, 64) && !C270180Abd.LIZ(iIntValue, 128) && !C270180Abd.LIZ(iIntValue, 256)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(RoomContext roomContext, DataCenter dataCenter) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!LJIIJ().LJIIIIZZ() || !LJIIJ().LIZ() || dataCenter == null || DataCenterExtensionsKt.isAnchor(dataCenter, false) || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || roomContext == null || roomContext.pn1().isMergeVSRoom() || roomContext.pn1().isMediaRoom() || (room = roomContext.getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        StreamUrl streamUrl = value.getStreamUrl();
        if (streamUrl == null || streamUrl.streamOrientation != 2) {
            StreamUrlExtra streamUrlExtraSafely = value.getStreamUrlExtraSafely();
            if (streamUrlExtraSafely.getWidth() <= streamUrlExtraSafely.getHeight()) {
                return false;
            }
        }
        return true;
    }
}
