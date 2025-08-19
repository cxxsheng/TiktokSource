package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZW implements C0T73 {
    public final Function1<Integer, Unit> LIZ;
    public final C764960Tsp LIZIZ;

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof C745500T6b) && (((C745500T6b) event).LIZJ instanceof C803202yB)) {
            Object obj = event.LIZ;
            Object obj2 = ((C745500T6b) event).LIZJ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor.Progress");
            obj2.getClass();
            int iLIZ = this.LIZIZ.LIZ(0.0f, obj);
            if (iLIZ >= 0) {
                this.LIZ.invoke(Integer.valueOf(iLIZ));
                return;
            }
            return;
        }
        if (!(event instanceof C0T6V)) {
            return;
        }
        int iLIZ2 = this.LIZIZ.LIZ(1.0f, event.LIZ);
        if (iLIZ2 < 0) {
            return;
        }
        this.LIZ.invoke(Integer.valueOf(iLIZ2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0TZW(ArrayList<C756210Tei> stageOrder, Function1<? super Integer, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(stageOrder, "stageOrder");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        this.LIZ = onProgress;
        Iterator<C756210Tei> it = stageOrder.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().LIZIZ;
        }
        this.LIZIZ = new C764960Tsp(stageOrder, i);
        Iterator<C756210Tei> it2 = stageOrder.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }
}
