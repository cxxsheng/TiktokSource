package X;

import android.graphics.Bitmap;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20491114zy {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final TimerTaskPendantState LIZLLL;
    public final C20486614zF LJ;
    public final Bitmap LJFF;
    public final Bitmap LJI;
    public final ActionTaskModel LJII;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20491114zy) {
            return CheckNpe.checkEqual(((C20491114zy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskTimerModel:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20491114zy(int i, int i2, int i3, TimerTaskPendantState timerTaskPendantState, C20486614zF c20486614zF, Bitmap bitmap, Bitmap bitmap2, ActionTaskModel actionTaskModel) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = timerTaskPendantState;
        this.LJ = c20486614zF;
        this.LJFF = bitmap;
        this.LJI = bitmap2;
        this.LJII = actionTaskModel;
    }
}
