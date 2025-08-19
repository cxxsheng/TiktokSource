package com.bytedance.android.ec.core.event;

import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes7.dex */
public interface IEventAction {
    void appendEventParams(Map<String, String> map);

    void appendEventParams(Pair<String, String>... pairArr);

    void bindMonitorId(Long l);

    void clearEventParams();

    void doAnyEventAction(String str, Map<String, ? extends Object> map, Pair<String, ? extends Object>... pairArr);

    void doAnyEventActionWithBtm(String str, PageFinder pageFinder, String str2, Map<String, ? extends Object> map, Pair<String, ? extends Object>... pairArr);

    void doEventAction(String str, String str2, PageFinder pageFinder, Map<String, String> map);

    void doEventAction(String str, String str2, PageFinder pageFinder, Pair<String, String>... pairArr);

    void doEventAction(String str, Map<String, String> map, Pair<String, String>... pairArr);

    void doEventAction(String str, Pair<String, String>... pairArr);

    Map<String, String> getBaseParams();

    String getBaseParamsJson();

    void initEventContext(Map<String, String> map);

    void initEventContext(Pair<String, String>... pairArr);
}
