package X;

import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.ss.android.ugc.aweme.lego.experiment.TaskScheduleExperiment;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21693519oQ {
    public static final boolean LIZ;

    static {
        Object objLJFF;
        try {
            objLJFF = LJFF("debug.camera.extendinfo", "no");
        } catch (Exception unused) {
            objLJFF = null;
        }
        LIZ = "yes".equals(objLJFF);
    }

    public static Object LJFF(Object... objArr) throws NoSuchMethodException, SecurityException {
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

    public static byte[] LIZJ(String str) {
        byte[] bArr = new byte[47];
        byte[] bytes = str.getBytes();
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 47;
        for (int i = 4; i < 32 && i < bytes.length + 4; i++) {
            bArr[i] = bytes[i - 4];
        }
        bArr[32] = -1;
        bArr[33] = -1;
        bArr[34] = -1;
        bArr[35] = -1;
        bArr[36] = 27;
        bArr[37] = 42;
        bArr[38] = 57;
        bArr[39] = 72;
        bArr[40] = 87;
        bArr[41] = 102;
        bArr[42] = 117;
        bArr[43] = -124;
        bArr[44] = -109;
        bArr[45] = -94;
        bArr[46] = -77;
        return bArr;
    }

    public static byte[] LIZ(JSONObject jSONObject) {
        byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes();
        int length = bytes.length;
        int i = length + 4;
        byte[] bArr = new byte[i + 4 + 11];
        bArr[0] = 118;
        bArr[1] = 105;
        bArr[2] = 118;
        bArr[3] = 111;
        int i2 = 4;
        while (i2 < i) {
            bArr[i2] = bytes[i2 - 4];
            i2++;
        }
        int i3 = i2 + 1;
        bArr[i2] = (byte) (((-16777216) & length) >> 24);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((16711680 & length) >> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((65280 & length) >> 8);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (length & 255);
        int i7 = i6 + 1;
        bArr[i6] = 99;
        int i8 = i7 + 1;
        bArr[i7] = 97;
        int i9 = i8 + 1;
        bArr[i8] = 109;
        int i10 = i9 + 1;
        bArr[i9] = 101;
        int i11 = i10 + 1;
        bArr[i10] = 114;
        int i12 = i11 + 1;
        bArr[i11] = 97;
        int i13 = i12 + 1;
        bArr[i12] = 108;
        int i14 = i13 + 1;
        bArr[i13] = 98;
        int i15 = i14 + 1;
        bArr[i14] = 117;
        bArr[i15] = 109;
        bArr[i15 + 1] = 33;
        return bArr;
    }

    public static Map LIZLLL(C21693919oU c21693919oU) throws IOException {
        int i;
        HashMap map = new HashMap();
        c21693919oU.LIZIZ(c21693919oU.LIZJ() - 47);
        byte[] bArrLIZ = c21693919oU.LIZ(47);
        int i2 = bArrLIZ[45] & 255;
        if (i2 == 255 && (bArrLIZ[46] & 255) == 217) {
            return map;
        }
        if ((bArrLIZ[36] & 255) == 27 && (bArrLIZ[37] & 255) == 42 && (bArrLIZ[38] & 255) == 57 && (bArrLIZ[39] & 255) == 72 && (bArrLIZ[40] & 255) == 87 && (bArrLIZ[41] & 255) == 102 && (bArrLIZ[42] & 255) == 117 && (bArrLIZ[43] & 255) == 132 && (bArrLIZ[44] & 255) == 147 && i2 == 162) {
            int i3 = bArrLIZ[46] & 255;
            if (i3 == 177) {
                int i4 = (bArrLIZ[28] << 24) + ((bArrLIZ[29] << 16) & ViewCompat.MEASURED_SIZE_MASK) + ((bArrLIZ[30] << 8) & 65535) + (bArrLIZ[31] & 255);
                int i5 = bArrLIZ[27] & 255;
                int i6 = bArrLIZ[19] & 255;
                map.put("com.android.camera.joint.conshoot", Integer.valueOf(i4));
                map.put("com.android.camera.joint.fullview", Integer.valueOf(i5));
                map.put("com.android.camera.joint.motioncapture", Integer.valueOf(i6));
                i = 31;
            } else if (i3 == 179) {
                byte[] bArr = new byte[28];
                int i7 = 0;
                do {
                    bArr[i7] = bArrLIZ[i7 + 4];
                    i7++;
                } while (i7 < 28);
                map.put("com.android.camera.livephoto", new String(bArr));
                i = 47;
            } else {
                if (i3 == 178) {
                    map.put("com.android.camera.joint.refocus", Integer.valueOf((bArrLIZ[28] << 24) + ((bArrLIZ[29] << 16) & ViewCompat.MEASURED_SIZE_MASK) + ((bArrLIZ[30] << 8) & 65535) + (bArrLIZ[31] & 255)));
                    return map;
                }
                i = 0;
            }
        } else {
            i = 0;
        }
        long jLIZJ = (c21693919oU.LIZJ() - i) - 15;
        c21693919oU.LIZIZ(jLIZJ);
        byte[] bArrLIZ2 = c21693919oU.LIZ(15);
        int i8 = (255 & (bArrLIZ2[3] << 0)) | ((bArrLIZ2[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArrLIZ2[1] << 16) & TaskScheduleExperiment.MASK_NORMAL_THREAD_SIZE) | ((bArrLIZ2[2] << 8) & 65280);
        if ((i8 <= 10240 || LIZ) && bArrLIZ2[4] == 99 && bArrLIZ2[5] == 97 && bArrLIZ2[6] == 109 && bArrLIZ2[7] == 101 && bArrLIZ2[8] == 114 && bArrLIZ2[9] == 97 && bArrLIZ2[10] == 108 && bArrLIZ2[11] == 98 && bArrLIZ2[12] == 117 && bArrLIZ2[13] == 109 && bArrLIZ2[14] == 33) {
            c21693919oU.LIZIZ(jLIZJ - i8);
            JSONObject jSONObject = new JSONObject(new String(c21693919oU.LIZ(i8)));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.get(next));
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(X.C21693919oU r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21693519oQ.LJ(X.19oU, boolean):int");
    }

    public static byte[] LIZIZ(int i, int i2, int i3, boolean z) {
        byte[] bArr = new byte[31];
        int i4 = 0;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = (byte) i3;
        bArr[4] = 0;
        bArr[5] = 0;
        bArr[6] = 0;
        bArr[7] = 31;
        bArr[8] = 0;
        bArr[9] = 0;
        bArr[10] = 0;
        if (z) {
            i4 = (i + 90) / 90;
        }
        bArr[11] = (byte) i4;
        bArr[12] = (byte) ((i2 >> 24) & 255);
        bArr[13] = (byte) ((i2 >> 16) & 255);
        bArr[14] = (byte) ((i2 >> 8) & 255);
        bArr[15] = (byte) (i2 & 255);
        bArr[16] = -1;
        bArr[17] = -1;
        bArr[18] = -1;
        bArr[19] = -1;
        bArr[20] = 27;
        bArr[21] = 42;
        bArr[22] = 57;
        bArr[23] = 72;
        bArr[24] = 87;
        bArr[25] = 102;
        bArr[26] = 117;
        bArr[27] = -124;
        bArr[28] = -109;
        bArr[29] = -94;
        bArr[30] = -79;
        return bArr;
    }
}
