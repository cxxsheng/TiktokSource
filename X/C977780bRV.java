package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.GuessLikeInsertData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977780bRV extends AbstractC978990bTS<C977790bRW> {
    public float LJIIJJI = AtomicTaskPriority.GuessLikeInsertCardPriority.getPriority();
    public GuessLikeInsertData LJIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRW
            public final GuessLikeInsertData LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.guessLikeInsertCardTask.getTaskId();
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
                MutableLiveData<GuessLikeInsertData> mutableLiveData;
                Intrinsics.checkNotNullParameter(context, "context");
                GuessLikeInsertData guessLikeInsertData = this.LIZLLL;
                if (guessLikeInsertData != null && (fragment = context.LIZIZ) != null && (c977960bRnLIZ = C976230bP0.LIZ(fragment)) != null && (mutableLiveData = c977960bRnLIZ.f2758m) != null) {
                    mutableLiveData.setValue(guessLikeInsertData);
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
        GuessLikeInsertData guessLikeInsertData;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Unit unit = null;
            if (struct.getData() != null && (guessLikeInsertData = (GuessLikeInsertData) C021T.LIZ(struct.getData(), GuessLikeInsertData.class)) != null) {
                this.LJIIL = guessLikeInsertData;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.GuessLikeInsertCardTaskBuilder", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
