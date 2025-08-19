package X;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0BZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294580BZt implements Observer<Object> {
    public boolean a = true;
    public final /* synthetic */ MediatorLiveData b;
    public final /* synthetic */ Function2 c;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        T value = this.b.getValue();
        if (!this.a) {
            if (value == 0) {
                if (obj == null) {
                    return;
                }
            } else if (((Boolean) this.c.invoke(value, obj)).booleanValue()) {
                return;
            }
        }
        this.a = false;
        this.b.setValue(obj);
    }

    public C294580BZt(MediatorLiveData mediatorLiveData, Function2 function2) {
        this.b = mediatorLiveData;
        this.c = function2;
    }
}
