package com.bytedance.android.horizon.viewmodel;

import X.C1657820t8L;
import X.InterfaceC1662160tFL;
import X.InterfaceC20076613aD;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonItemViewModel extends ViewModel {
    public Function0<Boolean> b;
    public int c;
    public int currentPosition;
    public HorizonModel d;
    public boolean f;
    public Function0<Boolean> i;
    public Function0<Boolean> j;
    public Function0<Boolean> k;
    public Function0<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public Function0<Boolean> f5554m;
    public Function0<? extends View> o;
    public final C1657820t8L<Integer> a = new C1657820t8L<>();
    public final C1657820t8L<Boolean> e = new C1657820t8L<>();
    public final C1657820t8L<Boolean> g = new C1657820t8L<>(Boolean.FALSE);
    public final C1657820t8L<Boolean> h = new C1657820t8L<>();
    public final C1657820t8L<Boolean> n = new C1657820t8L<>();

    public final int getCurrentPosition() {
        return this.currentPosition;
    }

    public final boolean al1() {
        return Intrinsics.areEqual(this.h.getValue(), Boolean.TRUE);
    }

    public final boolean dl1() {
        return Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE);
    }

    public final HorizonStruct Yk1() {
        List<HorizonStruct> listLIZJ;
        HorizonModel horizonModel = this.d;
        if (horizonModel != null && (listLIZJ = horizonModel.LIZJ()) != null) {
            return (HorizonStruct) CollectionsKt___CollectionsKt.getOrNull(listLIZJ, this.currentPosition);
        }
        return null;
    }

    public final String Zk1() {
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        String key;
        HorizonStruct horizonStructYk1 = Yk1();
        if (horizonStructYk1 == null || (videoModel = horizonStructYk1.getVideoModel()) == null || (interfaceC20076613aDLIZ = videoModel.LIZ()) == null || (key = interfaceC20076613aDLIZ.getKey()) == null) {
            return "";
        }
        return key;
    }

    public final boolean bl1() {
        Function0<Boolean> function0 = this.b;
        if (function0 != null && function0.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean cl1() {
        Boolean value = this.e.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public HorizonItemViewModel() {
        new C1657820t8L();
    }

    public final void el1(int i) {
        this.currentPosition = i;
    }

    public final void fl1(boolean z) {
        C1657820t8L<Boolean> setDiffValue = this.g;
        Boolean boolValueOf = Boolean.valueOf(z);
        Intrinsics.checkNotNullParameter(setDiffValue, "$this$setDiffValue");
        if (!Intrinsics.areEqual(boolValueOf, setDiffValue.getValue())) {
            setDiffValue.LJI(boolValueOf);
        }
        this.h.LJI(Boolean.valueOf(z));
    }
}
