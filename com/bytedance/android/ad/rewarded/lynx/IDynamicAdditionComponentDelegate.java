package com.bytedance.android.ad.rewarded.lynx;

import com.ss.android.excitingvideo.model.data.ComponentLayoutParams;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IDynamicAdditionComponentDelegate {
    String add(String str, JSONObject jSONObject, ComponentLayoutParams componentLayoutParams);

    void remove(String str);
}
