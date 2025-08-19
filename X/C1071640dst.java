package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071640dst extends ViewModel {
    public SoftReference<View> c;
    public final C1072130dtg<C1072310dty> a = new C1072130dtg<>();
    public final C1072130dtg<String> b = new C1072130dtg<>();
    public final C1072130dtg<InterfaceC1072220dtp> d = new C1072130dtg<>();
    public final C1072130dtg<String> e = new C1072130dtg<>();

    public final View al1() {
        SoftReference<View> softReference = this.c;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        SoftReference<View> softReference = this.c;
        if (softReference != null) {
            softReference.clear();
            this.c = null;
        }
    }

    public final void Yk1(String str) {
        if (str != null && str.length() != 0) {
            this.b.setValue(str);
        }
    }

    public final C1072310dty Zk1(String str) {
        boolean z;
        C1072310dty value;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (value = this.a.getValue()) == null || !Intrinsics.areEqual(str, value.LIZ.getAid())) {
            return null;
        }
        return value;
    }
}
