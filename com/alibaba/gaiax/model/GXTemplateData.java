package com.alibaba.gaiax.model;

import com.alibaba.gaiax.api.GXIDataListener;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXTemplateData {
    public final JSONObject data;
    public GXIDataListener dataListener;
    public GXIEventListener eventListener;
    public int scrollIndex;
    public Object tag;
    public GXITrackListener trackListener;

    private Object[] getObjects() {
        return new Object[]{this.data};
    }

    public final GXTemplateData copy(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new GXTemplateData(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXTemplateData) {
            return CheckNpe.checkEqual(((GXTemplateData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXTemplateData:%s", getObjects());
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final GXIDataListener getDataListener() {
        return this.dataListener;
    }

    public final GXIEventListener getEventListener() {
        return this.eventListener;
    }

    public final int getScrollIndex() {
        return this.scrollIndex;
    }

    public final Object getTag() {
        return this.tag;
    }

    public final GXITrackListener getTrackListener() {
        return this.trackListener;
    }

    public final void setDataListener(GXIDataListener gXIDataListener) {
        this.dataListener = gXIDataListener;
    }

    public final void setEventListener(GXIEventListener gXIEventListener) {
        this.eventListener = gXIEventListener;
    }

    public final void setScrollIndex(int i) {
        this.scrollIndex = i;
    }

    public final void setTag(Object obj) {
        this.tag = obj;
    }

    public final void setTrackListener(GXITrackListener gXITrackListener) {
        this.trackListener = gXITrackListener;
    }

    public GXTemplateData(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.scrollIndex = -1;
    }
}
