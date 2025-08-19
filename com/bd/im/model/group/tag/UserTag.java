package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserTag implements Serializable {

    @SerializedName("tag_key")
    public final String tagKey;

    @SerializedName("users")
    public final Map<String, UserTagLevel> users;

    public final UserTag copy(String str, Map<String, UserTagLevel> map) {
        return new UserTag(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserTag)) {
            return false;
        }
        UserTag userTag = (UserTag) obj;
        return Intrinsics.areEqual(this.tagKey, userTag.tagKey) && Intrinsics.areEqual(this.users, userTag.users);
    }

    public int hashCode() {
        String str = this.tagKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, UserTagLevel> map = this.users;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserTag(tagKey=");
        sb.append(this.tagKey);
        sb.append(", users=");
        sb.append(this.users);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTagKey() {
        return this.tagKey;
    }

    public final Map<String, UserTagLevel> getUsers() {
        return this.users;
    }

    public UserTag() {
        this(null, null);
    }

    public UserTag(String str, Map<String, UserTagLevel> map) {
        this.tagKey = str;
        this.users = map;
    }
}
