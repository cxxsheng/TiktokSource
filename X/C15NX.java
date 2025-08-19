package X;

import X.InterfaceC20551115Na;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NX, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15NX<State extends InterfaceC20551115Na> {
    public final C15NY LIZ;
    public final MutableLiveData<State> LIZIZ;

    public C15NX(C15NY context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new MutableLiveData<>();
    }

    public final void LIZ(Function1<? super State, ? extends State> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C15NZ value = this.LIZIZ.getValue();
        if (value == null) {
            value = ((StreakLabelVM) this).LJ();
        }
        State stateInvoke = block.invoke(value);
        if (!Intrinsics.areEqual(value, stateInvoke)) {
            MutableLiveData<State> mutableLiveData = this.LIZIZ;
            Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                mutableLiveData.setValue(stateInvoke);
            } else {
                mutableLiveData.postValue(stateInvoke);
            }
        }
    }
}
