package com.bytedance.android.ecom.slice.ext.template.gecko;

import com.bytedance.forest.Forest;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public interface ISlcGeckoConfig {
    Forest createForestInstance(String str);

    JSONObject getGeckoSwitch();

    ISlcGeckoDebug getSlcGeckoDebug();
}
