package com.aweme.im.platform.host.business.download.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class DownloadSceneStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadSceneStub[] $VALUES;
    public static final DownloadSceneStub APK;
    public static final DownloadSceneStub DEFAULT;
    public static final DownloadSceneStub IMAGE;
    public static final DownloadSceneStub PDF;
    public static final DownloadSceneStub VIDEO;
    public static final DownloadSceneStub ZIP;

    public static EnumEntries<DownloadSceneStub> getEntries() {
        return $ENTRIES;
    }

    public static DownloadSceneStub[] values() {
        return (DownloadSceneStub[]) $VALUES.clone();
    }

    static {
        DownloadSceneStub downloadSceneStub = new DownloadSceneStub("IMAGE", 0);
        IMAGE = downloadSceneStub;
        DownloadSceneStub downloadSceneStub2 = new DownloadSceneStub("VIDEO", 1);
        VIDEO = downloadSceneStub2;
        DownloadSceneStub downloadSceneStub3 = new DownloadSceneStub("ZIP", 2);
        ZIP = downloadSceneStub3;
        DownloadSceneStub downloadSceneStub4 = new DownloadSceneStub("PDF", 3);
        PDF = downloadSceneStub4;
        DownloadSceneStub downloadSceneStub5 = new DownloadSceneStub("APK", 4);
        APK = downloadSceneStub5;
        DownloadSceneStub downloadSceneStub6 = new DownloadSceneStub("DEFAULT", 5);
        DEFAULT = downloadSceneStub6;
        DownloadSceneStub[] downloadSceneStubArr = {downloadSceneStub, downloadSceneStub2, downloadSceneStub3, downloadSceneStub4, downloadSceneStub5, downloadSceneStub6};
        $VALUES = downloadSceneStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadSceneStubArr);
    }

    public static DownloadSceneStub valueOf(String str) {
        return (DownloadSceneStub) Enum.valueOf(DownloadSceneStub.class, str);
    }

    public DownloadSceneStub(String str, int i) {
    }
}
