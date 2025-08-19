package X;

import X.InterfaceC1406270mac;
import X.InterfaceC19346010ff;
import X.InterfaceC19374810kJ;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC19374610kH<STATE extends InterfaceC19374810kJ<DATA>, DATA extends InterfaceC1406270mac, CONFIG extends InterfaceC19346010ff> {
    void LIZIZ(DATA data);

    void LIZJ(Function1<? super CONFIG, ? extends CONFIG> function1);

    MutableLiveData LJ();

    MutableLiveData LJFF();

    CONFIG getConfig();

    STATE getState();

    void onCreate();

    void onDestroy();

    void onPause();

    void onResume();
}
