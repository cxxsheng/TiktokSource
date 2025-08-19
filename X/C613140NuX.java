package X;

import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;

/* renamed from: X.0NuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613140NuX {
    public final QLiveData<ControllerState> LIZ;
    public final QLiveData<ControllerState> LIZIZ;

    public C613140NuX() {
        QLiveData<ControllerState> qLiveData = new QLiveData<>();
        ControllerState controllerState = ControllerState.ENABLED;
        qLiveData.setValue(controllerState);
        this.LIZ = qLiveData;
        QLiveData<ControllerState> qLiveData2 = new QLiveData<>();
        qLiveData2.setValue(controllerState);
        this.LIZIZ = qLiveData2;
    }
}
