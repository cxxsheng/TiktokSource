package com.bytedance.android.ec.local.api.slice;

import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes53.dex */
public interface ISliceDebugService {
    List<Object> LIZ();

    String getGeckoAccessKey();

    List<Pair<String, Boolean>> getSelectedForestFetchers();

    void openDebugPanel(Map<String, ? extends Object> map);

    void setShowSliceTag(boolean z);

    boolean showSliceTag();
}
