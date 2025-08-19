package X;

import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.BaseRecorder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0se7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1639080se7 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C1639060se5 LIZ;
    public final InterfaceC1639040se3 LIZIZ;
    public final InterfaceC1639040se3 LIZJ;

    public C1639080se7() {
        this.LIZIZ = new BaseRecorder() { // from class: X.0se9
            @Override // com.bytedance.android.livesdk.gift.platform.core.utils.recorder.BaseRecorder, X.InterfaceC1639040se3
            public final void LJ() {
                super.LJ();
            }
        };
        this.LIZJ = new BaseRecorder() { // from class: X.0seA
            public final int LJFF = ((Number) C1646440spz.LJJI.getValue(null, C1646440spz.LIZ[23])).intValue() * 1000;

            @Override // com.bytedance.android.livesdk.gift.platform.core.utils.recorder.BaseRecorder
            public final boolean LJIIIZ(C1639120seB record, long j) {
                Intrinsics.checkNotNullParameter(record, "record");
                if (this.LIZIZ) {
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flushTimeMs - record.startConsumeTms = ");
                    sb.append(j - record.LIZJ);
                    C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
                }
                if (super.LJIIIZ(record, j) && j - record.LIZJ > this.LJFF) {
                    return true;
                }
                return false;
            }
        };
        if (!((Boolean) C1646440spz.LJJIFFI.getValue(null, C1646440spz.LIZ[24])).booleanValue()) {
            InterfaceC1639040se3 interfaceC1639040se3 = new InterfaceC1639040se3() { // from class: X.0se6
                @Override // X.InterfaceC1639040se3
                public final void LIZ(Object msgId, String stage) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZIZ(String stage) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZJ(Object msgId, String stage, Function1<? super C1639120seB, Unit> record) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    Intrinsics.checkNotNullParameter(record, "record");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZLLL(Object msgId, String stage, C1640400sgF c1640400sgF) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LJ() {
                }

                @Override // X.InterfaceC1639040se3
                public final void LJFF(Object msgId, String stage) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LJI(Object msgId, String otherInfo) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(otherInfo, "otherInfo");
                }
            };
            this.LIZIZ = interfaceC1639040se3;
            InterfaceC1639040se3 interfaceC1639040se32 = new InterfaceC1639040se3() { // from class: X.0se6
                @Override // X.InterfaceC1639040se3
                public final void LIZ(Object msgId, String stage) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZIZ(String stage) {
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZJ(Object msgId, String stage, Function1<? super C1639120seB, Unit> record) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                    Intrinsics.checkNotNullParameter(record, "record");
                }

                @Override // X.InterfaceC1639040se3
                public final void LIZLLL(Object msgId, String stage, C1640400sgF c1640400sgF) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LJ() {
                }

                @Override // X.InterfaceC1639040se3
                public final void LJFF(Object msgId, String stage) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(stage, "stage");
                }

                @Override // X.InterfaceC1639040se3
                public final void LJI(Object msgId, String otherInfo) {
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(otherInfo, "otherInfo");
                }
            };
            this.LIZJ = interfaceC1639040se32;
            this.LIZ = new C1639060se5(interfaceC1639040se3, interfaceC1639040se32);
            return;
        }
        BaseRecorder baseRecorder = new BaseRecorder() { // from class: X.0se9
            @Override // com.bytedance.android.livesdk.gift.platform.core.utils.recorder.BaseRecorder, X.InterfaceC1639040se3
            public final void LJ() {
                super.LJ();
            }
        };
        this.LIZIZ = baseRecorder;
        BaseRecorder baseRecorder2 = new BaseRecorder() { // from class: X.0seA
            public final int LJFF = ((Number) C1646440spz.LJJI.getValue(null, C1646440spz.LIZ[23])).intValue() * 1000;

            @Override // com.bytedance.android.livesdk.gift.platform.core.utils.recorder.BaseRecorder
            public final boolean LJIIIZ(C1639120seB record, long j) {
                Intrinsics.checkNotNullParameter(record, "record");
                if (this.LIZIZ) {
                    String str = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("flushTimeMs - record.startConsumeTms = ");
                    sb.append(j - record.LIZJ);
                    C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
                }
                if (super.LJIIIZ(record, j) && j - record.LIZJ > this.LJFF) {
                    return true;
                }
                return false;
            }
        };
        this.LIZJ = baseRecorder2;
        this.LIZ = new C1639060se5(baseRecorder, baseRecorder2);
    }
}
