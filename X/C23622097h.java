package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS227S0300000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.097h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23622097h {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveDataUtils_<clinit>_handle");
        LIZ = transmitHandler;
    }

    public static MediatorLiveData LIZ(MutableLiveData source1, MutableLiveData source2, Function2 combiner) {
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(combiner, "combiner");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(source1, new C03HL(new ALambdaS227S0300000_4(mediatorLiveData, (MediatorLiveData<Object>) combiner, (Function2<Object, Object, Object>) source2, (LiveData<Object>) 1)));
        mediatorLiveData.addSource(source2, new C03HL(new ALambdaS227S0300000_4(mediatorLiveData, (MediatorLiveData<Object>) combiner, (Function2<Object, Object, Object>) source1, (LiveData<Object>) 2)));
        return mediatorLiveData;
    }
}
