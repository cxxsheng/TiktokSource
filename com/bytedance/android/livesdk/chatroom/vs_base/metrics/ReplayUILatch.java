package com.bytedance.android.livesdk.chatroom.vs_base.metrics;

import X.C1700906ea;
import X.C1721806hx;
import X.C18354070r;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayUILatch {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayUILatch[] $VALUES;
    public static final ReplayUILatch MAIN_UI;
    public Long startTime;
    public final Set<ReplayUIMetrics> uiMetricsSet;
    public final String eventName = "vs_video_main_ui";
    public final HashSet<C1700906ea> countDownSet = new HashSet<>();
    public long maxTime = -1;

    public static EnumEntries<ReplayUILatch> getEntries() {
        return $ENTRIES;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final void reset() {
        this.countDownSet.clear();
    }

    public static ReplayUILatch[] values() {
        return (ReplayUILatch[]) $VALUES.clone();
    }

    static {
        ReplayUILatch replayUILatch = new ReplayUILatch(SetsKt__SetsKt.setOf((Object[]) new ReplayUIMetrics[]{ReplayUIMetrics.TOOLBAR, ReplayUIMetrics.EXPAND_AREA, ReplayUIMetrics.BACK_GROUND}));
        MAIN_UI = replayUILatch;
        ReplayUILatch[] replayUILatchArr = {replayUILatch};
        $VALUES = replayUILatchArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayUILatchArr);
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public static ReplayUILatch valueOf(String str) {
        return (ReplayUILatch) Enum.valueOf(ReplayUILatch.class, str);
    }

    public ReplayUILatch(Set set) {
        this.uiMetricsSet = set;
    }

    public final void report(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Long l = this.startTime;
        if (l != null) {
            l.longValue();
            Long l2 = this.startTime;
            Intrinsics.checkNotNull(l2);
            if (l2.longValue() < 0) {
                return;
            }
            HashMap map = new HashMap();
            Iterator<C1700906ea> it = this.countDownSet.iterator();
            while (it.hasNext()) {
                C1700906ea next = it.next();
                long j = next.LIZIZ;
                Long l3 = this.startTime;
                Intrinsics.checkNotNull(l3);
                map.put(next.LIZ.name(), String.valueOf(j - l3.longValue()));
            }
            long j2 = this.maxTime;
            Long l4 = this.startTime;
            Intrinsics.checkNotNull(l4);
            long jLongValue = j2 - l4.longValue();
            ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(C18354070r.class);
            if (iLiveLogFilterLIZJ != null) {
                iLiveLogFilterLIZJ.filter(map);
            }
            map.put("duration", String.valueOf(jLongValue));
            C1721806hx.LIZ(dataCenter).LIZLLL(this.eventName, map, IRoom.class);
        }
    }

    public final void countDown(C1700906ea uiShowData, DataCenter dataCenter) {
        Long l;
        Intrinsics.checkNotNullParameter(uiShowData, "uiShowData");
        if (dataCenter != null && (l = this.startTime) != null) {
            l.longValue();
            Long l2 = this.startTime;
            Intrinsics.checkNotNull(l2);
            if (l2.longValue() < 0) {
                return;
            }
            ReplayUIMetrics replayUIMetrics = uiShowData.LIZ;
            Iterator<C1700906ea> it = this.countDownSet.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ == replayUIMetrics) {
                    return;
                }
            }
            if (this.uiMetricsSet.contains(replayUIMetrics)) {
                this.countDownSet.add(uiShowData);
                this.maxTime = uiShowData.LIZIZ;
                if (this.uiMetricsSet.size() == this.countDownSet.size()) {
                    report(dataCenter);
                }
            }
        }
    }
}
