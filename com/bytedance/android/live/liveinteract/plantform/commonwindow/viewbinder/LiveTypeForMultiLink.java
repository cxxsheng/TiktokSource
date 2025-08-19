package com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LiveTypeForMultiLink {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTypeForMultiLink[] $VALUES;
    public static final LiveTypeForMultiLink Audio;
    public static final LiveTypeForMultiLink Video;

    public static EnumEntries<LiveTypeForMultiLink> getEntries() {
        return $ENTRIES;
    }

    public static LiveTypeForMultiLink[] values() {
        return (LiveTypeForMultiLink[]) $VALUES.clone();
    }

    static {
        LiveTypeForMultiLink liveTypeForMultiLink = new LiveTypeForMultiLink("Video", 0);
        Video = liveTypeForMultiLink;
        LiveTypeForMultiLink liveTypeForMultiLink2 = new LiveTypeForMultiLink("Audio", 1);
        Audio = liveTypeForMultiLink2;
        LiveTypeForMultiLink[] liveTypeForMultiLinkArr = {liveTypeForMultiLink, liveTypeForMultiLink2};
        $VALUES = liveTypeForMultiLinkArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTypeForMultiLinkArr);
    }

    public static LiveTypeForMultiLink valueOf(String str) {
        return (LiveTypeForMultiLink) Enum.valueOf(LiveTypeForMultiLink.class, str);
    }

    public LiveTypeForMultiLink(String str, int i) {
    }
}
