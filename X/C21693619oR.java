package X;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21693619oR {
    public static Object LIZJ(String str) throws Throwable {
        Map<String, Object> mapLIZLLL = LIZLLL(str);
        if (!mapLIZLLL.isEmpty()) {
            return mapLIZLLL.get("com.android.camera.livephoto");
        }
        return null;
    }

    public static Map<String, Object> LIZLLL(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        C21693919oU c21693919oU;
        Map<String, Object> map = new HashMap<>();
        C21693919oU c21693919oU2 = null;
        try {
            try {
                c21693919oU = new C21693919oU(str);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            map = C21693519oQ.LIZLLL(c21693919oU);
            randomAccessFile = c21693919oU.LIZ;
        } catch (Exception unused3) {
            c21693919oU2 = c21693919oU;
            if (c21693919oU2 != null) {
                randomAccessFile = c21693919oU2.LIZ;
                randomAccessFile.close();
            }
            return map;
        } catch (Throwable th2) {
            th = th2;
            c21693919oU2 = c21693919oU;
            if (c21693919oU2 != null) {
                try {
                    c21693919oU2.LIZ.close();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
        randomAccessFile.close();
        return map;
    }

    public static int LJ(String str) throws IOException {
        int iLJ;
        C21693919oU c21693919oU = new C21693919oU(str);
        int i = C21694019oV.LIZJ;
        int i2 = 0;
        try {
            iLJ = C21693519oQ.LJ(c21693919oU, false);
            int iLIZIZ = C21693319oO.LIZIZ(c21693919oU, iLJ);
            if (iLIZIZ != 0) {
                ArrayList arrayListLIZJ = C21693319oO.LIZJ(c21693919oU, iLIZIZ, iLJ);
                if (arrayListLIZJ.size() == iLIZIZ) {
                    iLJ = iLJ + 11 + 2 + (iLIZIZ * 19);
                    while (i2 < arrayListLIZJ.size()) {
                        try {
                            iLJ += ((C21693419oP) arrayListLIZJ.get(i2)).LIZJ + 10;
                            i2++;
                        } catch (Exception unused) {
                            i2 = iLJ;
                            iLJ = i2;
                            c21693919oU.LIZ.close();
                            return iLJ;
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        try {
            c21693919oU.LIZ.close();
        } catch (IOException unused3) {
        }
        return iLJ;
    }

    public static int LIZ(String str, Map<String, Object> map, boolean z) {
        if (z) {
            byte[] bArr = C21693719oS.LIZIZ;
            if (map.isEmpty()) {
                return 0;
            }
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            try {
                return C21693719oS.LJI(new RandomAccessFile(file, "rwd"), map);
            } catch (IOException unused) {
                return 0;
            }
        }
        int i = C21693819oT.LIZIZ;
        if (map.isEmpty()) {
            return 0;
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            return 0;
        }
        try {
            return C21693819oT.LJI(new RandomAccessFile(file2, "rwd"), map);
        } catch (IOException unused2) {
            return 0;
        }
    }

    public static void LIZIZ(OutputStream outputStream, Map map, boolean z) throws IOException {
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        int length;
        boolean zBooleanValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        byte[] bArrLIZIZ;
        int length2;
        int iIntValue6 = 0;
        if (z) {
            byte[] bArr = C21693719oS.LIZIZ;
            if (outputStream != null && !((HashMap) map).isEmpty()) {
                try {
                    try {
                        byte[] bArr2 = new byte[4];
                        byte[] bArr3 = {117, 117, 105, 100};
                        byte[] bArr4 = C21693719oS.LIZJ;
                        int length3 = bArr4.length + 8;
                        ((HashMap) map).put("version", 2014);
                        byte[] bArrLIZ = C21693519oQ.LIZ(new JSONObject(map));
                        int length4 = length3 + bArrLIZ.length;
                        HashMap map2 = (HashMap) map;
                        boolean zContainsKey = map2.containsKey("com.android.camera.joint.fullview");
                        boolean zContainsKey2 = map2.containsKey("com.android.camera.joint.conshoot");
                        boolean zContainsKey3 = map2.containsKey("com.android.camera.joint.motioncapture");
                        if (map2.containsKey("com.android.camera.livephoto")) {
                            bArrLIZIZ = C21693519oQ.LIZJ((String) map2.get("com.android.camera.livephoto"));
                            length4 += 47;
                        } else if (!zContainsKey && !zContainsKey2 && !zContainsKey3) {
                            bArrLIZIZ = null;
                        } else {
                            Object obj = map2.get("com.android.camera.joint.fullview");
                            Object obj2 = map2.get("com.android.camera.joint.fullview.orientation");
                            Object obj3 = map2.get("com.android.camera.joint.conshoot");
                            Object obj4 = map2.get("com.android.camera.joint.motioncapture");
                            if (obj != null) {
                                zBooleanValue2 = ((Boolean) obj).booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            if (obj2 != null) {
                                iIntValue3 = ((Integer) obj2).intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            if (obj3 != null) {
                                iIntValue4 = ((Integer) obj3).intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (obj4 == null) {
                                iIntValue5 = 0;
                            } else {
                                iIntValue5 = ((Integer) obj4).intValue();
                            }
                            bArrLIZIZ = C21693519oQ.LIZIZ(iIntValue3, iIntValue4, iIntValue5, zBooleanValue2);
                            length4 += 31;
                        }
                        bArr2[0] = (byte) (((-16777216) & length4) >> 24);
                        bArr2[1] = (byte) ((16711680 & length4) >> 16);
                        bArr2[2] = (byte) ((65280 & length4) >> 8);
                        bArr2[3] = (byte) (length4 & 255);
                        outputStream.write(bArr2);
                        outputStream.write(bArr3);
                        outputStream.write(bArr4);
                        if (bArrLIZ.length > 0 && (length2 = bArrLIZ.length) > 0 && (length2 < 10240 || C21693519oQ.LIZ)) {
                            int i = 0;
                            while (length2 > iIntValue6 + 1024) {
                                outputStream.write(bArrLIZ, iIntValue6, 1024);
                                i++;
                                iIntValue6 = i * 1024;
                            }
                            if (length2 > iIntValue6) {
                                outputStream.write(bArrLIZ, iIntValue6, length2 - iIntValue6);
                            }
                        }
                        if (bArrLIZIZ != null) {
                            outputStream.write(bArrLIZIZ);
                        }
                    } finally {
                        try {
                            outputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (ClassCastException e) {
                    throw e;
                } catch (Exception unused2) {
                }
                try {
                    return;
                } catch (Exception unused3) {
                    return;
                }
            }
            return;
        }
        int i2 = C21693819oT.LIZIZ;
        if (outputStream != null) {
            try {
                if (!((HashMap) map).isEmpty()) {
                    try {
                        HashMap map3 = (HashMap) map;
                        map3.put("version", 2014);
                        byte[] bArrLIZ2 = C21693519oQ.LIZ(new JSONObject(map));
                        if (bArrLIZ2.length > 0 && (length = bArrLIZ2.length) > 0 && (length < 10240 || C21693519oQ.LIZ)) {
                            int i3 = 0;
                            int i4 = 0;
                            while (length > i3 + 1024) {
                                outputStream.write(bArrLIZ2, i3, 1024);
                                i4++;
                                i3 = i4 * 1024;
                            }
                            if (length > i3) {
                                outputStream.write(bArrLIZ2, i3, length - i3);
                            }
                        }
                        boolean zContainsKey4 = map3.containsKey("com.android.camera.joint.fullview");
                        boolean zContainsKey5 = map3.containsKey("com.android.camera.joint.conshoot");
                        boolean zContainsKey6 = map3.containsKey("com.android.camera.joint.motioncapture");
                        if (map3.containsKey("com.android.camera.livephoto")) {
                            outputStream.write(C21693519oQ.LIZJ((String) ((HashMap) map).get("com.android.camera.livephoto")));
                        } else if (zContainsKey4 || zContainsKey5 || zContainsKey6) {
                            HashMap map4 = (HashMap) map;
                            Object obj5 = map4.get("com.android.camera.joint.fullview");
                            Object obj6 = map4.get("com.android.camera.joint.fullview.orientation");
                            Object obj7 = map4.get("com.android.camera.joint.conshoot");
                            Object obj8 = map4.get("com.android.camera.joint.motioncapture");
                            if (obj5 != null) {
                                zBooleanValue = ((Boolean) obj5).booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            if (obj6 != null) {
                                iIntValue = ((Integer) obj6).intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (obj7 != null) {
                                iIntValue2 = ((Integer) obj7).intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            if (obj8 != null) {
                                iIntValue6 = ((Integer) obj8).intValue();
                            }
                            outputStream.write(C21693519oQ.LIZIZ(iIntValue, iIntValue2, iIntValue6, zBooleanValue));
                        }
                    } catch (ClassCastException e2) {
                        throw e2;
                    } catch (Exception unused4) {
                    }
                    try {
                        outputStream.close();
                    } catch (Exception unused5) {
                    }
                }
            } finally {
                try {
                    outputStream.close();
                } catch (Exception unused6) {
                }
            }
        }
    }
}
