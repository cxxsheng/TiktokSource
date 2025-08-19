package X;

import X.AbstractC1811940x8v;
import X.C1442905e4;
import X.C1813630xBe;
import X.C1822560xQ3;
import X.C1822620xQ9;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.group.room.RoomUpdateReason;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.rocket.android.rtc.ui.component.BaseComponentStateHelper$headOnChangeListener$1;
import com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1;
import com.rocket.android.rtc.ui.component.XrComponentController$2;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS147S0110000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1811940x8v {
    public final String LIZ;
    public final Function0<List<InterfaceC1812000x91>> LIZIZ;
    public XrRoomInfo LIZJ;
    public final BaseComponentStateHelper$headOnChangeListener$1 LIZLLL;
    public final BaseComponentStateHelper$stateCallback$1 LJ;
    public final C1811950x8w LJFF;

    public void LIZJ(Integer num, String str) {
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    static {
        new Object() { // from class: X.0x8x
        };
    }

    public final void LIZIZ(boolean z) {
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Iterator<T> it = this.LIZIZ.invoke().iterator();
        while (it.hasNext()) {
            InterfaceC1811970x8y interfaceC1811970x8y = ((InterfaceC1812000x91) it.next()).LIZJ().LIZ.LJFF;
            if (interfaceC1811970x8y != null) {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "BaseComponentStateHelper", "handleHeadSetStateChange.", 1);
                if (z) {
                    interfaceC1811970x8y.getView().setAlpha(0.5f);
                    LIZ(interfaceC1811970x8y, true);
                } else {
                    interfaceC1811970x8y.getView().setAlpha(1.0f);
                    LIZ(interfaceC1811970x8y, false);
                    XrRoomInfo xrRoomInfo = this.LIZJ;
                    if (xrRoomInfo != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfo.LJIIIZ()) != null) {
                        xrCollectDeviceManagerLJIIIZ.LJIIIIZZ("", true);
                    }
                    Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
                    C1812620xA1.LIZ().LIZJ(true);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.rocket.android.rtc.ui.component.BaseComponentStateHelper$headOnChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0x8w] */
    public AbstractC1811940x8v(String callId, XrComponentController$2 getComponent) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(getComponent, "getComponent");
        this.LIZ = callId;
        this.LIZIZ = getComponent;
        this.LIZLLL = new InterfaceC1819680xLP() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$headOnChangeListener$1
            @Override // X.InterfaceC1819680xLP
            public final void LIZ() {
            }

            @Override // X.InterfaceC1819680xLP
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1819680xLP
            public final void LIZIZ(boolean z) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isHeadOnConnect, isConnect=");
                sb.append(z);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "BaseComponentStateHelper", StringBuilderCache.release(sb), 1);
                C1822620xQ9.LIZLLL(new ALambdaS147S0110000_36(this.LIZ, z, 15));
            }
        };
        this.LJ = new InterfaceC1813980xCD() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1
            @Override // X.InterfaceC1813980xCD
            public final void LJ(RoomState fromState, RoomState toState, Object obj) {
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                int i = C1813630xBe.LIZ[toState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    final AbstractC1811940x8v abstractC1811940x8v = this.a;
                                    C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1$onStateChanged$5
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Unit invoke() {
                                            abstractC1811940x8v.LJII();
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            final AbstractC1811940x8v abstractC1811940x8v2 = this.a;
                            C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1$onStateChanged$4
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    abstractC1811940x8v2.LJI();
                                    return Unit.INSTANCE;
                                }
                            });
                            return;
                        }
                        final AbstractC1811940x8v abstractC1811940x8v3 = this.a;
                        C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1$onStateChanged$3
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                abstractC1811940x8v3.LJ();
                                return Unit.INSTANCE;
                            }
                        });
                        return;
                    }
                    final AbstractC1811940x8v abstractC1811940x8v4 = this.a;
                    C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1$onStateChanged$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            abstractC1811940x8v4.LJFF();
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                final AbstractC1811940x8v abstractC1811940x8v5 = this.a;
                C1822620xQ9.LJ(new Function0<Unit>() { // from class: com.rocket.android.rtc.ui.component.BaseComponentStateHelper$stateCallback$1$onStateChanged$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        abstractC1811940x8v5.LIZLLL();
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.InterfaceC1813980xCD
            public final void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
                C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
            }
        };
        this.LJFF = new InterfaceC1816800xGl() { // from class: X.0x8w
            @Override // X.InterfaceC1816800xGl
            public final void LIZ(int i, String roomId) {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
            }

            @Override // X.InterfaceC1816800xGl
            public final void LIZIZ(String str, Integer num, RoomUpdateReason roomUpdateReason) {
                C1817210xHQ c1817210xHQ;
                String strName;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onExternalMemberStageChanged, uid = ");
                sb.append(str);
                sb.append(", stage = ");
                sb.append(num);
                sb.append(", reason = ");
                sb.append(roomUpdateReason);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "BaseComponentStateHelper", StringBuilderCache.release(sb), 1);
                XrRoomInfo xrRoomInfo = this.a.LIZJ;
                if (xrRoomInfo != null && (c1817210xHQ = xrRoomInfo.LJIIJJI) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uid = ");
                    sb2.append(str);
                    sb2.append(", stage = ");
                    sb2.append(num);
                    sb2.append(", updateReason = ");
                    if (roomUpdateReason != null) {
                        strName = roomUpdateReason.name();
                    } else {
                        strName = null;
                    }
                    sb2.append(strName);
                    C1817210xHQ.LIZ(c1817210xHQ, "custom_stage_changed", null, StringBuilderCache.release(sb2), 2);
                }
                this.a.LIZJ(num, str);
            }
        };
    }

    public final void LIZ(InterfaceC1811970x8y interfaceC1811970x8y, boolean z) {
        if (z) {
            interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087528));
            C1812410x9g.LJFF(C1812410x9g.LIZ, 3, interfaceC1811970x8y.getView(), interfaceC1811970x8y.getView().isEnabled(), null, this.LIZ, false, 104);
            return;
        }
        interfaceC1811970x8y.LIZJ(Integer.valueOf(R.drawable.__res_0x7f087529));
        C1812410x9g.LJFF(C1812410x9g.LIZ, 3, interfaceC1811970x8y.getView(), interfaceC1811970x8y.getView().isEnabled(), null, this.LIZ, false, 72);
    }
}
