package X;

import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0zRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900250zRM {
    public final Context LIZ;
    public final Gson LIZIZ;
    public final List<DownloadTask> LIZJ;

    public final void LIZJ() {
        Iterator<DownloadTask> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            Downloader.getInstance(this.LIZ).cancel(it.next().getDownloadId());
        }
    }

    public final List<Integer> LIZIZ(String str) {
        boolean z;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileUtils fileUtils = FileUtils.LIZ;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        fileUtils.getClass();
        if (!FileUtils.LJFF(applicationLIZIZ, str)) {
            return null;
        }
        try {
            String strLJIIIIZZ = FileUtils.LJIIIIZZ(str);
            C432510Gqs tag = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfiniBeatFileManager:getBeatsTrackerData] content: ");
            sb.append(strLJIIIIZZ);
            StringBuilderCache.release(sb);
            int i = C1G59.LIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            boolean z3 = true;
            if (strLJIIIIZZ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1G59.LJI(tag, "[InfiniBeatFileManager:getBeatsTrackerData] failed: content null");
                return null;
            }
            String strOptString = new JSONObject(strLJIIIIZZ).optString("time", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InfiniBeatFileManager:getBeatsTrackerData] timeArray: ");
            sb2.append(strOptString);
            StringBuilderCache.release(sb2);
            if (strOptString != null && strOptString.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                C1G59.LJI(tag, "[InfiniBeatFileManager:getBeatsTrackerData] failed: timeArray null");
                return null;
            }
            List<Integer> list = (List) this.LIZIZ.fromJson(strOptString, new TypeToken<List<? extends Float>>() { // from class: X.0883
            }.getType());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[InfiniBeatFileManager:getBeatsTrackerData] resultInMS: ");
            sb3.append(list);
            StringBuilderCache.release(sb3);
            if (list != null && !list.isEmpty()) {
                z3 = false;
            }
            if (z3) {
                C1G59.LJI(tag, "[InfiniBeatFileManager:getBeatsTrackerData] failed: resultInS null");
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[InfiniBeatFileManager:getBeatsTrackerData] duration: ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb4.append(", resultInMS: ");
            sb4.append(list);
            StringBuilderCache.release(sb4);
            return list;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.mu.bea6.inf102", "gbea4tra7d", "java/lang/Exception", ProfileManager.VERSION);
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[InfiniBeatFileManager:getBeatsTrackerData] error: ");
            sb5.append(e.getMessage());
            C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb5));
            return null;
        }
    }

    public C1900250zRM(FragmentActivity context, Gson gson) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = context;
        this.LIZIZ = gson;
        this.LIZJ = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0zRN, com.ss.android.socialbase.downloader.depend.AbsDownloadListener] */
    public final Pair<Boolean, List<Integer>> LIZ(final AVMusic music, final InterfaceC1881730yxU interfaceC1881730yxU) {
        boolean z;
        Intrinsics.checkNotNullParameter(music, "music");
        final String strLIZ = RhythmMusicUtil.LIZ(music.extra);
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniBeatFileManager:getImageBeats] imageBeatUrl: ");
        sb.append(strLIZ);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1G59.LJI(tag, "[InfiniBeatFileManager:getImageBeats] failed: imageBeatUrl null");
            return new Pair<>(Boolean.FALSE, null);
        }
        final String strLIZJ = RhythmMusicUtil.LIZJ(strLIZ);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getImageBeatFilePath(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[InfiniBeatFileManager:getImageBeats] imageBeatPath: ");
        sb2.append(strLIZJ);
        StringBuilderCache.release(sb2);
        FileUtils fileUtils = FileUtils.LIZ;
        Context context = this.LIZ;
        fileUtils.getClass();
        if (!FileUtils.LJFF(context, strLIZJ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[BeatDownload] InfiniBeatFileManager:getImageBeats musicTitle: ");
            sb3.append(music.musicName);
            StringBuilderCache.release(sb3);
            Context context2 = this.LIZ;
            final ?? r2 = new AbsDownloadListener() { // from class: X.0zRN
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    super.onSuccessed(downloadInfo);
                    InterfaceC1881730yxU interfaceC1881730yxU2 = interfaceC1881730yxU;
                    if (interfaceC1881730yxU2 != null) {
                        C1900250zRM c1900250zRM = this;
                        String str = strLIZJ;
                        AVMusic aVMusic = music;
                        List<Integer> listLIZIZ = c1900250zRM.LIZIZ(str);
                        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                            interfaceC1881730yxU2.LIZ(aVMusic, listLIZIZ);
                        }
                    }
                }
            };
            if (context2 != null && strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ) && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                if (com.ss.android.ugc.tools.utils.FileUtils.LIZJ(strLIZJ)) {
                    r2.onSuccessed(new DownloadInfo((Cursor) null));
                } else {
                    File file = new File(strLIZJ);
                    DownloadTask downloadTaskWith = BaseDownloader.with(context2);
                    downloadTaskWith.url(strLIZ);
                    downloadTaskWith.retryCount(3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(file.getParent());
                    sb4.append(File.separator);
                    downloadTaskWith.savePath(StringBuilderCache.release(sb4));
                    downloadTaskWith.name(file.getName());
                    downloadTaskWith.monitorScene("infini_beat_file_resource_1");
                    downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0zRO
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) {
                            super.onStart(downloadInfo);
                            C432510Gqs tag2 = C432510Gqs.LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("[BeatDownload] InfiniBeatFileManager:downloadBeat onStart imageBeatUrl: ");
                            sb5.append(strLIZ);
                            sb5.append(", imageBeatPath: ");
                            sb5.append(strLIZJ);
                            StringBuilderCache.release(sb5);
                            int i2 = C1G59.LIZ;
                            Intrinsics.checkNotNullParameter(tag2, "tag");
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            super.onSuccessed(downloadInfo);
                            IDownloadListener iDownloadListener = r2;
                            if (iDownloadListener != null) {
                                iDownloadListener.onSuccessed(downloadInfo);
                            }
                            C432510Gqs tag2 = C432510Gqs.LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("[BeatDownload] InfiniBeatFileManager:downloadBeat onSucceed imageBeatUrl: ");
                            sb5.append(strLIZ);
                            sb5.append(", imageBeatPath: ");
                            sb5.append(strLIZJ);
                            StringBuilderCache.release(sb5);
                            int i2 = C1G59.LIZ;
                            Intrinsics.checkNotNullParameter(tag2, "tag");
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            super.onFailed(downloadInfo, baseException);
                            IDownloadListener iDownloadListener = r2;
                            String message = null;
                            if (iDownloadListener != null) {
                                iDownloadListener.onFailed(new DownloadInfo((Cursor) null), new BaseException());
                            }
                            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("[BeatDownload] InfiniBeatFileManager:downloadBeat onFailed imageBeatUrl: ");
                            sb5.append(strLIZ);
                            sb5.append(", imageBeatPath: ");
                            sb5.append(strLIZJ);
                            sb5.append(", e: ");
                            if (baseException != null) {
                                message = baseException.getMessage();
                            }
                            sb5.append(message);
                            C1G59.LJI(c432510Gqs, StringBuilderCache.release(sb5));
                        }
                    });
                    List<DownloadTask> list = this.LIZJ;
                    Intrinsics.checkNotNull(downloadTaskWith);
                    ((ArrayList) list).add(downloadTaskWith);
                    downloadTaskWith.download();
                }
            } else {
                r2.onFailed(new DownloadInfo((Cursor) null), new BaseException());
            }
            C1G59.LJI(tag, "[InfiniBeatFileManager:getImageBeats] failed: imageBeatPath not exist");
            return new Pair<>(Boolean.TRUE, null);
        }
        return new Pair<>(Boolean.TRUE, LIZIZ(strLIZJ));
    }
}
