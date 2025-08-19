package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CombinationJumpStruct implements Serializable {

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final CombinationJumpStruct copy(String str, String str2) {
        return new CombinationJumpStruct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinationJumpStruct)) {
            return false;
        }
        CombinationJumpStruct combinationJumpStruct = (CombinationJumpStruct) obj;
        return Intrinsics.areEqual(this.text, combinationJumpStruct.text) && Intrinsics.areEqual(this.url, combinationJumpStruct.url);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationJumpStruct(text=");
        sb.append(this.text);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public CombinationJumpStruct() {
        this(null, null);
    }

    public CombinationJumpStruct(String str, String str2) {
        this.text = str;
        this.url = str2;
    }
}
