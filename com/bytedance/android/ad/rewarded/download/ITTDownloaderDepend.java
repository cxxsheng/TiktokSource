package com.bytedance.android.ad.rewarded.download;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ITTDownloaderDepend {
    void action(Context context, String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController);

    void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel);

    JSONObject getDownloadModelInfo();

    boolean isDownloaded(Context context, String str);

    void unbind(Context context, String str, int i);
}
