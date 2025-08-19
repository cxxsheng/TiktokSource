package com.bytedance.android.livesdk.chatroom.newcontainer.business.common;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C272390AfC;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SessionPreloadBusiness extends C04Q7<C272390AfC> {
    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomSessionTaskConst_live_room_preload_setting_data";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C272390AfC();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        C0BC0<C1161304Zk, C272390AfC> c0bc0 = new C0BC0<C1161304Zk, C272390AfC>() { // from class: X.0AeV
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SettingConfigPreloadTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                C272390AfC c272390AfCLJ = LJ();
                if (c272390AfCLJ != null) {
                    Boolean value = C273410Agq.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    c272390AfCLJ.LJFF = value.booleanValue();
                }
                C272390AfC c272390AfCLJ2 = LJ();
                if (c272390AfCLJ2 != null) {
                    c272390AfCLJ2.LIZJ = C275870Ako.LIZ.getValue();
                }
                C272390AfC c272390AfCLJ3 = LJ();
                if (c272390AfCLJ3 != null) {
                    c272390AfCLJ3.LIZLLL = LiveConfigSettingKeysCollection$LIVE_INNER_SLIDE_STUTTER_OPT.INSTANCE.getValue();
                }
                C272390AfC c272390AfCLJ4 = LJ();
                if (c272390AfCLJ4 != null) {
                    c272390AfCLJ4.LJ = C274440AiV.LIZ.getValue();
                }
                float fLIZLLL = C273550Ah4.LIZ.getValue().LIZLLL();
                if (fLIZLLL > 0.0f) {
                    C272390AfC c272390AfCLJ5 = LJ();
                    if (c272390AfCLJ5 != null) {
                        c272390AfCLJ5.LJI = fLIZLLL;
                    }
                    C272390AfC c272390AfCLJ6 = LJ();
                    if (c272390AfCLJ6 != null) {
                        c272390AfCLJ6.LJII = 1 - fLIZLLL;
                    }
                }
            }
        };
        ?? r0 = this.a;
        if (r0 != 0) {
            c0bc0.LJFF = r0;
        }
        arrayList.add(c0bc0);
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(this, 185));
            return null;
        }
        return null;
    }
}
