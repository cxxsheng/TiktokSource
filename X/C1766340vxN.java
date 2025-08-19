package X;

import Y.AComparatorS808S0100000_27;
import Y.AComparatorS80S0000000_27;
import Y.AComparatorS86S0000000_35;
import android.content.Context;
import android.graphics.Rect;
import android.media.Image;
import android.os.Handler;
import android.util.Size;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0vxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766340vxN {
    public static String LIZ;
    public static final boolean LIZIZ;
    public static final String[] LIZJ = {"SDM632", "SDM636", "SDM638", "SDM660", "SDM670", "SDM710", "SDM720", "MSM8996", "MSM8998", "SDM845", "KIRIN980", "KIRIN970", "KIRIN710", "HI3660", "MT6771", "Exynos 9810", "Exynos 8895"};
    public static final String[] LIZLLL = {"BAC-AL00", "ANE-AL00", "HWI-AL00"};
    public static final boolean LJ;
    public static Class LJFF;
    public static Field LJI;
    public static Method LJII;
    public static byte LJIIIIZZ;
    public static final Map<Long, String> LJIIIZ;
    public static final ArrayList<TEFrameSizei> LJIIJ;

    public static int LIZLLL(int i) {
        int i2 = 1000;
        if (i <= 1000) {
            i2 = -1000;
            if (i >= -1000) {
                return i;
            }
        }
        return i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0258, code lost:
    
        r1 = r1[1].trim();
        X.C1766340vxN.LIZ = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0260, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0265, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0266, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.ttv2.TECameraUtils", "getCPUHardware", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x01cd  */
    static {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1766340vxN.<clinit>():void");
    }

    public static boolean LJIILLIIL(Rect rect) {
        if (rect != null && !rect.isEmpty() && rect.left >= 0 && rect.right >= 0 && rect.top >= 0 && rect.bottom >= 0) {
            return true;
        }
        return false;
    }

    public static List<TEFrameSizei> LJFF(List<Size> list) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            arrayList2.add(new TEFrameSizei(size.getWidth(), size.getHeight()));
        }
        return arrayList2;
    }

    public static int LJIIJJI(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation != 1) {
            if (rotation != 2) {
                if (rotation != 3) {
                    return 0;
                }
                return 270;
            }
            return 180;
        }
        return 90;
    }

    public static boolean LJII(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        try {
            if (LJFF == null || LJI == null || LJII == null) {
                LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.hardware.camera2.impl.CameraMetadataNative");
                LJI = obj.getClass().getSuperclass().getDeclaredField("mResults");
                Method declaredMethod = LJFF.getDeclaredMethod("finalize", new Class[0]);
                LJII = declaredMethod;
                declaredMethod.setAccessible(true);
                LJI.setAccessible(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJII, LJI.get(obj), new Object[0]);
            return true;
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "CameraMetadataNative class not found");
            return false;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "illegal access");
            return false;
        } catch (NoSuchFieldException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "mResults field not found");
            return false;
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "finalize method not found");
            return false;
        } catch (InvocationTargetException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "method invoke error");
            return false;
        } catch (Exception e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.ttv2.TECameraUtils", "finalizeCameraResult", "java/lang/Exception", ProfileManager.VERSION);
            C1766350vxO.LJ("TECameraUtils", "unknown error");
            return false;
        }
    }

    public static boolean LJ(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static TEFrameSizei LJIIZILJ(List<TEFrameSizei> list, TEFrameSizei tEFrameSizei) {
        Iterator<TEFrameSizei> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equals(tEFrameSizei)) {
                return tEFrameSizei;
            }
        }
        return LIZIZ(list, tEFrameSizei, TECameraSettings.TEPreviewSizeStrategy.DEFAULT);
    }

    public static TEFrameSizei LIZ(List<TEFrameSizei> list, TEFrameSizei tEFrameSizei) {
        Iterator it = ((ArrayList) list).iterator();
        TEFrameSizei tEFrameSizei2 = null;
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei3 = (TEFrameSizei) it.next();
            int i = tEFrameSizei3.a;
            if (i > tEFrameSizei.a && tEFrameSizei3.b > tEFrameSizei.b && (tEFrameSizei2 == null || i < tEFrameSizei2.a)) {
                tEFrameSizei2 = tEFrameSizei3;
            }
        }
        if (tEFrameSizei2 == null) {
            return null;
        }
        return tEFrameSizei2;
    }

    public static TEFrameSizei LJIILJJIL(List<TEFrameSizei> list, TEFrameSizei tEFrameSizei) {
        Collections.sort(list, new AComparatorS86S0000000_35(8));
        int i = tEFrameSizei.a;
        int i2 = tEFrameSizei.b;
        Iterator it = ((ArrayList) list).iterator();
        TEFrameSizei tEFrameSizei2 = null;
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei3 = (TEFrameSizei) it.next();
            if (tEFrameSizei2 != null) {
                int i3 = tEFrameSizei3.a;
                if (i3 == i && tEFrameSizei3.b == i2) {
                    return tEFrameSizei3;
                }
                if (i3 <= i || i3 >= tEFrameSizei2.a) {
                    if (i3 < i) {
                        return tEFrameSizei2;
                    }
                }
            }
            tEFrameSizei2 = tEFrameSizei3;
        }
        return tEFrameSizei2;
    }

    public static TEFrameSizei LIZJ(float f, List list) {
        if (f <= 0.0f || list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TEFrameSizei tEFrameSizei = (TEFrameSizei) it.next();
            if (Float.compare(f, tEFrameSizei.a / tEFrameSizei.b) == 0) {
                arrayList.add(tEFrameSizei);
            } else {
                arrayList2.add(tEFrameSizei);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList<TEFrameSizei> arrayList3 = LJIIJ;
            if (arrayList.contains(arrayList3.get(14))) {
                return arrayList3.get(14);
            }
            if (arrayList.contains(arrayList3.get(16))) {
                return arrayList3.get(16);
            }
            Collections.sort(arrayList, new AComparatorS86S0000000_35(4));
            return (TEFrameSizei) arrayList.get(0);
        }
        ArrayList<TEFrameSizei> arrayList4 = LJIIJ;
        if (arrayList2.contains(arrayList4.get(14))) {
            return arrayList4.get(14);
        }
        if (arrayList.contains(arrayList4.get(16))) {
            return arrayList4.get(16);
        }
        Collections.sort(arrayList2, new AComparatorS86S0000000_35(5));
        return (TEFrameSizei) arrayList.get(arrayList.size() / 2);
    }

    public static int[] LJIIIIZZ(List list, int[] iArr) {
        int[] iArr2;
        if (list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int[] iArr3 = (int[]) it.next();
                if (iArr[0] > 1000) {
                    if (iArr3[1] == 30000) {
                        arrayList.add(iArr3);
                    } else {
                        arrayList2.add(iArr3);
                    }
                } else if (iArr3[1] == 30) {
                    arrayList.add(iArr3);
                } else {
                    arrayList2.add(iArr3);
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, new AComparatorS80S0000000_27(18));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    iArr2 = (int[]) it2.next();
                    if (iArr2[0] <= iArr[0]) {
                        break;
                    }
                }
                iArr2 = (int[]) Collections.min(list, new AComparatorS808S0100000_27(iArr, 0));
            } else {
                iArr2 = (int[]) Collections.min(list, new AComparatorS808S0100000_27(iArr, 0));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getClosestFpsRange, calculate fps range = [");
            sb.append(iArr2[0]);
            sb.append(", ");
            sb.append(iArr2[1]);
            sb.append("]");
            C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb));
            return iArr2;
        }
        C1766350vxO.LJ("TECameraUtils", "getClosestFpsRange, supported fpsRange is null, use [7, 30]");
        return new int[]{7, 30};
    }

    public static int[] LJIIL(List list, int[] iArr) {
        int[] iArr2;
        if (list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int[] iArr3 = (int[]) it.next();
                if (iArr3[1] == iArr3[0]) {
                    arrayList.add(iArr3);
                } else {
                    arrayList2.add(iArr3);
                }
            }
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, new AComparatorS80S0000000_27(19));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    iArr2 = (int[]) it2.next();
                    int i = iArr2[0];
                    if (i >= 15 && (i <= 30 || (i >= 15000 && iArr2[1] <= 30000))) {
                        if (iArr[1] == iArr2[1]) {
                            break;
                        }
                    }
                }
                iArr2 = (int[]) Collections.min(list, new AComparatorS808S0100000_27(iArr, 0));
            } else {
                iArr2 = (int[]) Collections.min(list, new AComparatorS808S0100000_27(iArr, 0));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFixedFpsRange, calculate fps range = [");
            sb.append(iArr2[0]);
            sb.append(", ");
            sb.append(iArr2[1]);
            sb.append("]");
            C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb));
            return iArr2;
        }
        C1766350vxO.LJ("TECameraUtils", "getFixedFpsRange, supported fpsRange is null, use [30, 30]");
        return new int[]{30, 30};
    }

    public static boolean LJIILL(Image image, byte[] bArr) {
        if (image.getFormat() != 35) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image format wrong: ");
            sb.append(image.getFormat());
            C1766350vxO.LIZIZ("TECameraUtils", StringBuilderCache.release(sb));
            return false;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        if (bArr.length < ((width * height) * 3) / 2) {
            C1766350vxO.LIZIZ("TECameraUtils", "output buffer size invalid...");
            return false;
        }
        Image.Plane[] planes = image.getPlanes();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= planes.length) {
                return true;
            }
            Image.Plane plane = planes[i];
            ByteBuffer buffer = plane.getBuffer();
            if (buffer == null) {
                return false;
            }
            int rowStride = plane.getRowStride();
            if (rowStride <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("imageToNV21, rowStride: ");
                sb2.append(width);
                C1766350vxO.LIZIZ("TECameraUtils", StringBuilderCache.release(sb2));
                rowStride = width;
            }
            int pixelStride = plane.getPixelStride();
            if (pixelStride <= 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("imageToNV21, pixelStride: ");
                sb3.append(pixelStride);
                C1766350vxO.LIZIZ("TECameraUtils", StringBuilderCache.release(sb3));
            } else {
                i3 = pixelStride;
            }
            int i4 = height / i3;
            if (rowStride == width) {
                buffer.get(bArr, i2, buffer.remaining());
                i2 += rowStride * i4;
            } else {
                for (int i5 = 0; i5 < i4 - 1; i5++) {
                    buffer.get(bArr, i2, rowStride);
                    i2 += width;
                }
                buffer.get(bArr, i2, Math.min(width, buffer.remaining()));
                i2 += width;
            }
            i += 2;
        }
    }

    public static TEFrameSizei LJIIJ(List<TEFrameSizei> list, TEFrameSizei tEFrameSizei, TEFrameSizei tEFrameSizei2) {
        ArrayList arrayList = new ArrayList(list);
        if (tEFrameSizei != null && tEFrameSizei.a > 0 && tEFrameSizei.b > 0) {
            if (tEFrameSizei.equals(tEFrameSizei2) && arrayList.contains(tEFrameSizei2)) {
                return tEFrameSizei2;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TEFrameSizei tEFrameSizei3 = (TEFrameSizei) it.next();
                if (tEFrameSizei3.a * tEFrameSizei.b != tEFrameSizei3.b * tEFrameSizei.a) {
                    it.remove();
                }
            }
        }
        Collections.sort(arrayList, new AComparatorS86S0000000_35(6));
        Iterator it2 = arrayList.iterator();
        TEFrameSizei tEFrameSizei4 = null;
        while (it2.hasNext()) {
            TEFrameSizei tEFrameSizei5 = (TEFrameSizei) it2.next();
            if (tEFrameSizei4 != null) {
                if (tEFrameSizei5.a == tEFrameSizei2.a && tEFrameSizei5.b == tEFrameSizei2.b) {
                    return tEFrameSizei5;
                }
                int i = tEFrameSizei5.b;
                int i2 = tEFrameSizei2.b;
                if (i <= i2 || i >= tEFrameSizei4.b) {
                    if (i < i2) {
                        return tEFrameSizei4;
                    }
                }
            }
            tEFrameSizei4 = tEFrameSizei5;
        }
        return tEFrameSizei4;
    }

    public static TEFrameSizei LIZIZ(List<TEFrameSizei> list, TEFrameSizei tEFrameSizei, TECameraSettings.TEPreviewSizeStrategy tEPreviewSizeStrategy) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calcPreviewSize, supportedSizes = ");
        sb.append(list);
        sb.append(", requestedSize = ");
        sb.append(tEFrameSizei);
        sb.append(", strategy = ");
        sb.append(tEPreviewSizeStrategy);
        C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb));
        TEFrameSizei tEFrameSizei2 = null;
        if (list == null || list.size() <= 0) {
            return null;
        }
        int i2 = tEFrameSizei.a;
        int i3 = tEFrameSizei.b;
        float f = i2 / i3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (TEFrameSizei tEFrameSizei3 : list) {
            if (Float.compare(f, tEFrameSizei3.a / tEFrameSizei3.b) == 0) {
                arrayList.add(tEFrameSizei3);
            } else {
                arrayList2.add(tEFrameSizei3);
            }
        }
        if (tEPreviewSizeStrategy == TECameraSettings.TEPreviewSizeStrategy.MATCH_BY_PIXELS) {
            TEFrameSizei tEFrameSizeiLJIILJJIL = LJIILJJIL(arrayList, tEFrameSizei);
            int i4 = tEFrameSizei.a * tEFrameSizei.b;
            Iterator it = arrayList2.iterator();
            int iAbs = UserPublishActiveness.INVALID_VALUE;
            while (it.hasNext()) {
                TEFrameSizei tEFrameSizei4 = (TEFrameSizei) it.next();
                if (tEFrameSizei2 == null) {
                    iAbs = Math.abs((tEFrameSizei4.a * tEFrameSizei4.b) - i4);
                } else if (Math.abs((tEFrameSizei4.a * tEFrameSizei4.b) - i4) < iAbs) {
                    iAbs = Math.abs((tEFrameSizei4.a * tEFrameSizei4.b) - i4);
                }
                tEFrameSizei2 = tEFrameSizei4;
            }
            if (tEFrameSizeiLJIILJJIL == null) {
                return tEFrameSizei2;
            }
            if (tEFrameSizei2 == null) {
                return tEFrameSizeiLJIILJJIL;
            }
            int i5 = tEFrameSizeiLJIILJJIL.a;
            int i6 = tEFrameSizeiLJIILJJIL.b;
            if (i5 * i6 <= tEFrameSizei2.a * tEFrameSizei2.b || (i5 - i2 <= 512 && i6 - i3 <= 512)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("calcPreviewSize, return size0 = ");
                sb2.append(tEFrameSizeiLJIILJJIL);
                C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb2));
                return tEFrameSizeiLJIILJJIL;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("calcPreviewSize, return size1 = ");
            sb3.append(tEFrameSizei2);
            C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb3));
            return tEFrameSizei2;
        }
        if (!arrayList.isEmpty()) {
            TEFrameSizei tEFrameSizeiLJIILJJIL2 = LJIILJJIL(arrayList, tEFrameSizei);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("calcPreviewSize, size = getPreviewSizeByRatio = ");
            sb4.append(tEFrameSizeiLJIILJJIL2);
            C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb4));
            return tEFrameSizeiLJIILJJIL2;
        }
        int i7 = tEFrameSizei.a;
        int i8 = tEFrameSizei.b;
        Collections.sort(arrayList2, new AComparatorS86S0000000_35(9));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            TEFrameSizei tEFrameSizei5 = (TEFrameSizei) it2.next();
            if (tEFrameSizei2 == null || ((i = tEFrameSizei5.a) >= i7 && tEFrameSizei5.b >= i8)) {
                tEFrameSizei2 = tEFrameSizei5;
            } else if (i < i7 && tEFrameSizei5.b < i8) {
                break;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("calcPreviewSize, size = getPreviewSizeByNearSize = ");
        sb5.append(tEFrameSizei2);
        C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb5));
        return tEFrameSizei2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ttvecamera.TEFrameSizei LJIIIZ(java.util.List<com.ss.android.ttvecamera.TEFrameSizei> r6, com.ss.android.ttvecamera.TEFrameSizei r7, int r8, float r9) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r6)
            if (r7 == 0) goto L3f
            int r0 = r7.a
            if (r0 <= 0) goto L3f
            int r0 = r7.b
            if (r0 <= 0) goto L3f
            java.util.Iterator r6 = r3.iterator()
            int r0 = r7.a
            float r4 = (float) r0
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = r4 * r5
            int r0 = r7.b
            float r0 = (float) r0
            float r4 = r4 / r0
        L1d:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L3f
            java.lang.Object r2 = r6.next()
            com.ss.android.ttvecamera.TEFrameSizei r2 = (com.ss.android.ttvecamera.TEFrameSizei) r2
            int r0 = r2.a
            float r1 = (float) r0
            float r1 = r1 * r5
            int r0 = r2.b
            float r0 = (float) r0
            float r1 = r1 / r0
            float r0 = r4 - r1
            float r0 = java.lang.Math.abs(r0)
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 <= 0) goto L1d
            r6.remove()
            goto L1d
        L3f:
            Y.AComparatorS86S0000000_35 r1 = new Y.AComparatorS86S0000000_35
            r0 = 7
            r1.<init>(r0)
            java.util.Collections.sort(r3, r1)
            java.util.Iterator r1 = r3.iterator()
        L4c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r2 = r1.next()
            com.ss.android.ttvecamera.TEFrameSizei r2 = (com.ss.android.ttvecamera.TEFrameSizei) r2
            int r0 = r2.a
            if (r0 > r8) goto L4c
        L5c:
            byte r0 = X.C1766340vxN.LJIIIIZZ
            r0 = r0 & 8
            if (r0 == 0) goto L79
            if (r2 == 0) goto L70
            int r1 = r2.a
            int r0 = r7.a
            if (r1 <= r0) goto L70
            int r1 = r2.b
            int r0 = r7.b
            if (r1 > r0) goto Lb6
        L70:
            com.ss.android.ttvecamera.TEFrameSizei r0 = LIZ(r3, r7)
            if (r0 == 0) goto L8e
            return r0
        L77:
            r2 = 0
            goto L5c
        L79:
            if (r2 == 0) goto L87
            int r1 = r2.a
            int r0 = r7.a
            if (r1 < r0) goto L87
            int r1 = r2.b
            int r0 = r7.b
            if (r1 >= r0) goto Lb6
        L87:
            com.ss.android.ttvecamera.TEFrameSizei r0 = LIZ(r3, r7)
            if (r0 == 0) goto L8e
            return r0
        L8e:
            if (r2 != 0) goto Lb6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getClosestSupportedSize failed, maxWidth: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", accuracy: "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = ", previewSize: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "TECameraUtils"
            X.C1766350vxO.LIZIZ(r0, r1)
            return r2
        Lb6:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1766340vxN.LJIIIZ(java.util.List, com.ss.android.ttvecamera.TEFrameSizei, int, float):com.ss.android.ttvecamera.TEFrameSizei");
    }

    public static int[] LJIILIIL(List list, int[] iArr, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requiredFpsRange : [");
        sb.append(iArr[0]);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(iArr[1]);
        sb.append("]");
        C1766350vxO.LIZ("TECameraUtils", StringBuilderCache.release(sb));
        if (i == 1) {
            C1766350vxO.LIZ("TECameraUtils", "fixed framerate for all cameras");
            return LJIIL(list, iArr);
        }
        if (i == 2) {
            if (i2 == 0) {
                C1766350vxO.LIZ("TECameraUtils", "fixed framerate for rear camera");
                return LJIIL(list, iArr);
            }
            C1766350vxO.LIZ("TECameraUtils", "dynamic framerate for front camera");
            return LJIIIIZZ(list, iArr);
        }
        if (i == 3) {
            C1766350vxO.LIZ("TECameraUtils", "dynamic framerate without select");
            return (int[]) Collections.min(list, new AComparatorS808S0100000_27(iArr, 0));
        }
        if (i == 4) {
            C1766350vxO.LIZ("TECameraUtils", "framerate by user");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int[] iArr2 = (int[]) it.next();
                if (iArr2[0] == iArr[0] && iArr2[1] == iArr[1]) {
                    return iArr;
                }
            }
            return LJIIIIZZ(list, iArr);
        }
        C1766350vxO.LIZ("TECameraUtils", "dynamic framerate");
        return LJIIIIZZ(list, iArr);
    }

    public static Object LJI(String str, int i, Context context, InterfaceC1768760w1H interfaceC1768760w1H, Handler handler, InterfaceC1766290vxI interfaceC1766290vxI) throws NoSuchMethodException, SecurityException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getMethod("create", Integer.TYPE, Context.class, InterfaceC1768760w1H.class, Handler.class, InterfaceC1766290vxI.class);
            method.setAccessible(true);
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{Integer.valueOf(i), context, interfaceC1768760w1H, handler, interfaceC1766290vxI});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraUtils", "createCameraInstance", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createCameraInstance for ");
            sb.append(str);
            sb.append(", exception occurred.");
            C1766350vxO.LJFF("TECameraUtils", StringBuilderCache.release(sb), e);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createCameraInstance for ");
        sb2.append(str);
        sb2.append(", cost time = ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append("ms, cameraInstance = ");
        sb2.append(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
        C1766350vxO.LIZLLL("TECameraUtils", StringBuilderCache.release(sb2));
        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }
}
