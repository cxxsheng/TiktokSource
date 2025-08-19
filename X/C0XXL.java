package X;

import Y.ACListenerS57S0100000_20;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bolts.Task;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXL extends AbstractC854350XWs {
    public C0XX8 d;
    public C0XXG<C0XX8> e;

    @Override // X.AbstractC854350XWs
    public final void LJFF() {
        Task.call(new ACallableS407S0100000_20(this, 13), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS669S0100000_20(this, 3), Task.UI_THREAD_EXECUTOR);
        C0XXG<C0XX8> c0xxg = this.e;
        if (c0xxg != null) {
            c0xxg.setItemOnClickListener(new ACListenerS57S0100000_20(this, 126));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXL(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC854350XWs
    public final View LIZLLL(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_type", "");
        C854460XXd c854460XXd = C854460XXd.LIZIZ;
        Intrinsics.checkNotNull(string);
        C0XXG<C0XX8> c0xxgLJFF = c854460XXd.LJFF(string, this.a);
        this.e = c0xxgLJFF;
        if (c0xxgLJFF instanceof View) {
            return (View) c0xxgLJFF;
        }
        return null;
    }
}
