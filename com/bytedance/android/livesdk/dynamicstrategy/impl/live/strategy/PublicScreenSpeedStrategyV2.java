package com.bytedance.android.livesdk.dynamicstrategy.impl.live.strategy;

import X.C1592180rQT;
import X.C1592430rQs;
import X.C1592520rR1;
import X.C1592540rR3;
import X.C1594080rTX;
import X.C1620020s9N;
import X.InterfaceC1620450sA4;
import X.InterfaceC1620630sAM;
import android.text.TextUtils;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenSpeedStrategyV2 implements InterfaceC1620630sAM {
    public final DataCenter LIZ;
    public final PropertyOwner<C1594080rTX> LIZIZ;

    @Override // X.InterfaceC1620630sAM
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1620630sAM
    public final InterfaceC1620450sA4 getStrategy() {
        InterfaceC1620450sA4 interfaceC1620450sA4LIZLLL;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        String str = null;
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZ, false);
        IRoom iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(this.LIZ);
        Lazy lazy = PublicScreenABHelper.LIZ;
        if (C1592520rR1.LJI(iRoomMiddlewareRoom) == null) {
            if (zIsMiddlewareAnchor) {
                if (iRoomMiddlewareRoom == null || (roomAuthStatus2 = iRoomMiddlewareRoom.getRoomAuthStatus()) == null || roomAuthStatus2.isEnableAnchorChatDynamicSlideSpeed()) {
                    Lazy lazy2 = PublicScreenABHelper.LJI;
                    Object value = lazy2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    if (!TextUtils.isEmpty((String) value)) {
                        Object value2 = PublicScreenABHelper.LJII.getValue();
                        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                        if (((C1592540rR3) value2).LIZIZ() != null && (!r1.isEmpty())) {
                            Object value3 = lazy2.getValue();
                            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                            str = (String) value3;
                        }
                    }
                }
            } else if (iRoomMiddlewareRoom == null || (roomAuthStatus = iRoomMiddlewareRoom.getRoomAuthStatus()) == null || roomAuthStatus.isEnableChatDynamicSlideSpeed()) {
                Lazy lazy3 = PublicScreenABHelper.LJ;
                Object value4 = lazy3.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                if (!TextUtils.isEmpty((String) value4)) {
                    Object value5 = PublicScreenABHelper.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    if (((C1592540rR3) value5).LIZIZ() != null && (!r1.isEmpty())) {
                        Object value6 = lazy3.getValue();
                        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                        str = (String) value6;
                    }
                }
            }
        }
        if (str != null && (interfaceC1620450sA4LIZLLL = C1620020s9N.LIZLLL(str)) != null && TextUtils.equals(interfaceC1620450sA4LIZLLL.LIZLLL(), "public_screen_speed_strategy")) {
            return interfaceC1620450sA4LIZLLL;
        }
        return new C1592430rQs("public_screen_speed_strategy", -1);
    }

    @Override // X.InterfaceC1620630sAM
    public final void LIZ(C1594080rTX state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZJ(state);
        this.LIZIZ.LIZJ(state);
    }

    @Override // X.InterfaceC1620630sAM
    public final void LIZIZ(C1594080rTX state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LIZJ(state);
        this.LIZIZ.LIZJ(state);
    }

    public PublicScreenSpeedStrategyV2(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new PropertyOwner<>(new C1594080rTX(2, true));
    }

    public final void LIZJ(C1594080rTX c1594080rTX) {
        if (!(c1594080rTX instanceof C1592180rQT)) {
            return;
        }
        try {
            new ALambdaS863S0100000_32(c1594080rTX, 128);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.l.str.pub39", "tra1res", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("public_screen_speed_strategy", e);
        }
    }
}
