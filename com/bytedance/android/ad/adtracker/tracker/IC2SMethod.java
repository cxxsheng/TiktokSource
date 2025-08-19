package com.bytedance.android.ad.adtracker.tracker;

import android.view.View;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IC2SMethod {
    void onC2SEvent(View view, String str, long j, List<String> list, boolean z, long j2, String str2, JSONObject jSONObject);

    void onC2SEvent(C2STrackEvent c2STrackEvent);
}
