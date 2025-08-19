package com.bytedance.android.ec.core.monitor;

import android.content.Context;

/* loaded from: classes53.dex */
public interface IMonitorService {
    void monitor(Context context, String str, String str2, String str3, String str4);

    void monitorParams(Context context, String str, String str2, String str3, String str4);

    void monitorParams(Context context, String str, String str2, String str3, String str4, String str5);

    public static final class DefaultImpls {
        public static /* synthetic */ void monitor$default(IMonitorService iMonitorService, Context context, String str, String str2, String str3, String str4, int i, Object obj) {
            String str5 = str3;
            if (obj == null) {
                String str6 = null;
                if ((i & 8) != 0) {
                    str5 = null;
                }
                if ((i & 16) == 0) {
                    str6 = str4;
                }
                iMonitorService.monitor(context, str, str2, str5, str6);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monitor");
        }
    }
}
