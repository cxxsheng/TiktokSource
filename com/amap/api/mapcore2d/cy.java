package com.amap.api.mapcore2d;

import android.content.Context;
import android.database.Cursor;
import android.net.Proxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* loaded from: classes41.dex */
public class cy {
    /* renamed from: com_amap_api_mapcore2d_cy_-418624808_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m187x8ee90c98(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-418624808);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int b() {
        try {
            return Proxy.getDefaultPort();
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gdp");
            return -1;
        }
    }

    public static String a() {
        String defaultHost;
        try {
            defaultHost = Proxy.getDefaultHost();
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gdh");
            defaultHost = null;
        }
        if (defaultHost == null) {
            return "null";
        }
        return defaultHost;
    }

    public static String a(String str) {
        return db.c(str);
    }

    public static boolean c(Context context) {
        if (cu.r(context) == 0) {
            return true;
        }
        return false;
    }

    public static java.net.Proxy a(Context context) {
        try {
            return a(context, new URI("http://restapi.amap.com"));
        } catch (Throwable th) {
            Cdo.c(th, "pu", "gp");
            return null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a4: MOVE (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:17236132), block:B:44:0x00a4 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x014c: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:110:0x0156 (LINE:17236300), block:B:105:0x014c */
    /* JADX WARN: Removed duplicated region for block: B:102:0x013f A[Catch: all -> 0x0157, TryCatch #9 {all -> 0x0157, blocks: (B:100:0x0139, B:102:0x013f), top: B:121:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5 A[PHI: r4 r5
      0x00b5: PHI (r4v23 java.lang.String) = (r4v20 java.lang.String), (r4v26 java.lang.String) binds: [B:52:0x00b0, B:24:0x0071] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r5v5 int) = (r5v4 int), (r5v6 int) binds: [B:52:0x00b0, B:24:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2 A[Catch: all -> 0x014b, TryCatch #3 {all -> 0x014b, blocks: (B:61:0x00c0, B:69:0x00d7, B:71:0x00e2, B:73:0x00f6, B:75:0x00fc, B:80:0x0107, B:83:0x010e, B:85:0x0114, B:87:0x011a, B:92:0x0126), top: B:114:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012b A[PHI: r4
      0x012b: PHI (r4v7 java.lang.String) = (r4v2 java.lang.String), (r4v9 java.lang.String) binds: [B:84:0x0112, B:81:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.net.Proxy b(android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.cy.b(android.content.Context):java.net.Proxy");
    }

    public static boolean a(String str, int i) {
        if (str != null && str.length() > 0 && i != -1) {
            return true;
        }
        return false;
    }

    public static java.net.Proxy a(Context context, URI uri) {
        java.net.Proxy proxy;
        if (c(context)) {
            try {
                List<java.net.Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect != null && !listSelect.isEmpty() && (proxy = listSelect.get(0)) != null) {
                    if (proxy.type() != Proxy.Type.DIRECT) {
                        return proxy;
                    }
                }
                return null;
            } catch (Throwable th) {
                Cdo.c(th, "pu", "gpsc");
            }
        }
        return null;
    }
}
