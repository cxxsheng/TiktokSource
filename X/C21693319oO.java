package X;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* renamed from: X.19oO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21693319oO {
    public static final byte[] LIZ;
    public static final byte[] LIZIZ;

    static {
        Object objLIZLLL;
        "streamdata".getBytes();
        LIZ = "streaminfo".getBytes();
        LIZIZ = "streamcount".getBytes();
        try {
            objLIZLLL = LIZLLL("debug.camera.extendinfo", "no");
        } catch (Exception unused) {
            objLIZLLL = null;
        }
        "yes".equals(objLIZLLL);
    }

    public static Object LIZLLL(Object... objArr) throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
        Class<?>[] clsArr = new Class[objArr.length];
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj instanceof Integer) {
                clsArr[i] = Integer.TYPE;
            } else if (obj instanceof Long) {
                clsArr[i] = Long.TYPE;
            } else {
                clsArr[i] = obj.getClass();
            }
        }
        Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, clsArr);
        method.setAccessible(true);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, objArr);
    }

    public static int LIZIZ(C21693919oU c21693919oU, int i) throws IOException {
        c21693919oU.LIZIZ(((c21693919oU.LIZJ() - i) - 11) - 2);
        byte[] bArrLIZ = c21693919oU.LIZ(13);
        if (!LIZ(LIZIZ, bArrLIZ, 0)) {
            return 0;
        }
        return (bArrLIZ[12] & 255) | ((bArrLIZ[11] << 8) & 65280);
    }

    public static boolean LIZ(byte[] bArr, byte[] bArr2, int i) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            try {
                if (bArr[i2] != bArr2[i + i2]) {
                    String strRelease = "";
                    for (int i3 = 0; i3 < bArr2.length && i3 < 100; i3++) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append((char) bArr2[i3]);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    return false;
                }
            } catch (IndexOutOfBoundsException unused) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList LIZJ(C21693919oU c21693919oU, int i, int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (i == 0) {
            return arrayList;
        }
        int i3 = i * 19;
        c21693919oU.LIZIZ((((c21693919oU.LIZJ() - i2) - 11) - 2) - i3);
        byte[] bArrLIZ = c21693919oU.LIZ(i3);
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = i4 * 19;
            if (LIZ(LIZ, bArrLIZ, i5)) {
                int i6 = i5 + 10;
                arrayList.add(new C21693419oP(((bArrLIZ[i6] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArrLIZ[i6 + 1] << 16) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) | ((bArrLIZ[i6 + 2] << 8) & 65280) | (bArrLIZ[i6 + 3] & 255), bArrLIZ[i6 + 4] & 255, (bArrLIZ[i6 + 8] & 255) | ((-16777216) & (bArrLIZ[i6 + 5] << 24)) | (16711680 & (bArrLIZ[i6 + 6] << 16)) | ((bArrLIZ[i6 + 7] << 8) & 65280)));
            }
        }
        int size = i2 + 11 + 2 + (arrayList.size() * 19);
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 >= 0) {
                C21693419oP c21693419oP = (C21693419oP) arrayList.get(size2);
                size = size + c21693419oP.LIZJ + 10;
                c21693419oP.LIZLLL = size;
            } else {
                return arrayList;
            }
        }
    }
}
