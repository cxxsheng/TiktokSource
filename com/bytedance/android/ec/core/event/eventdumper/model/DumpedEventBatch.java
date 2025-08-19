package com.bytedance.android.ec.core.event.eventdumper.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DumpedEventBatch implements Serializable {

    @SerializedName("event_list")
    public List<DumpedEvent> dumpedEventList;

    @SerializedName("result")
    public Result result;

    public final DumpedEventBatch copy(Result result, List<DumpedEvent> list) {
        return new DumpedEventBatch(result, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DumpedEventBatch)) {
            return false;
        }
        DumpedEventBatch dumpedEventBatch = (DumpedEventBatch) obj;
        return Intrinsics.areEqual(this.result, dumpedEventBatch.result) && Intrinsics.areEqual(this.dumpedEventList, dumpedEventBatch.dumpedEventList);
    }

    public int hashCode() {
        Result result = this.result;
        int iHashCode = (result == null ? 0 : result.hashCode()) * 31;
        List<DumpedEvent> list = this.dumpedEventList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DumpedEventBatch(result=");
        sb.append(this.result);
        sb.append(", dumpedEventList=");
        sb.append(this.dumpedEventList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DumpedEvent> getDumpedEventList() {
        return this.dumpedEventList;
    }

    public final Result getResult() {
        return this.result;
    }

    public DumpedEventBatch() {
        this(null, null);
    }

    public final void setDumpedEventList(List<DumpedEvent> list) {
        this.dumpedEventList = list;
    }

    public final void setResult(Result result) {
        this.result = result;
    }

    public DumpedEventBatch(Result result, List<DumpedEvent> list) {
        this.result = result;
        this.dumpedEventList = list;
    }
}
