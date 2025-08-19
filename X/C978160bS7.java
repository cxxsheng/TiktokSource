package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978160bS7 extends AbstractC978140bS5<C978170bS8> {
    public C978520bSh LJIIJJI;
    public float LJIIL = AtomicTaskPriority.CommonDialogPriority.getPriority();

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new C978170bS8(this);
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("dialog");
        c978260bSH.LJ("common_show_dialog");
        c978260bSH.LJI(2);
        return c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Unit unit;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            if (struct.getData() != null) {
                this.LJIIJJI = (C978520bSh) GsonUtil.fromJson(struct.getData(), C978520bSh.class);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.com16.po.fee17.ta.FeedCommonDialogShowTaskBuilder", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
