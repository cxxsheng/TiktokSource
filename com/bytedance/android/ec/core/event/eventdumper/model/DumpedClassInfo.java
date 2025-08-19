package com.bytedance.android.ec.core.event.eventdumper.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes2.dex */
public final class DumpedClassInfo implements Serializable {

    @SerializedName("event_class_info")
    public ClassInfo eventClassInfo;

    @SerializedName("post_location_class_info")
    public ClassInfo postLocationClassInfo;

    public final ClassInfo getEventClassInfo() {
        return this.eventClassInfo;
    }

    public final ClassInfo getPostLocationClassInfo() {
        return this.postLocationClassInfo;
    }

    public final void setEventClassInfo(ClassInfo classInfo) {
        this.eventClassInfo = classInfo;
    }

    public final void setPostLocationClassInfo(ClassInfo classInfo) {
        this.postLocationClassInfo = classInfo;
    }
}
