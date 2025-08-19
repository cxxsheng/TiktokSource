package com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenAreaPageChangeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenAreaPageChangeSource[] $VALUES;
    public static final PublicScreenAreaPageChangeSource ChannelCreate;
    public static final PublicScreenAreaPageChangeSource ChannelJoin;
    public static final PublicScreenAreaPageChangeSource ChannelQuit;
    public static final PublicScreenAreaPageChangeSource ChannelReplyJoin;
    public static final PublicScreenAreaPageChangeSource Init;
    public static final PublicScreenAreaPageChangeSource ManageDialog;
    public static final PublicScreenAreaPageChangeSource Manual;
    public static final PublicScreenAreaPageChangeSource PageInvalid;
    public static final PublicScreenAreaPageChangeSource PublicScreenComment;
    public static final PublicScreenAreaPageChangeSource SecretChat;
    public static final PublicScreenAreaPageChangeSource TabClick;

    public static EnumEntries<PublicScreenAreaPageChangeSource> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenAreaPageChangeSource[] values() {
        return (PublicScreenAreaPageChangeSource[]) $VALUES.clone();
    }

    static {
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource = new PublicScreenAreaPageChangeSource("Init", 0);
        Init = publicScreenAreaPageChangeSource;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource2 = new PublicScreenAreaPageChangeSource("Manual", 1);
        Manual = publicScreenAreaPageChangeSource2;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource3 = new PublicScreenAreaPageChangeSource("PublicScreenComment", 2);
        PublicScreenComment = publicScreenAreaPageChangeSource3;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource4 = new PublicScreenAreaPageChangeSource("ChannelCreate", 3);
        ChannelCreate = publicScreenAreaPageChangeSource4;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource5 = new PublicScreenAreaPageChangeSource("ChannelJoin", 4);
        ChannelJoin = publicScreenAreaPageChangeSource5;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource6 = new PublicScreenAreaPageChangeSource("ChannelReplyJoin", 5);
        ChannelReplyJoin = publicScreenAreaPageChangeSource6;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource7 = new PublicScreenAreaPageChangeSource("ChannelQuit", 6);
        ChannelQuit = publicScreenAreaPageChangeSource7;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource8 = new PublicScreenAreaPageChangeSource("ManageDialog", 7);
        ManageDialog = publicScreenAreaPageChangeSource8;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource9 = new PublicScreenAreaPageChangeSource("SecretChat", 8);
        SecretChat = publicScreenAreaPageChangeSource9;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource10 = new PublicScreenAreaPageChangeSource("TabClick", 9);
        TabClick = publicScreenAreaPageChangeSource10;
        PublicScreenAreaPageChangeSource publicScreenAreaPageChangeSource11 = new PublicScreenAreaPageChangeSource("PageInvalid", 10);
        PageInvalid = publicScreenAreaPageChangeSource11;
        PublicScreenAreaPageChangeSource[] publicScreenAreaPageChangeSourceArr = {publicScreenAreaPageChangeSource, publicScreenAreaPageChangeSource2, publicScreenAreaPageChangeSource3, publicScreenAreaPageChangeSource4, publicScreenAreaPageChangeSource5, publicScreenAreaPageChangeSource6, publicScreenAreaPageChangeSource7, publicScreenAreaPageChangeSource8, publicScreenAreaPageChangeSource9, publicScreenAreaPageChangeSource10, publicScreenAreaPageChangeSource11};
        $VALUES = publicScreenAreaPageChangeSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenAreaPageChangeSourceArr);
    }

    public static PublicScreenAreaPageChangeSource valueOf(String str) {
        return (PublicScreenAreaPageChangeSource) Enum.valueOf(PublicScreenAreaPageChangeSource.class, str);
    }

    public PublicScreenAreaPageChangeSource(String str, int i) {
    }
}
