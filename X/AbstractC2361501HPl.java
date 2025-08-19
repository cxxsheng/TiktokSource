package X;

import com.bytedance.android.livesdk.gamesticker.hok.anim.TaskState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2361501HPl {
    public TaskState LIZ = TaskState.CREATE;
    public InterfaceC2361511HPm LIZIZ;
    public InterfaceC2361541HPp LIZJ;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public abstract void LIZ();

    public abstract void LIZLLL();

    public abstract String LJ();

    public final void LIZJ(TaskState value) {
        InterfaceC2361511HPm interfaceC2361511HPm;
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        if (value == TaskState.END) {
            InterfaceC2361511HPm interfaceC2361511HPm2 = this.LIZIZ;
            if (interfaceC2361511HPm2 != null) {
                interfaceC2361511HPm2.LIZ(this);
                return;
            }
            return;
        }
        if (value != TaskState.START || (interfaceC2361511HPm = this.LIZIZ) == null) {
            return;
        }
        interfaceC2361511HPm.LIZIZ(this);
    }
}
