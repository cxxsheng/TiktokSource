package X;

import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ek8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294091Ek8 implements InterfaceC1769506pe {
    public float LIZIZ;
    public BacktrackState LIZ = BacktrackState.IDLE;
    public final ArrayList<InterfaceC2294171EkG> LIZJ = new ArrayList<>();

    @Override // X.InterfaceC1769506pe
    public final BacktrackState LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1769506pe
    public final float LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1769506pe
    public final void LIZIZ(InterfaceC2294171EkG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC2294171EkG> arrayList = this.LIZJ;
        if (arrayList != null) {
            arrayList.add(listener);
        }
    }

    public final void LIZLLL(InterfaceC2294171EkG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC2294171EkG> arrayList = this.LIZJ;
        if (arrayList != null) {
            arrayList.remove(listener);
        }
    }

    public final void LJ(float f) {
        this.LIZIZ = f;
        ArrayList<InterfaceC2294171EkG> arrayList = this.LIZJ;
        if (arrayList != null) {
            Iterator<InterfaceC2294171EkG> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onProgressChange(f);
            }
        }
    }

    public final void LJFF(BacktrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        ArrayList<InterfaceC2294171EkG> arrayList = this.LIZJ;
        if (arrayList != null) {
            Iterator<InterfaceC2294171EkG> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onStatusChange(state);
            }
        }
    }
}
