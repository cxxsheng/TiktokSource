package X;

import com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HP8, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HP8 {
    public TaskState LIZ = TaskState.CREATE;
    public C1HPG LIZIZ;
    public C1HPF LIZJ;

    public abstract void LIZ();

    public abstract void LIZJ();

    public abstract String LIZLLL();

    public final void LIZIZ(TaskState value) {
        C1HPG c1hpg;
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        if (value == TaskState.END) {
            C1HPG c1hpg2 = this.LIZIZ;
            if (c1hpg2 != null) {
                c1hpg2.LIZ(this);
                return;
            }
            return;
        }
        if (value != TaskState.START || (c1hpg = this.LIZIZ) == null) {
            return;
        }
        c1hpg.LIZIZ(this);
    }
}
