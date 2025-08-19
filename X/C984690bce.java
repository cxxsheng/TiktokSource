package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.backtop.backtopbutton.Direction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984690bce extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final MutableLiveData<Integer> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> c = new MutableLiveData<>();
    public final MutableLiveData<Direction> d = new MutableLiveData<>();

    public final void reset() {
        al1(10);
        bl1(0);
        Zk1(3000);
        Direction state = Direction.DOWN;
        Intrinsics.checkNotNullParameter(state, "state");
        this.d.setValue(state);
    }

    public C984690bce() {
        reset();
    }

    public final void Zk1(int i) {
        this.c.setValue(Integer.valueOf(i));
    }

    public final void al1(int i) {
        this.a.setValue(Integer.valueOf(i));
    }

    public final void bl1(int i) {
        this.b.setValue(Integer.valueOf(i));
    }

    public final void Yk1(int i) {
        int iIntValue;
        Integer value = this.b.getValue();
        MutableLiveData<Integer> mutableLiveData = this.b;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        mutableLiveData.setValue(Integer.valueOf(iIntValue + i));
    }
}
