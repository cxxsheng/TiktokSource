package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0se5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639060se5 implements InterfaceC1639040se3 {
    public final InterfaceC1639040se3[] LIZ;

    @Override // X.InterfaceC1639040se3
    public final void LJ() {
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LJ();
        }
    }

    public C1639060se5(InterfaceC1639040se3... recorder) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        this.LIZ = recorder;
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZIZ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LIZIZ(stage);
        }
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZ(Object msgId, String stage) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LIZ(msgId, stage);
        }
    }

    @Override // X.InterfaceC1639040se3
    public final void LJFF(Object msgId, String stage) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LJFF(msgId, stage);
        }
    }

    @Override // X.InterfaceC1639040se3
    public final void LJI(Object msgId, String otherInfo) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(otherInfo, "otherInfo");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LJI(msgId, otherInfo);
        }
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZJ(Object msgId, String stage, Function1<? super C1639120seB, Unit> record) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(record, "record");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LIZJ(msgId, stage, record);
        }
    }

    @Override // X.InterfaceC1639040se3
    public final void LIZLLL(Object msgId, String stage, C1640400sgF c1640400sgF) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        for (InterfaceC1639040se3 interfaceC1639040se3 : this.LIZ) {
            interfaceC1639040se3.LIZLLL(msgId, stage, c1640400sgF);
        }
    }
}
