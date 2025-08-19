package com.bytedance.android.gamecp.host_api.cloudgame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class IXPlayApiForLive$XplayConstants$NetworkQuality {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IXPlayApiForLive$XplayConstants$NetworkQuality[] $VALUES;
    public static final IXPlayApiForLive$XplayConstants$NetworkQuality BAD;
    public static final IXPlayApiForLive$XplayConstants$NetworkQuality GOOD;
    public static final IXPlayApiForLive$XplayConstants$NetworkQuality GREAT;
    public static final IXPlayApiForLive$XplayConstants$NetworkQuality MEDIUM;
    public static final IXPlayApiForLive$XplayConstants$NetworkQuality TERRIBLE;
    public final String desc;

    public static EnumEntries<IXPlayApiForLive$XplayConstants$NetworkQuality> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static IXPlayApiForLive$XplayConstants$NetworkQuality[] values() {
        return (IXPlayApiForLive$XplayConstants$NetworkQuality[]) $VALUES.clone();
    }

    static {
        IXPlayApiForLive$XplayConstants$NetworkQuality iXPlayApiForLive$XplayConstants$NetworkQuality = new IXPlayApiForLive$XplayConstants$NetworkQuality("GREAT", 0, "网络极佳");
        GREAT = iXPlayApiForLive$XplayConstants$NetworkQuality;
        IXPlayApiForLive$XplayConstants$NetworkQuality iXPlayApiForLive$XplayConstants$NetworkQuality2 = new IXPlayApiForLive$XplayConstants$NetworkQuality("GOOD", 1, "网络良好");
        GOOD = iXPlayApiForLive$XplayConstants$NetworkQuality2;
        IXPlayApiForLive$XplayConstants$NetworkQuality iXPlayApiForLive$XplayConstants$NetworkQuality3 = new IXPlayApiForLive$XplayConstants$NetworkQuality("MEDIUM", 2, "网络一般");
        MEDIUM = iXPlayApiForLive$XplayConstants$NetworkQuality3;
        IXPlayApiForLive$XplayConstants$NetworkQuality iXPlayApiForLive$XplayConstants$NetworkQuality4 = new IXPlayApiForLive$XplayConstants$NetworkQuality("BAD", 3, "网络差");
        BAD = iXPlayApiForLive$XplayConstants$NetworkQuality4;
        IXPlayApiForLive$XplayConstants$NetworkQuality iXPlayApiForLive$XplayConstants$NetworkQuality5 = new IXPlayApiForLive$XplayConstants$NetworkQuality("TERRIBLE", 4, "网络极差");
        TERRIBLE = iXPlayApiForLive$XplayConstants$NetworkQuality5;
        IXPlayApiForLive$XplayConstants$NetworkQuality[] iXPlayApiForLive$XplayConstants$NetworkQualityArr = {iXPlayApiForLive$XplayConstants$NetworkQuality, iXPlayApiForLive$XplayConstants$NetworkQuality2, iXPlayApiForLive$XplayConstants$NetworkQuality3, iXPlayApiForLive$XplayConstants$NetworkQuality4, iXPlayApiForLive$XplayConstants$NetworkQuality5};
        $VALUES = iXPlayApiForLive$XplayConstants$NetworkQualityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iXPlayApiForLive$XplayConstants$NetworkQualityArr);
    }

    public static IXPlayApiForLive$XplayConstants$NetworkQuality valueOf(String str) {
        return (IXPlayApiForLive$XplayConstants$NetworkQuality) Enum.valueOf(IXPlayApiForLive$XplayConstants$NetworkQuality.class, str);
    }

    public IXPlayApiForLive$XplayConstants$NetworkQuality(String str, int i, String str2) {
        this.desc = str2;
    }
}
