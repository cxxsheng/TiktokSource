package X;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693819oT extends C21693519oQ {
    public static final /* synthetic */ int LIZIZ = 0;

    public static int LJI(RandomAccessFile randomAccessFile, Map<String, Object> map) throws IOException {
        int length;
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        int length2;
        int iIntValue3 = 0;
        int iLJ = C21693519oQ.LJ(new C21693919oU(randomAccessFile), false);
        if (iLJ > 0) {
            randomAccessFile.setLength(randomAccessFile.length() - iLJ);
        }
        if (map.isEmpty()) {
            return 0;
        }
        randomAccessFile.seek(randomAccessFile.length());
        map.put("version", 2014);
        byte[] bArrLIZ = C21693519oQ.LIZ(new JSONObject(map));
        if (bArrLIZ.length > 0 && (length2 = bArrLIZ.length) > 0 && (length2 < 10240 || C21693519oQ.LIZ)) {
            int i = 0;
            int i2 = 0;
            while (length2 > i + 1024) {
                randomAccessFile.write(bArrLIZ, i, 1024);
                i2++;
                i = i2 * 1024;
            }
            if (length2 > i) {
                randomAccessFile.write(bArrLIZ, i, length2 - i);
            }
            length = bArrLIZ.length;
        } else {
            length = 0;
        }
        boolean zContainsKey = map.containsKey("com.android.camera.joint.fullview");
        boolean zContainsKey2 = map.containsKey("com.android.camera.joint.conshoot");
        boolean zContainsKey3 = map.containsKey("com.android.camera.joint.motioncapture");
        if (map.containsKey("com.android.camera.livephoto")) {
            randomAccessFile.write(C21693519oQ.LIZJ((String) map.get("com.android.camera.livephoto")));
            return length + 47;
        }
        if (!zContainsKey && !zContainsKey2 && !zContainsKey3) {
            return length;
        }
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
        }
        randomAccessFile.write(C21693519oQ.LIZIZ(iIntValue, iIntValue2, iIntValue3, zBooleanValue));
        return length + 31;
    }
}
