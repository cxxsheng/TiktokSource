package X;

import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07VK {
    public final List<C04KD> LIZ = new ArrayList();
    public final List<C04L6> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new C04L6() { // from class: X.07VJ
        @Override // X.C04L6
        public final String getTag() {
            return "RoomRotateInterceptor";
        }

        @Override // X.C04L6
        public final boolean LIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
            InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
            C078C value;
            Intrinsics.checkNotNullParameter(session, "session");
            Intrinsics.checkNotNullParameter(request, "request");
            RoomContext roomContextLIZ = session.LIZ();
            if (roomContextLIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.f6(EXTERNAL_CONFIG_TYPE.OrientationChange, "orientationChange")) {
                return true;
            }
            return false;
        }
    });

    public final void LIZJ(C04KD handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((ArrayList) this.LIZ).remove(handler);
    }

    public final void LIZLLL(C04L6 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZIZ.remove(interceptor);
    }

    public final void LIZ(C04KD handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!((ArrayList) this.LIZ).contains(handler)) {
            ((ArrayList) this.LIZ).add(handler);
        }
    }

    public final void LIZIZ(C04L6 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.LIZIZ.contains(interceptor)) {
            this.LIZIZ.add(interceptor);
        }
    }
}
