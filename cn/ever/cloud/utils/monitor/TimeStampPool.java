package cn.ever.cloud.utils.monitor;

import android.os.SystemClock;
import cn.ever.cloud.utils.error.ClientError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class TimeStampPool {
    public static TimeStampPool pool = getInstance();
    public long appStartTime;
    public final Map<String, TimeZone> timeZoneMap = new ConcurrentHashMap();

    private long currentTimeStamp() {
        return SystemClock.elapsedRealtime();
    }

    public static long getAppStartTime() {
        return pool.appStartTime;
    }

    public static class TimeZone {
        public long endAt;
        public long startAt;

        public long duration() {
            checkDuration();
            return this.endAt - this.startAt;
        }

        private void checkDuration() {
            if (this.endAt - this.startAt >= 0) {
            } else {
                throw ClientError.Companion.internal("invalid service duration, end time should bigger than start time!");
            }
        }

        public TimeZone onEnd(long j) {
            setEndAt(j);
            return this;
        }

        public TimeZone(long j) {
            this.startAt = j;
        }

        private void setEndAt(long j) {
            this.endAt = j;
            checkDuration();
        }

        public TimeZone(long j, long j2) {
            this.startAt = j;
            setEndAt(j2);
        }
    }

    public static TimeStampPool getInstance() {
        if (pool == null) {
            synchronized (TimeStampPool.class) {
                if (pool == null) {
                    pool = new TimeStampPool();
                }
            }
        }
        return pool;
    }

    public static void setAppStartTime(long j) {
        pool.appStartTime = j;
    }

    public static long serviceStart(String str, String str2) {
        return pool.recordServiceStart(str, str2);
    }

    private long recordServiceStart(String str, String str2) {
        String strCreateSignature = createSignature(str, str2);
        long jCurrentTimeStamp = currentTimeStamp();
        this.timeZoneMap.put(strCreateSignature, new TimeZone(jCurrentTimeStamp));
        return jCurrentTimeStamp;
    }

    private String createSignature(String str, String str2) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (str2 == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(".");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public static TimeZone onServiceEnd(String str, String str2) {
        String strCreateSignature = pool.createSignature(str, str2);
        TimeZone timeZoneRemove = pool.timeZoneMap.remove(strCreateSignature);
        if (timeZoneRemove != null) {
            timeZoneRemove.onEnd(pool.currentTimeStamp());
            return timeZoneRemove;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strCreateSignature);
        sb.append(" doesn't exist in pool");
        throw new IllegalMonitorStateException(StringBuilderCache.release(sb));
    }

    public static TimeZone onServicePause(String str, String str2) {
        String strCreateSignature = pool.createSignature(str, str2);
        TimeZone timeZone = pool.timeZoneMap.get(strCreateSignature);
        if (timeZone != null) {
            timeZone.onEnd(pool.currentTimeStamp());
            return timeZone;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strCreateSignature);
        sb.append(" doesn't exist in pool");
        throw new IllegalMonitorStateException(StringBuilderCache.release(sb));
    }
}
