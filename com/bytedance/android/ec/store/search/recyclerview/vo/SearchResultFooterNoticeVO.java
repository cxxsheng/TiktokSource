package com.bytedance.android.ec.store.search.recyclerview.vo;

import X.AbstractC10715040w;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes7.dex */
public final class SearchResultFooterNoticeVO extends AbstractC10715040w {
    public final FooterStatus LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FooterStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FooterStatus[] $VALUES;
        public static final FooterStatus LOADING;
        public static final FooterStatus NO_MORE;
        public final String description;

        public static EnumEntries<FooterStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getDescription() {
            return this.description;
        }

        public static FooterStatus[] values() {
            return (FooterStatus[]) $VALUES.clone();
        }

        static {
            FooterStatus footerStatus = new FooterStatus("LOADING", 0, "loading");
            LOADING = footerStatus;
            FooterStatus footerStatus2 = new FooterStatus("NO_MORE", 1, "no more products");
            NO_MORE = footerStatus2;
            FooterStatus[] footerStatusArr = {footerStatus, footerStatus2};
            $VALUES = footerStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(footerStatusArr);
        }

        public static FooterStatus valueOf(String str) {
            return (FooterStatus) Enum.valueOf(FooterStatus.class, str);
        }

        public FooterStatus(String str, int i, String str2) {
            this.description = str2;
        }
    }

    public SearchResultFooterNoticeVO() {
        super(SearchResultItemType.FOOTER_VIEW);
        this.LIZIZ = FooterStatus.NO_MORE;
    }
}
