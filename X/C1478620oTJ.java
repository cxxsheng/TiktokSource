package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478620oTJ {
    public static final C1478620oTJ LIZ = new C1478620oTJ();
    public static final boolean LIZIZ;
    public static final Bitmap.Config LIZJ;
    public static Bitmap LIZLLL;
    public static Pair<int[], Triple<int[], int[], int[]>> LJ;
    public static Function1<? super String, Unit> LJFF;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT >= 24) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        LIZJ = Bitmap.Config.RGB_565;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        QmiHandler.setName2(new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0oTK
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final boolean sendMessageAtTime(Message msg, long j) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                msg.getCallback().run();
                return true;
            }
        }, "SurfaceFrameDetector_<clinit>_mainHandler");
    }

    public static void LIZIZ(Triple triple) {
        int i = 0;
        do {
            ((int[]) triple.getFirst())[i] = 0;
            ((int[]) triple.getSecond())[i] = 0;
            ((int[]) triple.getThird())[i] = 0;
            i++;
        } while (i < 256);
    }

    public static boolean LIZLLL(SurfaceView surfaceView) {
        if (surfaceView != null && surfaceView.getHolder() != null && surfaceView.getHolder().getSurface() != null && surfaceView.getHolder().getSurface().isValid() && surfaceView.getWidth() > 0 && surfaceView.getHeight() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZJ(int i, Triple triple) {
        int[] iArr = (int[]) triple.getFirst();
        int iRed = Color.red(i);
        iArr[iRed] = iArr[iRed] + 1;
        int[] iArr2 = (int[]) triple.getSecond();
        int iGreen = Color.green(i);
        iArr2[iGreen] = iArr2[iGreen] + 1;
        int[] iArr3 = (int[]) triple.getThird();
        int iBlue = Color.blue(i);
        iArr3[iBlue] = iArr3[iBlue] + 1;
    }

    public static Pair LIZ(int i, Triple triple) {
        int[] iArr = (int[]) triple.getFirst();
        int[] iArr2 = (int[]) triple.getSecond();
        int[] iArr3 = (int[]) triple.getThird();
        int i2 = 0;
        Triple triple2 = new Triple(new C0IR3(0), new C0IR3(0), new C0IR3(0));
        C0IR3 c0ir3 = (C0IR3) triple2.getFirst();
        C0IR3 c0ir32 = (C0IR3) triple2.getSecond();
        C0IR3 c0ir33 = (C0IR3) triple2.getThird();
        do {
            int i3 = c0ir3.LIZIZ;
            int i4 = iArr[i2];
            if (i3 < i4) {
                c0ir3.LIZIZ = i4;
                c0ir3.LIZ = i2;
            }
            int i5 = c0ir32.LIZIZ;
            int i6 = iArr2[i2];
            if (i5 < i6) {
                c0ir32.LIZIZ = i6;
                c0ir32.LIZ = i2;
            }
            int i7 = c0ir33.LIZIZ;
            int i8 = iArr3[i2];
            if (i7 < i8) {
                c0ir33.LIZIZ = i8;
                c0ir33.LIZ = i2;
            }
            i2++;
        } while (i2 < 256);
        float f = i;
        return new Pair(Float.valueOf((((c0ir3.LIZIZ / f) + (c0ir32.LIZIZ / f)) + (c0ir33.LIZIZ / f)) / 3), Integer.toHexString(Color.rgb(c0ir3.LIZ, c0ir32.LIZ, c0ir33.LIZ)));
    }
}
