package X;

import com.coremedia.iso.boxes.UserBox;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693719oS extends C21693519oQ {
    public static final byte[] LIZIZ = UserBox.TYPE.getBytes();
    public static final byte[] LIZJ = "vivoMediaExtInfo".getBytes();

    public static int LJI(RandomAccessFile randomAccessFile, Map<String, Object> map) throws IOException {
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        byte[] bArrLIZIZ;
        int length;
        int iLJ = C21693519oQ.LJ(new C21693919oU(randomAccessFile), true);
        if (iLJ > 0) {
            randomAccessFile.setLength(randomAccessFile.length() - iLJ);
        }
        int i = 0;
        if (map.isEmpty()) {
            return 0;
        }
        randomAccessFile.seek(randomAccessFile.length());
        byte[] bArr = new byte[4];
        byte[] bArr2 = {117, 117, 105, 100};
        byte[] bArr3 = LIZJ;
        int length2 = bArr3.length + 8;
        map.put("version", 2014);
        byte[] bArrLIZ = C21693519oQ.LIZ(new JSONObject(map));
        int length3 = length2 + bArrLIZ.length;
        boolean zContainsKey = map.containsKey("com.android.camera.joint.fullview");
        boolean zContainsKey2 = map.containsKey("com.android.camera.joint.conshoot");
        boolean zContainsKey3 = map.containsKey("com.android.camera.joint.motioncapture");
        if (map.containsKey("com.android.camera.livephoto")) {
            bArrLIZIZ = C21693519oQ.LIZJ((String) map.get("com.android.camera.livephoto"));
            length3 += 47;
        } else if (!zContainsKey && !zContainsKey2 && !zContainsKey3) {
            bArrLIZIZ = null;
        } else {
            Object obj = map.get("com.android.camera.joint.fullview");
            Object obj2 = map.get("com.android.camera.joint.fullview.orientation");
            Object obj3 = map.get("com.android.camera.joint.conshoot");
            Object obj4 = map.get("com.android.camera.joint.motioncapture");
            if (obj != null) {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (obj2 != null) {
                iIntValue = ((Integer) obj2).intValue();
            } else {
                iIntValue = 0;
            }
            if (obj3 != null) {
                iIntValue2 = ((Integer) obj3).intValue();
            } else {
                iIntValue2 = 0;
            }
            if (obj4 != null) {
                iIntValue3 = ((Integer) obj4).intValue();
            } else {
                iIntValue3 = 0;
            }
            bArrLIZIZ = C21693519oQ.LIZIZ(iIntValue, iIntValue2, iIntValue3, zBooleanValue);
            length3 += 31;
        }
        bArr[0] = (byte) (((-16777216) & length3) >> 24);
        bArr[1] = (byte) ((16711680 & length3) >> 16);
        bArr[2] = (byte) ((65280 & length3) >> 8);
        bArr[3] = (byte) (length3 & 255);
        randomAccessFile.write(bArr);
        randomAccessFile.write(bArr2);
        randomAccessFile.write(bArr3);
        if (bArrLIZ.length > 0 && (length = bArrLIZ.length) > 0 && (length < 10240 || C21693519oQ.LIZ)) {
            int i2 = 0;
            while (length > i + 1024) {
                randomAccessFile.write(bArrLIZ, i, 1024);
                i2++;
                i = i2 * 1024;
            }
            if (length > i) {
                randomAccessFile.write(bArrLIZ, i, length - i);
            }
        }
        if (bArrLIZIZ != null) {
            randomAccessFile.write(bArrLIZIZ);
        }
        return length3;
    }
}
