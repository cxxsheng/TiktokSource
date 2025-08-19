package com.bytedance.android.ec.adapter.api.livereplay;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECLiveReplayParams {
    void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> function2);

    JSONObject getEcomLiveParams();

    long getReplayProgress();

    void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> function2);

    Map<String, String> reportParams();

    void seekReplayProgress(long j);
}
