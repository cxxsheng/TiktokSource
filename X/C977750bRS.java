package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.FeedPartyRefreshParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977750bRS extends AbstractC978990bTS<C977740bRR> {
    public FeedPartyRefreshParams LJIIJJI;

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new C977740bRR(this);
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            String data = struct.getData();
            if (data != null) {
                this.LJIIJJI = (FeedPartyRefreshParams) C021T.LIZ(data, FeedPartyRefreshParams.class);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.fee287", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
