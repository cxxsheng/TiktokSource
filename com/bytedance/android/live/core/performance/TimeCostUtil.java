package com.bytedance.android.live.core.performance;

import X.C1132004Od;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes34.dex */
public final class TimeCostUtil {
    public static final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>(CameraPositionSearchWaitTime.DEFAULT);
    public static final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>(CameraPositionSearchWaitTime.DEFAULT);

    /* loaded from: classes25.dex */
    public enum Tag {
        LiveFeedInit,
        LiveFeedPreview,
        LiveFeedScroll,
        StartLivePlay,
        ScrollWatchLivePlay,
        CreateStartLivePreview,
        CreateLive,
        ShowBInteractionFirstWidget,
        ShowVideoGift,
        ShowBarrage,
        ShowCInteractionFirstWidget,
        LivePk,
        ShowBEFViewGift
    }

    public static void LIZ(Tag tag) {
        if (tag == null) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(tag.name())) {
            concurrentHashMap.remove(tag.name());
        }
        ConcurrentHashMap<String, Long> concurrentHashMap2 = LIZIZ;
        if (concurrentHashMap2.containsKey(tag.name())) {
            concurrentHashMap2.remove(tag.name());
        }
        C1132004Od c1132004Od = C1132004Od.LIZ;
        tag.name();
        c1132004Od.getClass();
    }

    public static HashMap<String, String> LIZIZ(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put(str, str2);
        return map;
    }
}
