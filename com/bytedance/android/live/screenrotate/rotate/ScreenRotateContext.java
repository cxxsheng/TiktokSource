package com.bytedance.android.live.screenrotate.rotate;

import X.C04YG;
import X.C07N6;
import X.C07US;
import X.C07VK;
import X.C07VR;
import X.C07VS;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1702406ep;
import X.InterfaceC1903307Qu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.screenrotate.monitor.ScreenRotateMonitor;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public final class ScreenRotateContext extends C1627510sLS implements C07VR {
    public static final Companion i = new Companion();
    public final RoomContext b;
    public final DataCenter c;
    public final CompositeDisposable d = new CompositeDisposable();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 53));
    public final C07VK f = new C07VK();
    public final ScreenRotateMonitor g;
    public final Map<C07N6, Disposable> h;

    @Override // X.C07VR
    public final C07VK Bw0() {
        return this.f;
    }

    @Override // X.C07VR
    public final Map<C07N6, Disposable> S01() {
        return this.h;
    }

    @Override // X.C07VR
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.C07VR
    public final ScreenRotateMonitor getMonitor() {
        return this.g;
    }

    @Override // X.C07VR
    public final InterfaceC1903307Qu G80() {
        return (InterfaceC1903307Qu) this.e.getValue();
    }

    public static final class Companion {
        @JvmStatic
        public static C07VR LIZ(RoomContext roomContext) {
            C07VR c07vrLIZ;
            if (roomContext == null || (c07vrLIZ = C07US.LIZ(roomContext)) == null) {
                Object objLJFF = C183P.LJFF(ScreenRotateContext.class);
                if (!(objLJFF instanceof C07VR) || (c07vrLIZ = (C07VR) objLJFF) == null) {
                    ALogger.e("ScreenRotateContext", "get screen rotate context fail");
                    return null;
                }
            }
            return c07vrLIZ;
        }

        @JvmStatic
        public static C07VR LIZIZ(DataCenter dataCenter) {
            C07VR c07vrLIZ;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL == null || (c07vrLIZ = C07US.LIZ(roomContextLIZLLL)) == null) {
                Object objLJFF = C183P.LJFF(ScreenRotateContext.class);
                if (!(objLJFF instanceof C07VR) || (c07vrLIZ = (C07VR) objLJFF) == null) {
                    ALogger.e("ScreenRotateContext", "get screen rotate context fail");
                    return null;
                }
            }
            return c07vrLIZ;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
        @JvmStatic
        public static Object LIZJ(RoomContext roomContext, DataCenter dataCenter, Function1 action) {
            ?? Invoke;
            InterfaceC1702406ep interfaceC1702406ep;
            Intrinsics.checkNotNullParameter(action, "action");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ScreenRotateContext.i.getClass();
            C07VR c07vrLIZ = LIZ(roomContext);
            if ((c07vrLIZ != null || (c07vrLIZ = LIZIZ(dataCenter)) != null) && (Invoke = action.invoke(c07vrLIZ)) != 0) {
                objectRef.element = Invoke;
            } else {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702406ep = (InterfaceC1702406ep) roomContextLIZLLL.Y5.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[173])) != null) {
                    interfaceC1702406ep.LIZ(new ALambdaS476S0200000_3(objectRef, (Ref.ObjectRef<Disposable>) action, (Function1<? super Map<String, String>, Unit>) 21));
                }
            }
            return objectRef.element;
        }
    }

    public ScreenRotateContext(RoomContext roomContext, DataCenter dataCenter) {
        boolean z;
        this.b = roomContext;
        this.c = dataCenter;
        if (C07VS.LIZ.getValue().LIZ() && !PadConfigUtils.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ScreenRotateMonitor screenRotateMonitor = null;
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            screenRotateMonitor = new ScreenRotateMonitor();
        }
        this.g = screenRotateMonitor;
        this.h = new ConcurrentHashMap();
    }
}
