package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PkLinkRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PkLinkRole[] $VALUES;
    public static final PkLinkRole ANCHOR;
    public static final PkLinkRole AUDIENCE;
    public static final PkLinkRole GUEST;
    public final String role;

    public static EnumEntries<PkLinkRole> getEntries() {
        return $ENTRIES;
    }

    public final String getRole() {
        return this.role;
    }

    public static PkLinkRole[] values() {
        return (PkLinkRole[]) $VALUES.clone();
    }

    static {
        PkLinkRole pkLinkRole = new PkLinkRole("ANCHOR", 0, "anchor");
        ANCHOR = pkLinkRole;
        PkLinkRole pkLinkRole2 = new PkLinkRole("GUEST", 1, "guest");
        GUEST = pkLinkRole2;
        PkLinkRole pkLinkRole3 = new PkLinkRole("AUDIENCE", 2, "audience");
        AUDIENCE = pkLinkRole3;
        PkLinkRole[] pkLinkRoleArr = {pkLinkRole, pkLinkRole2, pkLinkRole3};
        $VALUES = pkLinkRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pkLinkRoleArr);
    }

    public static PkLinkRole valueOf(String str) {
        return (PkLinkRole) Enum.valueOf(PkLinkRole.class, str);
    }

    public PkLinkRole(String str, int i, String str2) {
        this.role = str2;
    }
}
