package com.aweme.im.platform.host.business.friends.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AddMateActionTypeStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddMateActionTypeStub[] $VALUES;
    public static final AddMateActionTypeStub ADD;
    public static final AddMateActionTypeStub DEFAULT;
    public static final AddMateActionTypeStub PASS;
    public final int value;

    public static EnumEntries<AddMateActionTypeStub> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AddMateActionTypeStub[] values() {
        return (AddMateActionTypeStub[]) $VALUES.clone();
    }

    static {
        AddMateActionTypeStub addMateActionTypeStub = new AddMateActionTypeStub("DEFAULT", 0, 0);
        DEFAULT = addMateActionTypeStub;
        AddMateActionTypeStub addMateActionTypeStub2 = new AddMateActionTypeStub("ADD", 1, 1);
        ADD = addMateActionTypeStub2;
        AddMateActionTypeStub addMateActionTypeStub3 = new AddMateActionTypeStub("PASS", 2, 2);
        PASS = addMateActionTypeStub3;
        AddMateActionTypeStub[] addMateActionTypeStubArr = {addMateActionTypeStub, addMateActionTypeStub2, addMateActionTypeStub3};
        $VALUES = addMateActionTypeStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addMateActionTypeStubArr);
    }

    public static AddMateActionTypeStub valueOf(String str) {
        return (AddMateActionTypeStub) Enum.valueOf(AddMateActionTypeStub.class, str);
    }

    public AddMateActionTypeStub(String str, int i, int i2) {
        this.value = i2;
    }
}
