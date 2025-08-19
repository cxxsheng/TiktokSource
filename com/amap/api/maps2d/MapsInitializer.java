package com.amap.api.maps2d;

import android.content.Context;
import com.amap.api.mapcore2d.ar;
import com.amap.api.mapcore2d.cs;
import com.amap.api.mapcore2d.cw;
import com.amap.api.mapcore2d.q;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public final class MapsInitializer {
    public static boolean a = true;
    public static boolean b = false;
    public static int c = 1;
    public static String sdcardDir = "";

    public static String getVersion() {
        return "6.0.0";
    }

    public static boolean getNetworkEnable() {
        return a;
    }

    public static int getProtocol() {
        return c;
    }

    public static boolean getUpdateDataActiveEnable() {
        return b;
    }

    public static void setApiKey(String str) {
        cs.a(str);
    }

    public static void setNetworkEnable(boolean z) {
        a = z;
    }

    public static void setUpdateDataActiveEnable(boolean z) {
        b = z;
    }

    public static void loadWorldGridMap(boolean z) {
        q.i = !z ? 1 : 0;
    }

    public static void initialize(Context context) {
        if (context != null) {
            ar.a = context.getApplicationContext();
        }
    }

    public static void setProtocol(int i) {
        boolean z;
        c = i;
        cw cwVarA = cw.a();
        if (c == 2) {
            z = true;
        } else {
            z = false;
        }
        cwVarA.a(z);
    }

    public static void replaceURL(String str, String str2) {
        if (str != null && !str.equals("")) {
            q.h = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("DIY");
            q.g = StringBuilderCache.release(sb);
            if (str.contains("openstreetmap")) {
                q.c = 19;
            }
        }
    }
}
