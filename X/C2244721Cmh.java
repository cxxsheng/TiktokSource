package X;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244721Cmh extends AbstractC2244731Cmi<State> {
    public final List<BaseComponentGroup<? extends ViewModel>> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2244721Cmh(List<BaseComponentGroup<? extends ViewModel>> groups) {
        super(groups);
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LJFF = groups;
    }

    public final void LIZJ(final State state, final Bundle bundle) {
        Intrinsics.checkNotNullParameter(state, "state");
        AbstractC2244731Cmi.LIZIZ(new C2244701Cmf(LIZ(state, false), state, false, bundle, null));
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.1Cmg
            public CallbackRunnable _d_p;
            public final /* synthetic */ C039G d = null;

            @Override // java.lang.Runnable
            public final void run() {
                this.getClass();
                try {
                    List<C0O4I<Object>> listLIZ = this.LIZ(state, true);
                    this.getClass();
                    AbstractC2244731Cmi<Object> abstractC2244731Cmi = this;
                    C2244701Cmf c2244701Cmf = new C2244701Cmf(listLIZ, state, true, bundle, this.d);
                    abstractC2244731Cmi.getClass();
                    AbstractC2244731Cmi.LIZIZ(c2244701Cmf);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.f.ba.AbsComponentsManager$bindComponentsType$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }
}
