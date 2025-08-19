package com.bytedance.android.livesdk.chatroom.ui.livesticker.utils;

import X.C1621630sBy;
import X.C262390A9y;
import android.graphics.Typeface;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.utils.LiveStickerTtfUtil;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class LiveStickerTtfUtil {
    public static final Lazy<String> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(382));
    public static final Map<Long, Typeface> LIZIZ = new ConcurrentHashMap();
    public static final NextLiveData<Integer> LIZJ;

    static {
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        LIZJ = nextLiveData;
    }

    @JvmStatic
    public static final boolean LIZ(Long l) {
        if (l != null) {
            l.longValue();
            return FileUtils.checkFileExists(LIZJ(l.longValue()));
        }
        return false;
    }

    public static String LIZJ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ.getValue());
        sb.append(j);
        sb.append(".ttf");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZIZ(C262390A9y c262390A9y) {
        if (c262390A9y != null) {
            final long j = c262390A9y.b;
            String str = c262390A9y.c;
            if (str == null || LIZ(Long.valueOf(j))) {
                return;
            }
            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
            downloadTaskWith.url(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(".temp");
            downloadTaskWith.name(StringBuilderCache.release(sb));
            downloadTaskWith.savePath(LIZ.getValue());
            downloadTaskWith.monitorScene("live_anchor_sticker_ttf");
            downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0oWW
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    int iIntValue;
                    super.onSuccessed(downloadInfo);
                    Lazy<String> lazy = LiveStickerTtfUtil.LIZ;
                    long j2 = j;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LiveStickerTtfUtil.LIZ.getValue());
                    sb2.append(j2);
                    sb2.append(".temp");
                    FileUtils.renameFile(StringBuilderCache.release(sb2), LiveStickerTtfUtil.LIZJ(j));
                    NextLiveData<Integer> nextLiveData = LiveStickerTtfUtil.LIZJ;
                    Integer value = nextLiveData.getValue();
                    if (value != null) {
                        iIntValue = value.intValue() + 1;
                    } else {
                        iIntValue = 0;
                    }
                    nextLiveData.postValue(Integer.valueOf(iIntValue));
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    int iIntValue;
                    super.onFailed(downloadInfo, baseException);
                    Lazy<String> lazy = LiveStickerTtfUtil.LIZ;
                    NextLiveData<Integer> nextLiveData = LiveStickerTtfUtil.LIZJ;
                    Integer value = nextLiveData.getValue();
                    if (value != null) {
                        iIntValue = value.intValue() + 1;
                    } else {
                        iIntValue = 0;
                    }
                    nextLiveData.postValue(Integer.valueOf(iIntValue));
                }
            });
            downloadTaskWith.download();
        }
    }
}
