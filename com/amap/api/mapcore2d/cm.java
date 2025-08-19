package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.da;
import com.amap.api.maps2d.MapsInitializer;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes41.dex */
public class cm {
    public static double[] a = {7453.642d, 3742.9905d, 1873.333d, 936.89026d, 468.472d, 234.239d, 117.12d, 58.56d, 29.28d, 14.64d, 7.32d, 3.66d, 1.829d, 0.915d, 0.4575d, 0.228d, 0.1144d};

    public static double a(double d, double d2, double d3, double d4, double d5, double d6) {
        return ((d3 - d) * (d6 - d2)) - ((d5 - d) * (d4 - d2));
    }

    public static float a(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 45.0f;
            if (f <= 45.0f) {
                return f;
            }
        }
        return f2;
    }

    public static boolean a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d3 - d;
        double d10 = d8 - d6;
        double d11 = d4 - d2;
        double d12 = d7 - d5;
        double d13 = (d9 * d10) - (d11 * d12);
        if (d13 == 0.0d) {
            return false;
        }
        double d14 = d2 - d6;
        double d15 = d - d5;
        double d16 = ((d12 * d14) - (d10 * d15)) / d13;
        double d17 = ((d14 * d9) - (d15 * d11)) / d13;
        return d16 >= 0.0d && d16 <= 1.0d && d17 >= 0.0d && d17 <= 1.0d;
    }

    public static boolean a(int i, int i2) {
        return i > 0 && i2 > 0;
    }

    public static Bitmap a(String str) {
        try {
            if (ar.a != null) {
                InputStream inputStreamOpen = ar.a.getAssets().open(str);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamOpen);
                inputStreamOpen.close();
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/assets/");
            sb.append(str);
            InputStream resourceAsStream = BitmapDescriptorFactory.class.getResourceAsStream(StringBuilderCache.release(sb));
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(resourceAsStream);
            resourceAsStream.close();
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream2;
        } catch (Throwable th) {
            a(th, "Util", "fromAsset");
            return null;
        }
    }

    public static String a(String... strArr) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : strArr) {
            sb.append(str);
            if (i != strArr.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    public static Bitmap a(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (bitmap.getWidth() * f), (int) (bitmap.getHeight() * f), true);
        } catch (Throwable th) {
            a(th, "Util", "zoomBitmap");
            return null;
        }
    }

    public static double a(LatLng latLng, LatLng latLng2) {
        double d = latLng.longitude;
        double d2 = d * 0.01745329251994329d;
        double d3 = latLng.latitude * 0.01745329251994329d;
        double d4 = latLng2.longitude * 0.01745329251994329d;
        double d5 = latLng2.latitude * 0.01745329251994329d;
        double dSin = Math.sin(d2);
        double dSin2 = Math.sin(d3);
        double dCos = Math.cos(d2);
        double dCos2 = Math.cos(d3);
        double dSin3 = Math.sin(d4);
        double dSin4 = Math.sin(d5);
        double dCos3 = Math.cos(d4);
        double dCos4 = Math.cos(d5);
        double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
        double d6 = dCos3 * dCos4;
        double d7 = dCos4 * dSin3;
        double d8 = dArr[0];
        double d9 = dArr[1];
        double d10 = ((d8 - d6) * (d8 - d6)) + ((d9 - d7) * (d9 - d7));
        double d11 = dArr[2];
        return Math.asin(Math.sqrt(d10 + ((d11 - dSin4) * (d11 - dSin4))) / 2.0d) * 1.27420015798544E7d;
    }

    public static w a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(com.amap.api.maps2d.model.LatLng r42, java.util.List<com.amap.api.maps2d.model.LatLng> r43) {
        /*
            r30 = 4640537203540230144(0x4066800000000000, double:180.0)
            r0 = r42
            double r10 = r0.longitude
            double r8 = r0.latitude
            r13 = r43
            int r2 = r13.size()
            r0 = 3
            r1 = 0
            if (r2 >= r0) goto L16
            return r1
        L16:
            java.lang.Object r2 = r13.get(r1)
            com.amap.api.maps2d.model.LatLng r2 = (com.amap.api.maps2d.model.LatLng) r2
            int r0 = r13.size()
            r17 = 1
            int r0 = r0 + (-1)
            java.lang.Object r0 = r13.get(r0)
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L35
            java.lang.Object r0 = r13.get(r1)
            r13.add(r0)
        L35:
            r12 = 0
            r16 = 0
        L38:
            int r0 = r13.size()
            int r0 = r0 + (-1)
            if (r12 >= r0) goto Lce
            java.lang.Object r0 = r13.get(r12)
            com.amap.api.maps2d.model.LatLng r0 = (com.amap.api.maps2d.model.LatLng) r0
            double r6 = r0.longitude
            java.lang.Object r0 = r13.get(r12)
            com.amap.api.maps2d.model.LatLng r0 = (com.amap.api.maps2d.model.LatLng) r0
            double r4 = r0.latitude
            int r12 = r12 + 1
            java.lang.Object r0 = r13.get(r12)
            com.amap.api.maps2d.model.LatLng r0 = (com.amap.api.maps2d.model.LatLng) r0
            double r2 = r0.longitude
            java.lang.Object r0 = r13.get(r12)
            com.amap.api.maps2d.model.LatLng r0 = (com.amap.api.maps2d.model.LatLng) r0
            double r0 = r0.latitude
            r18 = r6
            r28 = r8
            r32 = r10
            r34 = r8
            r36 = r6
            r38 = r4
            r40 = r2
            r42 = r0
            boolean r6 = b(r32, r34, r36, r38, r40, r42)
            if (r6 == 0) goto L79
            return r17
        L79:
            double r6 = r0 - r4
            double r14 = java.lang.Math.abs(r6)
            r7 = 4472406533629990549(0x3e112e0be826d695, double:1.0E-9)
            int r6 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r6 < 0) goto La0
            r32 = r18
            r34 = r4
            r36 = r10
            r38 = r28
            r40 = r30
            r42 = r28
            boolean r6 = b(r32, r34, r36, r38, r40, r42)
            if (r6 == 0) goto La4
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto La0
        L9e:
            int r16 = r16 + 1
        La0:
            r1 = 0
            r8 = r28
            goto L38
        La4:
            r32 = r2
            r34 = r0
            r36 = r10
            r38 = r28
            r40 = r30
            r42 = r28
            boolean r6 = b(r32, r34, r36, r38, r40, r42)
            if (r6 == 0) goto Lbb
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto La0
            goto L9e
        Lbb:
            r26 = r10
            r32 = r28
            r22 = r2
            r24 = r0
            r20 = r4
            boolean r0 = a(r18, r20, r22, r24, r26, r28, r30, r32)
            if (r0 == 0) goto La0
            int r16 = r16 + 1
            goto La0
        Lce:
            int r0 = r16 % 2
            if (r0 == 0) goto Ld3
            r1 = 1
        Ld3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.cm.a(com.amap.api.maps2d.model.LatLng, java.util.List):boolean");
    }

    public static boolean a(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isFile()) {
                if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i])) {
                    return false;
                }
            } else {
                if (!a(fileArrListFiles[i])) {
                    return false;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
            }
        }
        return true;
    }

    public static da a() {
        try {
            if (q.p == null) {
                da.a aVar = new da.a("2dmap", "6.0.0", "AMAP_SDK_Android_2DMap_6.0.0");
                aVar.a(new String[]{"com.amap.api.maps2d", "com.amap.api.mapcore2d"});
                aVar.a("6.0.0");
                return aVar.a();
            }
            return q.p;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static float b(float f) {
        int i = q.c;
        if (f <= i) {
            i = q.d;
            if (f >= i) {
                return f;
            }
        }
        return i;
    }

    public static int a(Object[] objArr) {
        return Arrays.hashCode(objArr);
    }

    public static String b(Context context) {
        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState().equals("mounted")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath();
        }
        String str = MapsInitializer.sdcardDir;
        if (str != null && !str.equals("")) {
            File file = new File(MapsInitializer.sdcardDir);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "Amap");
            if (!file2.exists()) {
                file2.mkdir();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file2.toString());
            sb.append("/");
            return StringBuilderCache.release(sb);
        }
        File file3 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory(), "AMap");
        if (!file3.exists()) {
            file3.mkdir();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(file3.toString());
        sb2.append("/");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
    
        if (r1 == android.net.NetworkInfo.State.DISCONNECTING) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean a(android.content.Context r4) {
        /*
            java.lang.Class<com.amap.api.mapcore2d.cm> r3 = com.amap.api.mapcore2d.cm.class
            monitor-enter(r3)
            r2 = 0
            if (r4 != 0) goto L8
            monitor-exit(r3)
            return r2
        L8:
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Throwable -> L2c
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L14
            monitor-exit(r3)
            return r2
        L14:
            android.net.NetworkInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L1c
            monitor-exit(r3)
            return r2
        L1c:
            android.net.NetworkInfo$State r1 = r0.getState()     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L2a
            android.net.NetworkInfo$State r0 = android.net.NetworkInfo.State.DISCONNECTED     // Catch: java.lang.Throwable -> L2c
            if (r1 == r0) goto L2a
            android.net.NetworkInfo$State r0 = android.net.NetworkInfo.State.DISCONNECTING     // Catch: java.lang.Throwable -> L2c
            if (r1 != r0) goto L2c
        L2a:
            monitor-exit(r3)
            return r2
        L2c:
            monitor-exit(r3)
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.cm.a(android.content.Context):boolean");
    }

    public static String a(int i) {
        if (i < 1000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("m");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i / 1000);
        sb2.append("km");
        return StringBuilderCache.release(sb2);
    }

    public static String a(String str, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("=");
        sb.append(String.valueOf(obj));
        return StringBuilderCache.release(sb);
    }

    public static void a(Throwable th, String str, String str2) {
        try {
            Cdo cdoE = Cdo.e();
            if (cdoE != null) {
                cdoE.b(th, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean b(double d, double d2, double d3, double d4, double d5, double d6) {
        if (Math.abs(a(d, d2, d3, d4, d5, d6)) < 1.0E-9d && (d - d3) * (d - d5) <= 0.0d && (d2 - d4) * (d2 - d6) <= 0.0d) {
            return true;
        }
        return false;
    }
}
