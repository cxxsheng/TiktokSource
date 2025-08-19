package cn.ever.cloud.android.services.download;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DownloadCompleteExtra {
    public final String path;

    public final String getPath() {
        return this.path;
    }

    public DownloadCompleteExtra(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
    }
}
