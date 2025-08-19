package X;

import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1139604Rb {
    public int LIZ;
    public final List<? extends InterfaceC1139504Ra> LIZIZ;
    public final EndReason LIZJ;
    public final RoomError LIZLLL;
    public final Map<String, ? extends Object> LJ;

    public final void LIZ() {
        if (this.LIZ >= this.LIZIZ.size()) {
            return;
        }
        InterfaceC1139504Ra interfaceC1139504Ra = this.LIZIZ.get(this.LIZ);
        int i = this.LIZ + 1;
        this.LIZ = i;
        interfaceC1139504Ra.Yc(new C1139604Rb(i, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ));
    }

    public C1139604Rb(int i, List<? extends InterfaceC1139504Ra> interceptors, EndReason endReason, RoomError roomError, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        this.LIZ = i;
        this.LIZIZ = interceptors;
        this.LIZJ = endReason;
        this.LIZLLL = roomError;
        this.LJ = map;
    }
}
