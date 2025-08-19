package com.bytedance.android.ec.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class RitTagTrack implements Serializable {

    @SerializedName("event_param")
    public final RightTagEventParam eventParam;

    @SerializedName("tag_code")
    public final String tagCode;
    public boolean visibile;

    public final RightTagEventParam getEventParam() {
        return this.eventParam;
    }

    public final String getTagCode() {
        return this.tagCode;
    }

    public final boolean getVisibile() {
        return this.visibile;
    }

    public final void setVisibile(boolean z) {
        this.visibile = z;
    }
}
