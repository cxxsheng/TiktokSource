package com.bytedance.android.ec.core.event.eventdumper.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DumpedEvent implements Serializable {

    @SerializedName("event_class_info")
    public DumpedClassInfo dumpedClassInfo;

    @SerializedName("event_params")
    public Map<DumpedEventKey, DumpedEventParam> dumpedDumpedEventParams;

    @SerializedName("event_class_version")
    public Integer eventClassVersion;

    @SerializedName("event_name")
    public String eventName;

    @SerializedName("local_index")
    public Integer localIndex;

    @SerializedName("stack_trace")
    public String stackTrace;

    @SerializedName("time_stamp")
    public long timeStamp;

    public final DumpedEvent copy(String str, Map<DumpedEventKey, DumpedEventParam> map, String str2, long j, DumpedClassInfo dumpedClassInfo, Integer num, Integer num2) {
        return new DumpedEvent(str, map, str2, j, dumpedClassInfo, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DumpedEvent)) {
            return false;
        }
        DumpedEvent dumpedEvent = (DumpedEvent) obj;
        return Intrinsics.areEqual(this.eventName, dumpedEvent.eventName) && Intrinsics.areEqual(this.dumpedDumpedEventParams, dumpedEvent.dumpedDumpedEventParams) && Intrinsics.areEqual(this.stackTrace, dumpedEvent.stackTrace) && this.timeStamp == dumpedEvent.timeStamp && Intrinsics.areEqual(this.dumpedClassInfo, dumpedEvent.dumpedClassInfo) && Intrinsics.areEqual(this.localIndex, dumpedEvent.localIndex) && Intrinsics.areEqual(this.eventClassVersion, dumpedEvent.eventClassVersion);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<DumpedEventKey, DumpedEventParam> map = this.dumpedDumpedEventParams;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.stackTrace;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        long j = this.timeStamp;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        DumpedClassInfo dumpedClassInfo = this.dumpedClassInfo;
        int iHashCode4 = (i + (dumpedClassInfo == null ? 0 : dumpedClassInfo.hashCode())) * 31;
        Integer num = this.localIndex;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.eventClassVersion;
        return iHashCode5 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DumpedEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", dumpedDumpedEventParams=");
        sb.append(this.dumpedDumpedEventParams);
        sb.append(", stackTrace=");
        sb.append(this.stackTrace);
        sb.append(", timeStamp=");
        sb.append(this.timeStamp);
        sb.append(", dumpedClassInfo=");
        sb.append(this.dumpedClassInfo);
        sb.append(", localIndex=");
        sb.append(this.localIndex);
        sb.append(", eventClassVersion=");
        sb.append(this.eventClassVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DumpedClassInfo getDumpedClassInfo() {
        return this.dumpedClassInfo;
    }

    public final Map<DumpedEventKey, DumpedEventParam> getDumpedDumpedEventParams() {
        return this.dumpedDumpedEventParams;
    }

    public final Integer getEventClassVersion() {
        return this.eventClassVersion;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Integer getLocalIndex() {
        return this.localIndex;
    }

    public final String getStackTrace() {
        return this.stackTrace;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public DumpedEvent() {
        this(null, null, null, System.currentTimeMillis(), null, null, null);
    }

    public final void setDumpedClassInfo(DumpedClassInfo dumpedClassInfo) {
        this.dumpedClassInfo = dumpedClassInfo;
    }

    public final void setDumpedDumpedEventParams(Map<DumpedEventKey, DumpedEventParam> map) {
        this.dumpedDumpedEventParams = map;
    }

    public final void setEventClassVersion(Integer num) {
        this.eventClassVersion = num;
    }

    public final void setEventName(String str) {
        this.eventName = str;
    }

    public final void setLocalIndex(Integer num) {
        this.localIndex = num;
    }

    public final void setStackTrace(String str) {
        this.stackTrace = str;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public DumpedEvent(String str, Map<DumpedEventKey, DumpedEventParam> map, String str2, long j, DumpedClassInfo dumpedClassInfo, Integer num, Integer num2) {
        this.eventName = str;
        this.dumpedDumpedEventParams = map;
        this.stackTrace = str2;
        this.timeStamp = j;
        this.dumpedClassInfo = dumpedClassInfo;
        this.localIndex = num;
        this.eventClassVersion = num2;
    }
}
