package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ad1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271040Ad1 {
    public final C648690PPs LIZ;
    public final C648690PPs LIZIZ;
    public final C648690PPs LIZJ;
    public final C648690PPs LIZLLL;
    public final C648690PPs LJ;
    public final CopyOnWriteArrayList<InterfaceC271070Ad4> LJFF;

    public final void LIZLLL() {
        C271060Ad3.LIZ("MusicPanelDownloader#pauseAll");
        this.LIZ.LIZLLL();
        this.LIZIZ.LIZLLL();
        this.LIZJ.LIZLLL();
        this.LIZLLL.LIZLLL();
        this.LJ.LIZLLL();
    }

    public final boolean LIZ() {
        if ((!this.LIZ.LIZIZ) && (!this.LIZIZ.LIZIZ) && (!this.LIZJ.LIZIZ) && (!this.LIZLLL.LIZIZ) && (!this.LJ.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        C271060Ad3.LIZ("MusicPanelDownloader#resetAll");
        this.LIZ.LJ();
        this.LIZIZ.LJ();
        this.LIZJ.LJ();
        this.LIZLLL.LJ();
        this.LJ.LJ();
        this.LJFF.clear();
    }

    public final Pair<Boolean, MusicPanel> LJI() {
        boolean z;
        Object obj;
        Object next;
        String str;
        android.util.Pair pair;
        C271060Ad3.LIZ("MusicPanelDownloader#resumeAll");
        List<C648690PPs> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C648690PPs[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ});
        ArrayList arrayList = new ArrayList();
        for (C648690PPs c648690PPs : listListOf) {
            c648690PPs.getClass();
            if (((Boolean) KtvSettingHelper.LJFF.getValue()).booleanValue() && c648690PPs.LIZLLL != null && Downloader.getInstance(C1621630sBy.LJI()).isDownloading(c648690PPs.LIZLLL.getDownloadId())) {
                pair = new android.util.Pair(Boolean.TRUE, c648690PPs.LIZJ);
            } else if (c648690PPs.LIZLLL == null) {
                ALogger.e("KtvMusicDownloader", "resume failed: task is null");
                pair = new android.util.Pair(Boolean.FALSE, c648690PPs.LIZJ);
            } else {
                Downloader downloader = Downloader.getInstance(C1621630sBy.LJI());
                if (c648690PPs.LIZIZ) {
                    if (c648690PPs.LJ) {
                        if (downloader.canResume(c648690PPs.LIZLLL.getDownloadId())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resume: downloadId= ");
                            sb.append(c648690PPs.LIZLLL.getDownloadId());
                            ALogger.i("KtvMusicDownloader", StringBuilderCache.release(sb));
                            downloader.resume(c648690PPs.LIZLLL.getDownloadId());
                            c648690PPs.LJ = false;
                            pair = new android.util.Pair(Boolean.TRUE, c648690PPs.LIZJ);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("resume failed: downloadId=");
                            sb2.append(c648690PPs.LIZLLL.getDownloadId());
                            sb2.append("cannot be resumed");
                            ALogger.w("KtvMusicDownloader", StringBuilderCache.release(sb2));
                            c648690PPs.LJ();
                            pair = new android.util.Pair(Boolean.FALSE, c648690PPs.LIZJ);
                        }
                    } else {
                        str = "not paused";
                    }
                } else {
                    str = "not downloading";
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("resume failed: ");
                sb3.append(str);
                ALogger.w("KtvMusicDownloader", StringBuilderCache.release(sb3));
                c648690PPs.LJ();
                pair = new android.util.Pair(Boolean.FALSE, c648690PPs.LIZJ);
            }
            arrayList.add(pair);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object first = ((android.util.Pair) it.next()).first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                if (!((Boolean) first).booleanValue()) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            obj = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (((android.util.Pair) next).second != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        android.util.Pair pair2 = (android.util.Pair) next;
        if (pair2 != null) {
            obj = pair2.second;
        }
        return new Pair<>(Boolean.valueOf(z), obj);
    }

    public final void LJ(InterfaceC271070Ad4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LJFF.contains(callback)) {
            return;
        }
        this.LJFF.add(callback);
    }

    public final boolean LIZIZ(long j) {
        if (!this.LIZ.LIZIZ(j) && !this.LIZIZ.LIZIZ(j) && !this.LIZJ.LIZIZ(j) && !this.LIZLLL.LIZIZ(j) && !this.LJ.LIZIZ(j)) {
            return false;
        }
        return true;
    }

    public final Boolean LIZJ(MusicPanel panel) {
        boolean z;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (!this.LIZ.LIZJ(panel).booleanValue() && !this.LIZIZ.LIZJ(panel).booleanValue() && !this.LIZJ.LIZJ(panel).booleanValue() && !this.LIZLLL.LIZJ(panel).booleanValue() && !this.LJ.LIZJ(panel).booleanValue()) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public C271040Ad1(C648690PPs lrcDownloader, C648690PPs fullTrackDownloader, C648690PPs accompanimentTrackDownloader, C648690PPs midiDownloader, C648690PPs videoDownloader) {
        Intrinsics.checkNotNullParameter(lrcDownloader, "lrcDownloader");
        Intrinsics.checkNotNullParameter(fullTrackDownloader, "fullTrackDownloader");
        Intrinsics.checkNotNullParameter(accompanimentTrackDownloader, "accompanimentTrackDownloader");
        Intrinsics.checkNotNullParameter(midiDownloader, "midiDownloader");
        Intrinsics.checkNotNullParameter(videoDownloader, "videoDownloader");
        this.LIZ = lrcDownloader;
        this.LIZIZ = fullTrackDownloader;
        this.LIZJ = accompanimentTrackDownloader;
        this.LIZLLL = midiDownloader;
        this.LJ = videoDownloader;
        this.LJFF = new CopyOnWriteArrayList<>();
    }
}
