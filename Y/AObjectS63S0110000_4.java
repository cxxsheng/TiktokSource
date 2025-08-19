package Y;

import androidx.lifecycle.MediatorLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObjectS63S0110000_4 implements Observer {
    public final int $t;
    public Object l0;
    public boolean z1 = true;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS63S0110000_4(MediatorLiveData mediatorLiveData, MediatorLiveData<Object> mediatorLiveData2) {
        this.$t = mediatorLiveData2;
        this.l0 = mediatorLiveData;
    }

    public static final void onChanged$0(AObjectS63S0110000_4 aObjectS63S0110000_4, Object obj) {
        T value = ((MediatorLiveData) aObjectS63S0110000_4.l0).getValue();
        if (!aObjectS63S0110000_4.z1) {
            if (value == 0) {
                if (obj == null) {
                    return;
                }
            } else if (Intrinsics.areEqual(value, obj)) {
                return;
            }
        }
        aObjectS63S0110000_4.z1 = false;
        ((MediatorLiveData) aObjectS63S0110000_4.l0).setValue(obj);
    }

    public static final void onChanged$1(AObjectS63S0110000_4 aObjectS63S0110000_4, Object obj) {
        T value = ((MediatorLiveData) aObjectS63S0110000_4.l0).getValue();
        if (!aObjectS63S0110000_4.z1) {
            if (value == 0) {
                if (obj == null) {
                    return;
                }
            } else if (Intrinsics.areEqual(value, obj)) {
                return;
            }
        }
        aObjectS63S0110000_4.z1 = false;
        ((MediatorLiveData) aObjectS63S0110000_4.l0).setValue(obj);
    }

    public static final void onChanged$2(AObjectS63S0110000_4 aObjectS63S0110000_4, Object obj) {
        T value = ((MediatorLiveData) aObjectS63S0110000_4.l0).getValue();
        if (!aObjectS63S0110000_4.z1) {
            if (value == 0) {
                if (obj == null) {
                    return;
                }
            } else if (Intrinsics.areEqual(value, obj)) {
                return;
            }
        }
        aObjectS63S0110000_4.z1 = false;
        ((MediatorLiveData) aObjectS63S0110000_4.l0).setValue(obj);
    }
}
