package com.bytedance.android.live.broadcast.context;

import X.AbstractC1459950nzC;
import X.C04YG;
import X.C1459830nz0;
import X.C1459850nz2;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC1460000nzH;
import X.InterfaceC1702406ep;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class InteractToolsBaseContext implements InterfaceC1429805bx {
    public final Context a;
    public final Lazy b;
    public final CompositeDisposable c;
    public final C1459830nz0 d;
    public final long e;
    public C1459850nz2 f;

    public abstract void LIZLLL(C1459850nz2 c1459850nz2);

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return (Lifecycle) this.b.getValue();
    }

    public void LIZIZ() {
        this.c.clear();
        C1459850nz2 c1459850nz2 = this.f;
        if (c1459850nz2 != null) {
            Iterator<AbstractC1459950nzC<?>> it = c1459850nz2.LIZIZ.iterator();
            while (it.hasNext()) {
                AbstractC1459950nzC<?> next = it.next();
                IMessageManager iMessageManager = c1459850nz2.LIZ;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(next.LIZ);
                }
            }
            c1459850nz2.LIZIZ.clear();
        }
    }

    public final void LIZ(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.c.add(d);
    }

    public InteractToolsBaseContext(Context context) {
        long roomId;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Room> room2;
        Room value;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 113));
        this.c = new CompositeDisposable();
        this.d = new C1459830nz0(this);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value = room2.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        this.e = roomId;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            room.getValue();
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL3.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 126));
        }
    }

    public final void LJ(String eventName, InterfaceC1460000nzH executor) {
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(executor, "executor");
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        if (c1486130ofQ != null && (iHostLiveOpenPlatformLJIJJ = c1486130ofQ.LJIJJ()) != null) {
            iHostLiveOpenPlatformLJIJJ.registerLiveMethod(eventName, executor);
        }
    }
}
