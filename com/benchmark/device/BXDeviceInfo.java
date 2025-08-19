package com.benchmark.device;

import X.C0IJ0;
import X.C1784050wPw;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BXDeviceInfo {
    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(619344244);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static native void nativeGPUInfoInit();

    public static native void nativeGPUInfoRelease();

    public static native String nativeGetCpuModelName();

    public static native String nativeGetGLExtensions();

    public static native String nativeGetGLRenderer();

    public static native String nativeGetGLVendor();

    public static native String nativeGetGLVersion();

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0072, code lost:
    
        if (0 != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0053, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[Catch: IOException | NumberFormatException -> 0x005b, all -> 0x0064, Exception -> 0x006e, TryCatch #5 {IOException | NumberFormatException -> 0x005b, blocks: (B:10:0x002c, B:12:0x0033, B:19:0x0042, B:26:0x0056, B:24:0x0050, B:25:0x0053, B:16:0x003d), top: B:50:0x002c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJ(android.content.Context r10) throws java.io.IOException {
        /*
            android.app.ActivityManager$MemoryInfo r1 = new android.app.ActivityManager$MemoryInfo
            r1.<init>()
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r10.getSystemService(r0)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r3 = -1
            if (r0 == 0) goto L1c
            r0.getMemoryInfo(r1)
            long r1 = r1.totalMem
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L7c
        L1a:
            r3 = 0
            goto L1f
        L1c:
            r1 = -1
            goto L1a
        L1f:
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            java.lang.String r0 = "/proc/meminfo"
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            java.lang.String r10 = "MemTotal"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r0]     // Catch: java.lang.Throwable -> L64 java.lang.Exception -> L6e
            int r7 = r8.read(r9)     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L64 java.lang.Exception -> L6e
            r6 = 0
        L31:
            if (r6 >= r7) goto L5b
            r3 = r9[r6]     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L64 java.lang.Exception -> L6e
            r0 = 10
            if (r3 == r0) goto L3d
            if (r6 != 0) goto L53
            if (r3 != r0) goto L3f
        L3d:
            int r6 = r6 + 1
        L3f:
            r5 = r6
        L40:
            if (r5 >= r7) goto L53
            int r4 = r5 - r6
            r3 = r9[r5]     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L64 java.lang.Exception -> L6e
            char r0 = r10.charAt(r4)     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L64 java.lang.Exception -> L6e
            if (r3 != r0) goto L53
            r0 = 7
            if (r4 != r0) goto L50
            goto L56
        L50:
            int r5 = r5 + 1
            goto L40
        L53:
            int r6 = r6 + 1
            goto L31
        L56:
            int r0 = LIZIZ(r9, r5)     // Catch: java.lang.Throwable -> L5b java.lang.Throwable -> L64 java.lang.Exception -> L6e
            goto L5c
        L5b:
            r0 = -1
        L5c:
            long r3 = (long) r0
            r1 = 1024(0x400, double:5.06E-321)
            long r1 = r1 * r3
            r8.close()     // Catch: java.lang.Exception -> L78
            return r1
        L64:
            r1 = move-exception
            r8.close()     // Catch: java.lang.Exception -> L69
            throw r1
        L69:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            throw r1
        L6e:
            r3 = r8
            goto L74
        L70:
            r1 = move-exception
            throw r1
        L72:
            if (r3 == 0) goto L7c
        L74:
            r3.close()     // Catch: java.lang.Exception -> L78
            return r1
        L78:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.benchmark.device.BXDeviceInfo.LJ(android.content.Context):long");
    }

    public static C0IJ0 LIZLLL(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        C0IJ0 c0ij0 = new C0IJ0();
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            defaultDisplay.getMetrics(displayMetrics);
            c0ij0.LIZ = displayMetrics.widthPixels;
            c0ij0.LIZIZ = displayMetrics.heightPixels;
            c0ij0.LIZJ = displayMetrics.xdpi;
            c0ij0.LIZLLL = displayMetrics.ydpi;
            c0ij0.LJ = displayMetrics.density;
            c0ij0.LJFF = displayMetrics.densityDpi;
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            int i = point.x;
            if (i > c0ij0.LIZ) {
                c0ij0.LIZ = i;
            }
            int i2 = point.y;
            if (i2 > c0ij0.LIZIZ) {
                c0ij0.LIZIZ = i2;
            }
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
            int i3 = displayMetrics.widthPixels;
            if (i3 > c0ij0.LIZ) {
                c0ij0.LIZ = i3;
            }
            int i4 = displayMetrics.heightPixels;
            if (i4 > c0ij0.LIZIZ) {
                c0ij0.LIZIZ = i4;
            }
            int physicalWidth = defaultDisplay.getMode().getPhysicalWidth();
            int physicalHeight = defaultDisplay.getMode().getPhysicalHeight();
            if (physicalWidth > c0ij0.LIZ) {
                c0ij0.LIZ = physicalWidth;
            }
            if (physicalHeight > c0ij0.LIZIZ) {
                c0ij0.LIZIZ = physicalHeight;
            }
            c0ij0.LJI = Math.sqrt(Math.pow(c0ij0.LIZ / c0ij0.LIZJ, 2.0d) + Math.pow(c0ij0.LIZIZ / c0ij0.LIZLLL, 2.0d));
        }
        return c0ij0;
    }

    public static JSONObject LIZJ(Context context) throws JSONException {
        new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        JSONObject jSONObject = new JSONObject();
        if (windowManager != null) {
            try {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (Build.VERSION.SDK_INT >= 24) {
                    Display.HdrCapabilities hdrCapabilities = defaultDisplay.getHdrCapabilities();
                    HashMap map = new HashMap();
                    map.put(1, "Dolby Vision");
                    map.put(3, "HLG");
                    map.put(2, "HDR 10");
                    map.put(4, "HDR 10+");
                    int[] supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
                    JSONArray jSONArray = new JSONArray();
                    for (int i : supportedHdrTypes) {
                        jSONArray.put(map.get(Integer.valueOf(i)));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Supported HDR TYPE: ");
                        sb.append((String) map.get(Integer.valueOf(i)));
                        StringBuilderCache.release(sb);
                        C1784050wPw.LIZ("ByteBench");
                    }
                    jSONObject.put("hdrFeature_display", jSONArray);
                }
                MediaCodecInfo codecInfo = MediaCodec.createEncoderByType("video/hevc").getCodecInfo();
                String[] supportedTypes = codecInfo.getSupportedTypes();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("encoder supported formats ");
                sb2.append(Arrays.toString(supportedTypes));
                StringBuilderCache.release(sb2);
                C1784050wPw.LIZJ("ByteBench");
                MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfo.getCapabilitiesForType(supportedTypes[0]);
                JSONArray jSONArray2 = new JSONArray();
                for (int i2 : capabilitiesForType.colorFormats) {
                    jSONArray2.put(i2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Supported HDR MideaCodec: ");
                    sb3.append(i2);
                    StringBuilderCache.release(sb3);
                    C1784050wPw.LIZ("ByteBench");
                }
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = capabilitiesForType.profileLevels;
                JSONArray jSONArray3 = new JSONArray();
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    jSONArray3.put(codecProfileLevel.profile);
                }
                jSONObject.put("hdrFeature_mideacodec_profileLevels", jSONArray3);
                jSONObject.put("hdrFeature_mideacodec", jSONArray2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                C1784050wPw.LIZ("ByteBench");
            } catch (IOException | JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject getAllDeviceInfoToJson(Context context) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            long jLIZ = -1;
            jSONObject.putOpt("app_storage_size", -1L);
            jSONObject.putOpt("model", Build.MODEL);
            jSONObject.putOpt("os_api_level", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("device", Build.DEVICE);
            jSONObject.putOpt(Constants.PHONE_BRAND, Build.BRAND);
            jSONObject.putOpt("product", Build.PRODUCT);
            jSONObject.putOpt("os_version", Build.VERSION.RELEASE);
            jSONObject.putOpt("board", Build.BOARD);
            jSONObject.putOpt("hardware", Build.HARDWARE);
            String[] strArr = Build.SUPPORTED_ABIS;
            String strRelease = "";
            if (strArr != null) {
                for (String str : strArr) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(str);
                    sb.append("_");
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            jSONObject.putOpt("abis", strRelease);
            C0IJ0 c0ij0LIZLLL = LIZLLL(context);
            jSONObject.putOpt("screen_width", Integer.valueOf(c0ij0LIZLLL.LIZ));
            jSONObject.putOpt("screen_height", Integer.valueOf(c0ij0LIZLLL.LIZIZ));
            jSONObject.putOpt("width_dpi", Float.valueOf(c0ij0LIZLLL.LIZJ));
            jSONObject.putOpt("height_dpi", Float.valueOf(c0ij0LIZLLL.LIZLLL));
            jSONObject.putOpt("density", Float.valueOf(c0ij0LIZLLL.LJ));
            jSONObject.putOpt("density_dpi", Float.valueOf(c0ij0LIZLLL.LJFF));
            jSONObject.putOpt("screen_inch", Double.valueOf(c0ij0LIZLLL.LJI));
            jSONObject.putOpt("memory_total_size", Long.valueOf(LJ(context)));
            jSONObject.putOpt("storage_total_external_size", -1L);
            if (Environment.getRootDirectory() != null) {
                try {
                    StatFs statFs = new StatFs(Environment.getRootDirectory().getPath());
                    jLIZ = LIZ(statFs) * statFs.getBlockSizeLong();
                } catch (IllegalArgumentException unused) {
                }
            }
            jSONObject.putOpt("storage_total_internal_size", Long.valueOf(jLIZ));
            jSONObject.put("hdr_feature", LIZJ(context));
            return jSONObject;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static int LIZIZ(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }
}
