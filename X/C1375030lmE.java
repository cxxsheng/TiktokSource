package X;

import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375030lmE {
    public static final RenamedLruCache<String, C0IID> LIZ = new RenamedLruCache<>(10);
    public static final Map<String, ReplaySubject<C0IID>> LIZIZ = Collections.synchronizedMap(new RenamedArrayMap());

    public static Observable LIZ(final Music music) {
        if (music != null && !TextUtils.isEmpty(music.getMid()) && !TextUtils.isEmpty(music.getLrcUrl())) {
            try {
                final String mid = music.getMid();
                if (mid == null) {
                    mid = "";
                }
                final int lrcType = music.getLrcType();
                Map<String, ReplaySubject<C0IID>> map = LIZIZ;
                ReplaySubject<C0IID> replaySubject = map.get(mid);
                if (replaySubject != null) {
                    return replaySubject;
                }
                ReplaySubject<C0IID> replaySubjectCreate = ReplaySubject.create();
                Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
                map.put(mid, replaySubjectCreate);
                Observable.create(new ObservableOnSubscribe() { // from class: X.0lnN
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(final ObservableEmitter<C0IID> it) {
                        String strRelease;
                        Intrinsics.checkNotNullParameter(it, "it");
                        String musicId = mid;
                        int i = lrcType;
                        String lrcUrl = music.getLrcUrl();
                        final int i2 = lrcType;
                        final Music music2 = music;
                        final String str = mid;
                        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0lmc
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo downloadInfo) {
                                C0IID c0iidLIZ;
                                super.onSuccessed(downloadInfo);
                                try {
                                    int i3 = i2;
                                    String targetFilePath = null;
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            if (i3 == 10) {
                                                C0IID c0iid = new C0IID(0);
                                                if (downloadInfo != null) {
                                                    targetFilePath = downloadInfo.getTargetFilePath();
                                                }
                                                c0iidLIZ = c0iid.LIZJ(targetFilePath);
                                            } else {
                                                C2194691AoC.LIZLLL(C2195091Aoq.LIZ(7, music2, "lyric fail (unknown lyric type)"));
                                                it.onError(new NoSuchElementException());
                                            }
                                        } else {
                                            C0IID c0iid2 = new C0IID(0);
                                            if (downloadInfo != null) {
                                                targetFilePath = downloadInfo.getTargetFilePath();
                                            }
                                            c0iidLIZ = c0iid2.LJ(targetFilePath);
                                        }
                                    } else {
                                        C0IID c0iid3 = new C0IID(0);
                                        if (downloadInfo != null) {
                                            targetFilePath = downloadInfo.getTargetFilePath();
                                        }
                                        c0iidLIZ = c0iid3.LIZ(targetFilePath);
                                    }
                                    if (c0iidLIZ != null) {
                                        RenamedLruCache<String, C0IID> renamedLruCache = C1375030lmE.LIZ;
                                        String str2 = str;
                                        C1375030lmE.LIZIZ(c0iidLIZ, music2);
                                        renamedLruCache.put(str2, c0iidLIZ);
                                        it.onNext(c0iidLIZ);
                                        it.onComplete();
                                        C2194691AoC.LIZLLL(C2195091Aoq.LIZ(0, music2, "lyric success"));
                                        return;
                                    }
                                    it.onError(new NoSuchElementException());
                                } catch (FileNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla12.lyr.LyricInfoManager$getLyricInfoFromServer$1$1", "osuc3", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    C2194691AoC.LIZLLL(C2195091Aoq.LIZ(4, music2, "lyric file not fund"));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    it.onError(new FileNotFoundException());
                                } catch (IOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla12.lyr.LyricInfoManager$getLyricInfoFromServer$1$1", "osuc3", "java/io/IOException", ProfileManager.VERSION);
                                    C2194691AoC.LIZLLL(C2195091Aoq.LIZ(5, music2, "lyric file not fund (fileReader construction IO exception)"));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    it.onError(new IOException());
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.lyr.LyricInfoManager$getLyricInfoFromServer$1$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                                    C2194691AoC.LIZLLL(C2195091Aoq.LIZ(6, music2, "lyric unknown exception"));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    it.onError(th);
                                }
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                String str2;
                                super.onFailed(downloadInfo, baseException);
                                Music music3 = music2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("lyric fail ");
                                if (downloadInfo == null && baseException == null) {
                                    str2 = "Lyrics url is empty";
                                } else {
                                    str2 = "downloading failure";
                                }
                                sb.append(str2);
                                C2194691AoC.LIZLLL(C2195091Aoq.LIZ(7, music3, StringBuilderCache.release(sb)));
                                it.onError(new NoSuchElementException());
                            }
                        };
                        Intrinsics.checkNotNullParameter(musicId, "musicId");
                        if (TextUtils.isEmpty(musicId) || TextUtils.isEmpty(lrcUrl)) {
                            absDownloadListener.onFailed(null, null);
                        }
                        RenamedLruCache<String, C0IID> renamedLruCache = C1375030lmE.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()));
                        sb.append(File.separator);
                        sb.append("lyric");
                        String strRelease2 = StringBuilderCache.release(sb);
                        FileUtils.LIZJ(strRelease2, false);
                        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(lrcUrl);
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 10) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(musicId);
                                    sb2.append(".txt");
                                    strRelease = StringBuilderCache.release(sb2);
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(musicId);
                                    sb3.append(".json");
                                    strRelease = StringBuilderCache.release(sb3);
                                }
                            } else {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(musicId);
                                sb4.append(".krc");
                                strRelease = StringBuilderCache.release(sb4);
                            }
                        } else {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(musicId);
                            sb5.append(".irc");
                            strRelease = StringBuilderCache.release(sb5);
                        }
                        absDownloadTaskWith.name(strRelease);
                        absDownloadTaskWith.savePath(strRelease2);
                        absDownloadTaskWith.monitorScene("lyric_resource_music_1");
                        absDownloadTaskWith.subThreadListener(absDownloadListener);
                        absDownloadTaskWith.download();
                    }
                }).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0lmF
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        C1375030lmE.LIZIZ.remove(mid);
                    }
                }).subscribe(replaySubjectCreate);
                return replaySubjectCreate;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla12.lyr.lyr10", "glyrifser1", "java/lang/Throwable", ProfileManager.VERSION);
                C2194691AoC.LIZLLL(C2195091Aoq.LIZ(6, music, "lyric unknown exception"));
                Observable observableJust = Observable.just(new C0IID(0));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        }
        Observable observableJust2 = Observable.just(new C0IID(0));
        Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
        return observableJust2;
    }

    public static C0IID LIZIZ(C0IID c0iid, Music music) {
        long previewStartTime;
        if (music == null) {
            return c0iid;
        }
        if (C0G0D.LJ(music.previewEndTime) > 0.0d) {
            previewStartTime = (long) (C0G0D.LJ(music.previewEndTime) * 1000);
        } else {
            previewStartTime = (long) ((music.getPreviewStartTime() + music.getDuration()) * 1000);
        }
        ArrayList<C1362550lS6> arrayList = c0iid.LIZLLL;
        ArrayList<C1362550lS6> arrayList2 = new ArrayList<>();
        Iterator<C1362550lS6> it = arrayList.iterator();
        while (it.hasNext()) {
            C1362550lS6 next = it.next();
            C1362550lS6 c1362550lS6 = next;
            if (!TextUtils.isEmpty(c1362550lS6.LIZ)) {
                long j = c1362550lS6.LIZIZ;
                if (j >= 0 && j <= previewStartTime) {
                    arrayList2.add(next);
                }
            }
        }
        c0iid.LIZLLL = arrayList2;
        long previewStartTime2 = (long) (music.getPreviewStartTime() * 1000);
        ArrayList<C1362550lS6> arrayList3 = c0iid.LIZLLL;
        int size = arrayList3.size();
        Iterator<C1362550lS6> it2 = arrayList3.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C1362550lS6 next2 = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1362550lS6 c1362550lS62 = next2;
            c1362550lS62.LIZIZ -= previewStartTime2;
            if (i >= size - 1) {
                c1362550lS62.LIZJ = Long.MAX_VALUE;
            } else {
                c1362550lS62.LIZJ = arrayList3.get(i2).LIZIZ - previewStartTime2;
            }
            i = i2;
        }
        ArrayList<C1362550lS6> arrayList4 = new ArrayList<>();
        Iterator<C1362550lS6> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C1362550lS6 next3 = it3.next();
            if (next3.LIZJ > 0) {
                arrayList4.add(next3);
            }
        }
        c0iid.LIZLLL = arrayList4;
        return c0iid;
    }
}
