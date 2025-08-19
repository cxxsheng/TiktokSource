package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.ToastInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977830bRa extends AbstractC978990bTS<C977840bRb> {
    public String LJIIJJI;

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC978980bTR<Object>(this) { // from class: X.0bRb
            public final String LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.grouponToastTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIJJI;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (this.LIZLLL != null) {
                    UIUtils.displayToast(AppContextManager.INSTANCE.getApplicationContext(), this.LIZLLL);
                }
            }
        };
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Unit unit = null;
            String toastText = null;
            if (struct.getData() != null) {
                ToastInfo toastInfo = (ToastInfo) C021T.LIZ(struct.getData(), ToastInfo.class);
                if (toastInfo != null) {
                    toastText = toastInfo.getToastText();
                }
                this.LJIIJJI = toastText;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.gro42", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
