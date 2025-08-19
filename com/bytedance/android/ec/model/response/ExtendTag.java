package com.bytedance.android.ec.model.response;

import X.C15SQ;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ExtendTag {
    public static final C15SQ Companion = new Object() { // from class: X.15SQ
    };

    @SerializedName("counter")
    public Integer counter;

    @SerializedName("tag_code")
    public String tagCode;

    public final Integer getCounter() {
        return this.counter;
    }

    public final String getTagCode() {
        return this.tagCode;
    }

    public int hashCode() {
        int iHashCode;
        Integer num = this.counter;
        int iHashCode2 = 0;
        if (num != null) {
            iHashCode = num.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.tagCode;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setCounter(Integer num) {
        this.counter = num;
    }

    public final void setTagCode(String str) {
        this.tagCode = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ExtendTag) || this != obj) {
            return false;
        }
        ExtendTag extendTag = (ExtendTag) obj;
        if (!Intrinsics.areEqual(this.counter, extendTag.counter) || !Intrinsics.areEqual(this.tagCode, extendTag.tagCode)) {
            return false;
        }
        return true;
    }
}
