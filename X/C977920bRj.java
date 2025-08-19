package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.ScrollControlInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977920bRj extends AbstractC978990bTS<C977930bRk> {
    public float LJIIJJI = AtomicTaskPriority.NearbyC2ScrollPriority.getPriority();
    public ScrollControlInfo LJIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRk
            public final ScrollControlInfo LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.nearbyC2ScrollTask.getTaskId();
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
                MutableLiveData<ScrollControlInfo> mutableLiveData;
                Intrinsics.checkNotNullParameter(context, "context");
                ScrollControlInfo scrollControlInfo = this.LIZLLL;
                if (scrollControlInfo != null && (fragment = context.LIZIZ) != null && fragment.getActivity() != null && (c977960bRnLIZ = C976230bP0.LIZ(context.LIZIZ)) != null && (mutableLiveData = c977960bRnLIZ.a) != null) {
                    mutableLiveData.setValue(scrollControlInfo);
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
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            if (struct.getData() != null) {
                this.LJIIL = (ScrollControlInfo) C021T.LIZ(struct.getData(), ScrollControlInfo.class);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.nea143", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
