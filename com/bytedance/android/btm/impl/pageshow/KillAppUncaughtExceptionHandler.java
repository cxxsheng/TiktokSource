package com.bytedance.android.btm.impl.pageshow;

import X.C20308514Rs;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.lang.Thread;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class KillAppUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
    public static Thread.UncaughtExceptionHandler LIZ;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) throws JSONException {
        Object objLIZ;
        PageInfo pageInfoCurrent;
        ALogger.INSTANCE.btm("UncaughtExceptionHandler", true, new ALambdaS872S0100000_41(thread, 4));
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJFF() == 1 && (objLIZ = C20308514Rs.LIZ()) != null) {
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(objLIZ);
            if (pageInfoStackLJIIIIZZ != null && (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) != null) {
                PageShowLog pageShowLog = PageShowLog.LIZLLL;
                PageInfo pageInfoCopy = pageInfoCurrent.copy();
                pageShowLog.getClass();
                PageShowLog.LJIIIIZZ(pageInfoCopy, "crash", true);
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = LIZ;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
