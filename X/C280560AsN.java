package X;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AsN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280560AsN {
    public static final MediatorLiveData LIZ(MutableLiveData mutableLiveData, Function1 block) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new C284640Ayx(new ALambdaS479S0200000_6(block, (Function1<Object, Boolean>) mediatorLiveData, (MediatorLiveData<Object>) 85)));
        return mediatorLiveData;
    }

    public static final <T> void LIZIZ(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }
}
