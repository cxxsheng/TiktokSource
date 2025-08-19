package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20223213xr extends ViewModel implements InterfaceC773020UDx {
    public static final /* synthetic */ int e = 0;
    public Integer a = 3;
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public int c = 1;
    public Integer d = 4;

    @JvmStatic
    public static final C20223213xr Yk1(FragmentActivity fragmentActivity) {
        return C20223013xp.LIZ(fragmentActivity);
    }

    public final void Zk1(Integer num) {
        Integer num2;
        if (num != null && num.intValue() == 3 && ((num2 = this.a) == null || num2.intValue() != 3)) {
            return;
        }
        this.a = num;
        C1023920cdv.LIZJ(C1023920cdv.LIZIZ(num));
    }

    public final void al1(boolean z, boolean z2) {
        C1023920cdv.LIZLLL(C1023920cdv.LIZIZ(this.a), z, z2);
        this.a = 3;
        this.b.setValue(Boolean.valueOf(z2));
    }
}
