package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommentExtraInfo {

    @SerializedName("now")
    public final String LIZ;

    @SerializedName("logid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentExtraInfo)) {
            return false;
        }
        CommentExtraInfo commentExtraInfo = (CommentExtraInfo) obj;
        return Intrinsics.areEqual(this.LIZ, commentExtraInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, commentExtraInfo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentExtraInfo(now=");
        sb.append(this.LIZ);
        sb.append(", logid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLogid() {
        return this.LIZIZ;
    }

    public CommentExtraInfo() {
        this(null, null);
    }

    public CommentExtraInfo(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
