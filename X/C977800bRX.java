package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977800bRX extends AbstractC978990bTS<C977810bRY> {
    public float LJIIJJI = AtomicTaskPriority.GrouponTaskRequestPriority.getPriority();
    public Map<String, ? extends Object> LJIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRY
            public final Map<String, Object> LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.grouponTaskRequestTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIL;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                Fragment fragment;
                C977960bRn c977960bRnLIZ;
                MutableLiveData<Map<String, Object>> mutableLiveData;
                Intrinsics.checkNotNullParameter(context, "context");
                Map<String, Object> map = this.LIZLLL;
                if (map != null && (fragment = context.LIZIZ) != null && (c977960bRnLIZ = C976230bP0.LIZ(fragment)) != null && (mutableLiveData = c977960bRnLIZ.l) != null) {
                    mutableLiveData.setValue(map);
                }
            }
        };
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIJJI = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Map<String, ? extends Object> map = (Map) C021T.LIZ(struct.getData(), Map.class);
            Unit unit = null;
            if (map != null) {
                if (!(map instanceof Map)) {
                    map = null;
                }
                this.LJIIL = map;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.GrouponTaskRequestTaskBuilder", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
