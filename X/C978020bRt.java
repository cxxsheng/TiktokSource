package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task.NearbyC2InsertCardInFeedInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978020bRt extends AbstractC978990bTS<C978010bRs> {
    public float LJIIJJI = AtomicTaskPriority.FeedInsertCardPriority.getPriority();
    public NearbyC2InsertCardInFeedInfo LJIIL;

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRs
            public final NearbyC2InsertCardInFeedInfo LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.feedInsertCardTask.getTaskId();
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
                Object objCreateFailure;
                MutableLiveData<NearbyC2InsertCardInFeedInfo> mutableLiveData;
                Intrinsics.checkNotNullParameter(context, "context");
                if (this.LIZLLL != null && (fragment = context.LIZIZ) != null && fragment.getActivity() != null) {
                    try {
                        Fragment fragment2 = context.LIZIZ;
                        Intrinsics.checkNotNull(fragment2);
                        C978050bRw c978050bRwLIZ = C981900bY9.LIZ(fragment2, NearbyPageType.TAB_GROUP_BUY);
                        if (c978050bRwLIZ != null && (mutableLiveData = c978050bRwLIZ.a) != null) {
                            mutableLiveData.setValue(this.LIZLLL);
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.ho.ta.nea141", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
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
                this.LJIIL = (NearbyC2InsertCardInFeedInfo) C021T.LIZ(struct.getData(), NearbyC2InsertCardInFeedInfo.class);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.ho.ta.nea74", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
