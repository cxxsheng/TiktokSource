package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class AudiencePanelItemSymbol {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudiencePanelItemSymbol[] $VALUES;
    public static final AudiencePanelItemSymbol AT;
    public static final AudiencePanelItemSymbol COPY;
    public static final AudiencePanelItemSymbol DISLIKE;
    public static final AudiencePanelItemSymbol LIKE;
    public static final AudiencePanelItemSymbol MORE;
    public static final AudiencePanelItemSymbol PROFILE;
    public static final AudiencePanelItemSymbol REPORT;
    public static final AudiencePanelItemSymbol SECRET_CHAT;
    public boolean canShow = true;
    public final long id;
    public List<String> insideName;
    public List<String> outsideName;
    public long priority;
    public boolean showOutside;

    public static EnumEntries<AudiencePanelItemSymbol> getEntries() {
        return $ENTRIES;
    }

    public final boolean getCanShow() {
        return this.canShow;
    }

    public final long getId() {
        return this.id;
    }

    public final List<String> getInsideName() {
        return this.insideName;
    }

    public final List<String> getOutsideName() {
        return this.outsideName;
    }

    public final long getPriority() {
        return this.priority;
    }

    public final boolean getShowOutside() {
        return this.showOutside;
    }

    public static AudiencePanelItemSymbol[] values() {
        return (AudiencePanelItemSymbol[]) $VALUES.clone();
    }

    static {
        AudiencePanelItemSymbol audiencePanelItemSymbol = new AudiencePanelItemSymbol("PROFILE", 0, 1L, 1000L, true, CollectionsKt__CollectionsKt.mutableListOf("资料卡"), CollectionsKt__CollectionsKt.mutableListOf("资料卡"));
        PROFILE = audiencePanelItemSymbol;
        AudiencePanelItemSymbol audiencePanelItemSymbol2 = new AudiencePanelItemSymbol("LIKE", 1, 2L, 900L, true, CollectionsKt__CollectionsKt.mutableListOf("点赞"), CollectionsKt__CollectionsKt.mutableListOf("点赞"));
        LIKE = audiencePanelItemSymbol2;
        AudiencePanelItemSymbol audiencePanelItemSymbol3 = new AudiencePanelItemSymbol("DISLIKE", 2, 3L, 800L, true, CollectionsKt__CollectionsKt.mutableListOf("不喜欢"), CollectionsKt__CollectionsKt.mutableListOf("不喜欢"));
        DISLIKE = audiencePanelItemSymbol3;
        AudiencePanelItemSymbol audiencePanelItemSymbol4 = new AudiencePanelItemSymbol("AT", 3, 4L, 700L, true, CollectionsKt__CollectionsKt.mutableListOf("@TA", "回复"), CollectionsKt__CollectionsKt.mutableListOf("@TA", "回复"));
        AT = audiencePanelItemSymbol4;
        AudiencePanelItemSymbol audiencePanelItemSymbol5 = new AudiencePanelItemSymbol("COPY", 4, 5L, 600L, false, CollectionsKt__CollectionsKt.mutableListOf("复制"), CollectionsKt__CollectionsKt.mutableListOf("复制该评论"));
        COPY = audiencePanelItemSymbol5;
        AudiencePanelItemSymbol audiencePanelItemSymbol6 = new AudiencePanelItemSymbol("MORE", 5, 99L, 500L, true, CollectionsKt__CollectionsKt.mutableListOf("更多"), CollectionsKt__CollectionsKt.mutableListOf("更多"));
        MORE = audiencePanelItemSymbol6;
        AudiencePanelItemSymbol audiencePanelItemSymbol7 = new AudiencePanelItemSymbol("REPORT", 6, 6L, 400L, false, CollectionsKt__CollectionsKt.mutableListOf("举报"), CollectionsKt__CollectionsKt.mutableListOf("举报"));
        REPORT = audiencePanelItemSymbol7;
        AudiencePanelItemSymbol audiencePanelItemSymbol8 = new AudiencePanelItemSymbol("SECRET_CHAT", 7, 7L, 750L, true, CollectionsKt__CollectionsKt.mutableListOf("对TA说", "回复"), CollectionsKt__CollectionsKt.mutableListOf("对TA说", "回复"));
        SECRET_CHAT = audiencePanelItemSymbol8;
        AudiencePanelItemSymbol[] audiencePanelItemSymbolArr = {audiencePanelItemSymbol, audiencePanelItemSymbol2, audiencePanelItemSymbol3, audiencePanelItemSymbol4, audiencePanelItemSymbol5, audiencePanelItemSymbol6, audiencePanelItemSymbol7, audiencePanelItemSymbol8};
        $VALUES = audiencePanelItemSymbolArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audiencePanelItemSymbolArr);
    }

    public final void setCanShow(boolean z) {
        this.canShow = z;
    }

    public final void setPriority(long j) {
        this.priority = j;
    }

    public final void setShowOutside(boolean z) {
        this.showOutside = z;
    }

    public final void setInsideName(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.insideName = list;
    }

    public final void setOutsideName(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.outsideName = list;
    }

    public static AudiencePanelItemSymbol valueOf(String str) {
        return (AudiencePanelItemSymbol) Enum.valueOf(AudiencePanelItemSymbol.class, str);
    }

    public AudiencePanelItemSymbol(String str, int i, long j, long j2, boolean z, List list, List list2) {
        this.id = j;
        this.priority = j2;
        this.showOutside = z;
        this.outsideName = list;
        this.insideName = list2;
    }
}
