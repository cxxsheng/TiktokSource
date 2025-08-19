package X;

import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455990nso implements InterfaceC1456010nsq {
    public final C1610110rtO a;
    public final AbstractC1455930nsi b;

    @Override // X.InterfaceC1456010nsq
    public final void getPriority() {
    }

    @Override // X.InterfaceC1456010nsq
    public final boolean onlyOnce() {
        return true;
    }

    @Override // X.InterfaceC1456010nsq
    public final AbstractC1455930nsi LJJII() {
        return this.b;
    }

    @Override // X.InterfaceC1456010nsq
    public final void h1() {
        this.a.LIZ();
    }

    @Override // X.InterfaceC1456010nsq
    public final List<TaskLevel> getLevels() {
        TaskLevel.Companion.getClass();
        return TaskLevel.aboveP2$delegate.getValue();
    }

    @Override // X.InterfaceC1456010nsq
    public final boolean enable() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtVn1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtVn1 = roomContextLIZLLL.vn1()) != null && interfaceC1162204ZtVn1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1456010nsq interfaceC1456010nsq) {
        return C1455870nsc.LIZ(this, interfaceC1456010nsq);
    }

    @Override // X.InterfaceC1456010nsq
    public final void E1(TaskLevel newLevel) {
        Intrinsics.checkNotNullParameter(newLevel, "newLevel");
        this.a.LIZJ();
    }

    public C1455990nso(C1610110rtO wrapper, AbstractC1455930nsi type) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = wrapper;
        this.b = type;
    }
}
