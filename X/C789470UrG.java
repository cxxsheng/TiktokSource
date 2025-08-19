package X;

import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789470UrG {
    /* JADX WARN: Multi-variable type inference failed */
    public static C789490UrI LIZ(C789590UrS input) {
        Intrinsics.checkNotNullParameter(input, "input");
        C789480UrH c789480UrH = new C789480UrH();
        String group = input.LIZ;
        Intrinsics.checkNotNullParameter(group, "group");
        c789480UrH.LIZ = group;
        c789480UrH.LIZJ = 100;
        c789480UrH.LIZLLL = PageSessionHandleDelay.DEFAULT;
        c789480UrH.LJ = 0L;
        c789480UrH.LJFF = false;
        c789480UrH.LJI = input;
        c789480UrH.LIZIZ = "view_pre_create";
        AFLambdaS377S0000000_19 r = AFLambdaS377S0000000_19.get$arr$(4);
        Intrinsics.checkNotNullParameter(r, "r");
        c789480UrH.LJII = r;
        return c789480UrH.LIZ(TaskType.NEXT_THRESHOLD_PREDICT);
    }
}
