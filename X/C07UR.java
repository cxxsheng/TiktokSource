package X;

import Y.AObjectS339S0100000_52;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UR {
    public final PaidSceneEnum LIZ;
    public final String LIZIZ;
    public final List<Function1<AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4>, Unit>> LIZJ;
    public final StateMachine<PaidSceneState, C07VM, C07W4> LIZLLL;

    public final PaidSceneState LIZIZ() {
        return this.LIZLLL.LIZIZ();
    }

    public final void LIZ(Function1<? super AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4>, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) this.LIZJ).add(l);
    }

    public static void LIZJ(C07UR c07ur, C07VM event) {
        c07ur.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        c07ur.LIZLLL.transition(event, null);
    }

    public C07UR(PaidSceneEnum sceneTag, PaidSceneViewEntry sceneViewEntry) {
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(sceneViewEntry, "sceneViewEntry");
        this.LIZ = sceneTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidSceneStateMachine[");
        sb.append(hashCode());
        sb.append("](");
        sb.append(sceneTag.name());
        sb.append(")(");
        sb.append(sceneViewEntry);
        sb.append(')');
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZJ = new ArrayList();
        this.LIZLLL = C909600ZfX.LIZ(new AObjectS339S0100000_52(this, 2));
    }
}
