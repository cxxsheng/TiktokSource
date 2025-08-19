package X;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;

/* renamed from: X.0RcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703910RcY {
    public static boolean LJFF;
    public static boolean LJI;
    public final Context LIZIZ;
    public final ICameraController LIZJ;
    public final InterfaceC704510RdW LIZLLL;
    public boolean LIZ = true;
    public final MutableLiveData<Boolean> LJ = new MutableLiveData<>();

    public static boolean LIZ(Context context) {
        if (C704430RdO.LIZ(context).LIZ.getInt("key_camera_shake_mode", 0) != 1) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(boolean z) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            this.LJ.setValue(Boolean.valueOf(z));
        } else {
            this.LJ.postValue(Boolean.valueOf(z));
        }
    }

    public static boolean LIZJ(Context context) {
        if (C704430RdO.LIZ(context).LIZ.getInt("key_camera_shake_mode", 0) == 0) {
            C704430RdO.LIZ(context).LIZIZ(2);
            LJFF = false;
            LJI = false;
            return false;
        }
        return LIZ(context);
    }

    public final void LIZLLL(final boolean z) {
        if (this.LIZ && this.LIZLLL.LIZ(this.LIZIZ, this.LIZJ)) {
            this.LIZJ.LLIZLLLIL(z);
            ICameraController iCameraController = this.LIZJ;
            iCameraController.LLJJJJ(iCameraController.getCameraPosition(), new InterfaceC704500RdV() { // from class: X.0Rcs
                @Override // X.InterfaceC704500RdV
                public final void LIZIZ(int i) {
                    String str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Antishake ");
                    if (z) {
                        str = "on ";
                    } else {
                        str = "off";
                    }
                    sb.append(str);
                    sb.append(", camera open success: Camera id:");
                    sb.append(this.LIZIZ.LIZJ.getCameraPosition());
                    sb.append(", camera type");
                    sb.append(i);
                    StringBuilderCache.release(sb);
                    C703910RcY.LJFF = z;
                }

                @Override // X.InterfaceC704500RdV
                public final void LIZ(int i, int i2, String str) {
                    String str2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Antishake ");
                    if (z) {
                        str2 = "on ";
                    } else {
                        str2 = "off";
                    }
                    sb.append(str2);
                    sb.append(", camera open fail: Camera id:");
                    sb.append(this.LIZIZ.LIZJ.getCameraPosition());
                    sb.append(", camera type");
                    sb.append(i);
                    StringBuilderCache.release(sb);
                }
            }, null);
        }
    }

    public C703910RcY(Context context, ICameraController iCameraController, InterfaceC704510RdW interfaceC704510RdW) {
        this.LIZIZ = context;
        this.LIZJ = iCameraController;
        this.LIZLLL = interfaceC704510RdW;
    }
}
