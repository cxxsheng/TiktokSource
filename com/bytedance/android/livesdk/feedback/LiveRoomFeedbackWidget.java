package com.bytedance.android.livesdk.feedback;

import X.C04WA;
import X.C04WE;
import X.C0ZS5;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1117404In;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveRoomFeedbackWidget extends LiveRecyclableWidget {
    public final RoomSession a;
    public Disposable b;
    public C04WA c;
    public InterfaceC1117404In d;
    public final Lazy e;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        Iterator it = ((List) this.e.getValue()).iterator();
        while (it.hasNext()) {
            C0ZS5 c0zs5LJ = ((C04WE) it.next()).LJ();
            if (c0zs5LJ != null) {
                c0zs5LJ.reset();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        for (C04WE c04we : (List) this.e.getValue()) {
            C0ZS5 c0zs5LJ = c04we.LJ();
            if (c0zs5LJ != null) {
                c0zs5LJ.reset();
            }
            c04we.onLeaveRoom();
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        this.d = null;
    }

    public final void Jg() {
        InterfaceC1117404In interfaceC1117404In;
        Pair pairLIZ = C183P.LIZ(AFLambdaS298S0000000_2.get$arr$(72));
        C183P.LIZLLL("RoomFeedbackContext", (C1627510sLS) pairLIZ.getFirst());
        this.c = (C04WA) pairLIZ.getFirst();
        this.b = (Disposable) pairLIZ.getSecond();
        C04WA c04wa = this.c;
        if (c04wa != null && (interfaceC1117404In = this.d) != null) {
            c04wa.ey(interfaceC1117404In);
        }
        for (C04WE c04we : (List) this.e.getValue()) {
            c04we.LIZIZ();
            C0ZS5 c0zs5LJ = c04we.LJ();
            if (c0zs5LJ != null) {
                c0zs5LJ.startFeedbackObserve();
            }
        }
    }

    public LiveRoomFeedbackWidget(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 102));
    }
}
