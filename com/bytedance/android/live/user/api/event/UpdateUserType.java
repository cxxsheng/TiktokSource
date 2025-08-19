package com.bytedance.android.live.user.api.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class UpdateUserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateUserType[] $VALUES;
    public static final UpdateUserType HOST;
    public static final UpdateUserType IN_ROOM;
    public final String type;

    public static EnumEntries<UpdateUserType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static UpdateUserType[] values() {
        return (UpdateUserType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateUserType(type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        UpdateUserType updateUserType = new UpdateUserType("IN_ROOM", 0, "in_room");
        IN_ROOM = updateUserType;
        UpdateUserType updateUserType2 = new UpdateUserType("HOST", 1, "host");
        HOST = updateUserType2;
        UpdateUserType[] updateUserTypeArr = {updateUserType, updateUserType2};
        $VALUES = updateUserTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateUserTypeArr);
    }

    public static UpdateUserType valueOf(String str) {
        return (UpdateUserType) Enum.valueOf(UpdateUserType.class, str);
    }

    public UpdateUserType(String str, int i, String str2) {
        this.type = str2;
    }
}
