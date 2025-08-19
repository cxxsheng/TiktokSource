package X;

import Y.AObjectS87S0200000_33;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674560tZL extends AbstractC1022380cbR {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        C1670970tTY c1670970tTY = C1670960tTX.b;
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        c1670970tTY.getClass();
        C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(fragmentActivityLIZJ);
        if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
            return Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C1670970tTY c1670970tTY = C1670960tTX.b;
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        c1670970tTY.getClass();
        C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(fragmentActivityLIZJ);
        if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
            FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
            Intrinsics.checkNotNull(fragmentActivityLIZJ2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            qLiveData.observe(fragmentActivityLIZJ2, new AObjectS87S0200000_33(wrapper, context, 32));
        }
        wrapper.LJ();
    }
}
