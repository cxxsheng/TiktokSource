package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.lang.Thread;

/* loaded from: classes41.dex */
public class ec implements Thread.UncaughtExceptionHandler {
    public static ec a;
    public Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();
    public Context c;
    public da d;

    public void a(Throwable th) {
        String strA = db.a(th);
        try {
            if (!TextUtils.isEmpty(strA)) {
                if ((strA.contains("amapdynamic") || strA.contains("admic")) && strA.contains("com.amap.api")) {
                    dt dtVar = new dt(this.c, ed.c());
                    if (strA.contains("loc")) {
                        eb.a(dtVar, this.c, "loc");
                    }
                    if (strA.contains("navi")) {
                        eb.a(dtVar, this.c, "navi");
                    }
                    if (strA.contains("sea")) {
                        eb.a(dtVar, this.c, "sea");
                    }
                    if (strA.contains("2dmap")) {
                        eb.a(dtVar, this.c, "2dmap");
                    }
                    if (strA.contains("3dmap")) {
                        eb.a(dtVar, this.c, "3dmap");
                        return;
                    }
                    return;
                }
                if (strA.contains("com.autonavi.aps.amapapi.offline")) {
                    eb.a(new dt(this.c, ed.c()), this.c, "OfflineLocation");
                    return;
                }
                if (strA.contains("com.data.carrier_v4")) {
                    eb.a(new dt(this.c, ed.c()), this.c, "Collection");
                    return;
                }
                if (!strA.contains("com.autonavi.aps.amapapi.httpdns") && !strA.contains("com.autonavi.httpdns")) {
                    if (strA.contains("com.amap.api.aiunet")) {
                        eb.a(new dt(this.c, ed.c()), this.c, "aiu");
                        return;
                    } else {
                        if (strA.contains("com.amap.co") || strA.contains("com.amap.opensdk.co") || strA.contains("com.amap.location")) {
                            eb.a(new dt(this.c, ed.c()), this.c, "co");
                            return;
                        }
                        return;
                    }
                }
                eb.a(new dt(this.c, ed.c()), this.c, "HttpDNS");
            }
        } catch (Throwable th2) {
            dl.a(th2, "DynamicExceptionHandler", "uncaughtException");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public ec(Context context, da daVar) {
        this.c = context.getApplicationContext();
        this.d = daVar;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static synchronized ec a(Context context, da daVar) {
        if (a == null) {
            a = new ec(context, daVar);
        }
        return a;
    }
}
