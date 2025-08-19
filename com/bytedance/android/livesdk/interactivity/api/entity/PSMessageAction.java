package com.bytedance.android.livesdk.interactivity.api.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSMessageAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSMessageAction[] $VALUES;
    public static final PSMessageAction BASIC;
    public static final PSMessageAction BUSINESS;
    public static final PSMessageAction CHAT;
    public static final PSMessageAction SYSTEM;
    public static final PSMessageAction UNKNOW;
    public final int serverValue;

    public static EnumEntries<PSMessageAction> getEntries() {
        return $ENTRIES;
    }

    public final int getServerValue() {
        return this.serverValue;
    }

    public static PSMessageAction[] values() {
        return (PSMessageAction[]) $VALUES.clone();
    }

    static {
        PSMessageAction pSMessageAction = new PSMessageAction("CHAT", 0, 1);
        CHAT = pSMessageAction;
        PSMessageAction pSMessageAction2 = new PSMessageAction("BUSINESS", 1, 3);
        BUSINESS = pSMessageAction2;
        PSMessageAction pSMessageAction3 = new PSMessageAction("BASIC", 2, 2);
        BASIC = pSMessageAction3;
        PSMessageAction pSMessageAction4 = new PSMessageAction("SYSTEM", 3, 4);
        SYSTEM = pSMessageAction4;
        PSMessageAction pSMessageAction5 = new PSMessageAction("UNKNOW", 4, 0);
        UNKNOW = pSMessageAction5;
        PSMessageAction[] pSMessageActionArr = {pSMessageAction, pSMessageAction2, pSMessageAction3, pSMessageAction4, pSMessageAction5};
        $VALUES = pSMessageActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSMessageActionArr);
    }

    public static PSMessageAction valueOf(String str) {
        return (PSMessageAction) Enum.valueOf(PSMessageAction.class, str);
    }

    public PSMessageAction(String str, int i, int i2) {
        this.serverValue = i2;
    }
}
