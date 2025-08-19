package cn.ever.cloud.android.services.download;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadTaskItem {
    public final long groupId;
    public final String groupKey;
    public final long id;
    public final DownloadMedia media;

    public final long getGroupId() {
        return this.groupId;
    }

    public final String getGroupKey() {
        return this.groupKey;
    }

    public final long getId() {
        return this.id;
    }

    public final DownloadMedia getMedia() {
        return this.media;
    }

    public DownloadTaskItem(long j, DownloadMedia media, long j2, String groupKey) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(groupKey, "groupKey");
        this.id = j;
        this.media = media;
        this.groupId = j2;
        this.groupKey = groupKey;
    }
}
