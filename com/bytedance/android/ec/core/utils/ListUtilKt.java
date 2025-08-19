package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ListUtilKt {
    public static final <T> String toStringWithLinkSymbol(List<? extends T> list, String placeholder, String linkSymbol) {
        boolean z;
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(linkSymbol, "linkSymbol");
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            try {
                for (T t2 : list) {
                    if (t2 == null) {
                        sb.append(placeholder);
                    } else {
                        sb.append(t2.toString());
                    }
                    sb.append(linkSymbol);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.lis12", "tstrwlinsym", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "error");
            }
        }
        if (sb.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
