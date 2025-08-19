package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0Eva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384470Eva extends C384510Eve {
    public LiveTabSkylightEnvironment LIZIZ;
    public final String LIZ = "LiveTabContext";
    public final MutableStateFlow<Boolean> LIZJ = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public boolean LIZLLL = true;
    public final MutableLiveData<Boolean> LJ = new MutableLiveData<>(null);
    public boolean LJFF = true;

    public final void LIZIZ() {
        Boolean value = this.LJ.getValue();
        if (value != null && !value.booleanValue() && this.LJFF) {
            this.LIZJ.setValue(Boolean.TRUE);
        }
    }

    public final void LIZ(boolean z) {
        this.LJFF = z;
        if (z) {
            if (this.LIZLLL) {
                this.LIZLLL = false;
                return;
            } else {
                LIZIZ();
                return;
            }
        }
        this.LIZJ.setValue(Boolean.FALSE);
    }
}
