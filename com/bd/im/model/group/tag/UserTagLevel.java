package com.bd.im.model.group.tag;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UserTagLevel implements Serializable {

    @SerializedName("level_key")
    public List<String> levelKeys;

    public final UserTagLevel copy(List<String> list) {
        return new UserTagLevel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserTagLevel) && Intrinsics.areEqual(this.levelKeys, ((UserTagLevel) obj).levelKeys);
    }

    public int hashCode() {
        List<String> list = this.levelKeys;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserTagLevel(levelKeys=");
        sb.append(this.levelKeys);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getLevelKeys() {
        return this.levelKeys;
    }

    public UserTagLevel() {
        this(null);
    }

    public final void setLevelKeys(List<String> list) {
        this.levelKeys = list;
    }

    public UserTagLevel(List<String> list) {
        this.levelKeys = list;
    }
}
