package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0np3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453660np3 implements C07VH, InterfaceC638270Oty {
    public final InterfaceC1453780npF a;
    public final C1453840npL b;
    public RoomCreateStatusHelper c;

    @Override // X.C07VH
    public final void onStop() {
        RoomCreateStatusHelper roomCreateStatusHelper = this.c;
        if (roomCreateStatusHelper != null) {
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.DESTROY_SHELL_FRAGMENT;
        }
    }

    public final boolean LIZ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
        Integer value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.getDataCenter(), 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtCm1 = roomContextLIZLLL.cm1()) != null && (value = interfaceC1162204ZtCm1.getValue()) != null) {
            if (value.intValue() == 1 || value.intValue() == 2 || value.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C07VH
    public final void onStart() {
        FragmentActivity fragmentActivityLIZ;
        this.a.LJII(Reflection.getOrCreateKotlinClass(C1453660np3.class), this.a.getScope());
        ALogger.i("BroadcastInLiveInstanceScope", "RoomCreateStatusHelperService start");
        if (C1554005vz.LIZ.getValue().booleanValue() && (fragmentActivityLIZ = this.b.LIZ()) != null) {
            RoomCreateStatusHelper roomCreateStatusHelper = (RoomCreateStatusHelper) ViewModelProviders.of(fragmentActivityLIZ).get(RoomCreateStatusHelper.class);
            roomCreateStatusHelper.Zk1();
            this.c = roomCreateStatusHelper;
        }
    }

    public C1453660np3(InterfaceC1453780npF instance, C1453840npL env) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(env, "env");
        this.a = instance;
        this.b = env;
    }
}
