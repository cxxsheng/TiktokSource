package com.bytedance.android.live.core.monitor;

import X.C1430760nE7;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.core.network.CustomApiServerException;

/* loaded from: classes51.dex */
public final class BaseFeedMonitorExt {
    public static final BaseFeedMonitorExt INSTANCE = new BaseFeedMonitorExt();

    public final String getLogId(Throwable th) {
        C1430760nE7 response;
        if (th instanceof CustomApiServerException) {
            return ((CustomApiServerException) th).getXTtLogId();
        }
        if (!(th instanceof ResponseNoDataException) || (response = ((ResponseNoDataException) th).getResponse()) == null) {
            return null;
        }
        return response.logId;
    }
}
