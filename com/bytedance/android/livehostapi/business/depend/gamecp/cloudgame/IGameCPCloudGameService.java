package com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame;

import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes25.dex */
public interface IGameCPCloudGameService {
    void closeGame(String str, String str2, int i);

    Map<String, Object> createStartParams(String str, String str2, String str3, String str4, List<? extends Pair<String, ? extends Object>> list, Map<String, String> map, int i, boolean z);

    <T> T getTrackParams(long j, String str, String str2);

    void initMonitor(long j, String str, Map<String, String> map);

    void monitorEvent(long j, String str, String str2, Map<String, String> map);

    <T> void setTrackValue(long j, String str, String str2, T t2);

    void trackEvent(long j, String str, String str2, Map<String, String> map);
}
