package com.byted.cast.render.utils;

import com.byted.cast.mediacommon.render.ILatencyListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes43.dex */
public class LatencyControl {
    public String TAG;
    public ILatencyListener latencyListener;
    public String userId;
    public final boolean isCalculateByUser = true;
    public final Map<Long, Long> frameMap = new HashMap();
    public final Map<Long, Long> sendInTimes = new HashMap();
    public final Map<Long, Long> decodeInTimes = new HashMap();
    public final Map<Long, Long> decodedTimes = new HashMap();

    public void setLatencyListener(ILatencyListener iLatencyListener) {
        this.latencyListener = iLatencyListener;
    }

    public void decodeIn(int i, long j) {
        if (!this.frameMap.containsKey(Long.valueOf(j))) {
            return;
        }
        try {
            this.frameMap.get(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public LatencyControl(String str, String str2) {
        this.TAG = "RenderLatency";
        this.userId = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(str2);
        this.TAG = StringBuilderCache.release(sb);
    }

    public void rendered(int i, long j) {
        if (!this.frameMap.containsKey(Long.valueOf(j))) {
            return;
        }
        try {
            Long l = this.frameMap.get(Long.valueOf(j));
            ILatencyListener iLatencyListener = this.latencyListener;
            if (iLatencyListener != null) {
                iLatencyListener.onRendered(this.userId, i, l.longValue(), j);
            }
            this.frameMap.remove(Long.valueOf(j));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void decoded(int i, long j) {
        if (!this.frameMap.containsKey(Long.valueOf(j))) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decoded pts not in frameMap! pts: ");
            sb.append(j);
            Logger.w(str, StringBuilderCache.release(sb));
            return;
        }
        try {
            Long l = this.frameMap.get(Long.valueOf(j));
            ILatencyListener iLatencyListener = this.latencyListener;
            if (iLatencyListener != null) {
                iLatencyListener.onDecoded(this.userId, i, l.longValue(), j);
                this.latencyListener.onRenderIn(this.userId, i, l.longValue(), j);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void sendDataIn(int i, long j, long j2) {
        ILatencyListener iLatencyListener = this.latencyListener;
        if (iLatencyListener != null) {
            iLatencyListener.onDecodeIn(this.userId, i, j, j2);
            if (this.frameMap.size() > 100) {
                Logger.w(this.TAG, "frameMap.size exceed 100, clear");
                this.frameMap.clear();
            }
            this.frameMap.put(Long.valueOf(j2), Long.valueOf(j));
        }
    }
}
