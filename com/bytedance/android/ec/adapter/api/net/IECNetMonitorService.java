package com.bytedance.android.ec.adapter.api.net;

import X.C357770Dtc;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IECNetMonitorService {
    public static final C357770Dtc Companion = new Object() { // from class: X.0Dtc
    };

    boolean canRecord();

    List<Object> interceptors();

    JSONObject netReportParams(String str, Long l);

    void reportECCommonNetRequestEvent(boolean z, int i, String str, int i2, String str2, long j, NetTimingData netTimingData, String str3);
}
