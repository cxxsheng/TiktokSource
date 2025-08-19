package X;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0C7H, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7H extends C07WK<Integer> {
    public static C0C7H LJIIIIZZ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;
    public final MutableLiveData<Boolean> LJII = new MutableLiveData<>();

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIJJI() {
        if (((Integer) this.LIZIZ).intValue() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIIL() {
        if (((Integer) this.LIZIZ).intValue() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILJJIL() {
        if (((Integer) this.LIZIZ).intValue() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Integer] */
    public C0C7H() {
        this.LIZIZ = 0;
    }

    public final boolean LJIILIIL() {
        Boolean value = this.LJII.getValue();
        if (value == null) {
            return false;
        }
        return value.booleanValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Integer] */
    public final void LJIILLIIL() {
        this.LIZIZ = 0;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJII.setValue(Boolean.FALSE);
    }

    public static C0C7H LJIIJ() {
        if (LJIIIIZZ == null) {
            LJIIIIZZ = new C0C7H();
            if (MainThreadPostUtils.LIZ()) {
                LJIIIIZZ.LJII.setValue(Boolean.FALSE);
            } else {
                LJIIIIZZ.LJII.postValue(Boolean.FALSE);
            }
        }
        return LJIIIIZZ;
    }

    @Override // X.C07WK
    public final void LJIIIZ(InterfaceC1698806eF<Integer> interfaceC1698806eF) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            C0CB7.LJJLIIIJILLIZJL("removeObserver", LJIIZILJ(ThreadMethodProxy.currentThread().getStackTrace()));
        } else {
            super.LJIIIZ(interfaceC1698806eF);
        }
    }

    public static String LJIIZILJ(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr != null && stackTraceElementArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                sb.append(" at ");
                sb.append(stackTraceElement);
                sb.append("\n");
            }
            return sb.toString();
        }
        return "";
    }

    public final void LJIILL(Integer num) {
        if (num != null && num.intValue() >= 0 && num.intValue() <= 2) {
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                C0CB7.LJJLIIIJILLIZJL("postValue", LJIIZILJ(ThreadMethodProxy.currentThread().getStackTrace()));
            } else {
                LJIIIIZZ(num);
            }
        }
    }
}
