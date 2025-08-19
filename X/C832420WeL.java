package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.IFlowerCountDownManager$TaskAction;
import com.ss.android.ugc.aweme.lvideo.videotask.flower.IFlowerCountDownManager$TaskState;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832420WeL {
    public final /* synthetic */ C832380WeH LIZ = C832370WeG.LIZ("fsm");
    public IFlowerCountDownManager$TaskState LIZIZ;
    public final Map<Pair<IFlowerCountDownManager$TaskState, IFlowerCountDownManager$TaskAction>, IFlowerCountDownManager$TaskState> LIZJ;

    public C832420WeL() {
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState = IFlowerCountDownManager$TaskState.IDLE;
        this.LIZIZ = iFlowerCountDownManager$TaskState;
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(5);
        Pair pair = TuplesKt.to(iFlowerCountDownManager$TaskState, IFlowerCountDownManager$TaskAction.PARSE_TASK);
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState2 = IFlowerCountDownManager$TaskState.START;
        mapCreateMapBuilder.put(pair, iFlowerCountDownManager$TaskState2);
        Pair pair2 = TuplesKt.to(iFlowerCountDownManager$TaskState2, IFlowerCountDownManager$TaskAction.SHOW_WINDOW);
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState3 = IFlowerCountDownManager$TaskState.RESUME;
        mapCreateMapBuilder.put(pair2, iFlowerCountDownManager$TaskState3);
        Pair pair3 = TuplesKt.to(iFlowerCountDownManager$TaskState3, IFlowerCountDownManager$TaskAction.START_TIMING);
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState4 = IFlowerCountDownManager$TaskState.TIMING;
        mapCreateMapBuilder.put(pair3, iFlowerCountDownManager$TaskState4);
        mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState4, IFlowerCountDownManager$TaskAction.PAUSE_TIMING), iFlowerCountDownManager$TaskState3);
        IFlowerCountDownManager$TaskAction iFlowerCountDownManager$TaskAction = IFlowerCountDownManager$TaskAction.HIDE_WINDOW;
        mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState3, iFlowerCountDownManager$TaskAction), iFlowerCountDownManager$TaskState2);
        Pair pair4 = TuplesKt.to(iFlowerCountDownManager$TaskState4, IFlowerCountDownManager$TaskAction.FINISH_TASK);
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState5 = IFlowerCountDownManager$TaskState.FINISH;
        mapCreateMapBuilder.put(pair4, iFlowerCountDownManager$TaskState5);
        mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState4, iFlowerCountDownManager$TaskAction), iFlowerCountDownManager$TaskState2);
        mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState5, IFlowerCountDownManager$TaskAction.RECEIVE_REWARD), iFlowerCountDownManager$TaskState);
        mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState5, iFlowerCountDownManager$TaskAction), iFlowerCountDownManager$TaskState);
        for (IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState6 : IFlowerCountDownManager$TaskState.values()) {
            mapCreateMapBuilder.put(TuplesKt.to(iFlowerCountDownManager$TaskState6, IFlowerCountDownManager$TaskAction.SWITCH_USER), IFlowerCountDownManager$TaskState.IDLE);
        }
        this.LIZJ = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    public final void LIZ(IFlowerCountDownManager$TaskAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C832390WeI c832390WeI = this.LIZ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doAction, state=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(action);
        c832390WeI.log(StringBuilderCache.release(sb), null);
        IFlowerCountDownManager$TaskState iFlowerCountDownManager$TaskState = this.LIZJ.get(TuplesKt.to(this.LIZIZ, action));
        if (iFlowerCountDownManager$TaskState != null) {
            C832390WeI c832390WeI2 = this.LIZ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("newState=");
            sb2.append(iFlowerCountDownManager$TaskState);
            c832390WeI2.log(StringBuilderCache.release(sb2), null);
            this.LIZIZ = iFlowerCountDownManager$TaskState;
            return;
        }
        this.LIZ.LIZ.log("state not valid", new Throwable());
    }
}
