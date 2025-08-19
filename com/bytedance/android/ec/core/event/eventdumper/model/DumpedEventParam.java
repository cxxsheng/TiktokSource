package com.bytedance.android.ec.core.event.eventdumper.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DumpedEventParam implements Serializable {

    @SerializedName("event_context_class_info")
    public ClassInfo eventContextClassInfo;

    @SerializedName("is_from_context")
    public boolean isFromEventContext;

    @SerializedName("param_value")
    public String paramValue;

    public final DumpedEventParam copy(String str, boolean z, ClassInfo classInfo) {
        return new DumpedEventParam(str, z, classInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DumpedEventParam)) {
            return false;
        }
        DumpedEventParam dumpedEventParam = (DumpedEventParam) obj;
        return Intrinsics.areEqual(this.paramValue, dumpedEventParam.paramValue) && this.isFromEventContext == dumpedEventParam.isFromEventContext && Intrinsics.areEqual(this.eventContextClassInfo, dumpedEventParam.eventContextClassInfo);
    }

    public int hashCode() {
        String str = this.paramValue;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.isFromEventContext ? 1231 : 1237)) * 31;
        ClassInfo classInfo = this.eventContextClassInfo;
        return iHashCode + (classInfo != null ? classInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DumpedEventParam(paramValue=");
        sb.append(this.paramValue);
        sb.append(", isFromEventContext=");
        sb.append(this.isFromEventContext);
        sb.append(", eventContextClassInfo=");
        sb.append(this.eventContextClassInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ClassInfo getEventContextClassInfo() {
        return this.eventContextClassInfo;
    }

    public final String getParamValue() {
        return this.paramValue;
    }

    public final boolean isFromEventContext() {
        return this.isFromEventContext;
    }

    public DumpedEventParam() {
        this(null, false, null);
    }

    public final void setEventContextClassInfo(ClassInfo classInfo) {
        this.eventContextClassInfo = classInfo;
    }

    public final void setFromEventContext(boolean z) {
        this.isFromEventContext = z;
    }

    public final void setParamValue(String str) {
        this.paramValue = str;
    }

    public DumpedEventParam(String str, boolean z, ClassInfo classInfo) {
        this.paramValue = str;
        this.isFromEventContext = z;
        this.eventContextClassInfo = classInfo;
    }
}
