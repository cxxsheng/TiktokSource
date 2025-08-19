package X;

import android.app.Application;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.abtest.MusicBeatFileDownloadGzip;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zRY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900370zRY {
    public int LIZ;
    public InterfaceC1879410ytk LIZLLL;
    public StickPointMusicAlg LJ;
    public boolean LJFF;
    public final HandlerC1757740vjV LJII;
    public final ArrayList<String> LIZIZ = new ArrayList<>();
    public final ArrayList<String> LIZJ = new ArrayList<>();
    public final ArrayList<String> LJI = new ArrayList<>();

    public C1900370zRY() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0vjV
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        C1900370zRY c1900370zRY = this.r;
                        c1900370zRY.LIZ++;
                        c1900370zRY.LIZ();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "StickPointMusicAlgFileDownload_<init>_mainHandler");
        this.LJII = (HandlerC1757740vjV) transmitHandler;
    }

    public final void LIZ() {
        if (this.LIZ >= this.LIZIZ.size()) {
            InterfaceC1879410ytk interfaceC1879410ytk = this.LIZLLL;
            if (interfaceC1879410ytk != null) {
                interfaceC1879410ytk.LIZ(this.LJ, this.LJFF);
            }
            QmiHandler.removeCallbacksAndMessages2(this.LJII, null);
            return;
        }
        final String str = this.LIZIZ.get(this.LIZ);
        String str2 = this.LIZJ.get(this.LIZ);
        String str3 = this.LJI.get(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
        final String str4 = str3;
        if (TextUtils.isEmpty(str)) {
            sendEmptyMessage(1);
            return;
        }
        if (FileUtils.LIZJ(str2)) {
            this.LJFF |= true;
            sendEmptyMessage(1);
            return;
        }
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        String str5 = this.LIZIZ.get(this.LIZ);
        String str6 = this.LIZJ.get(this.LIZ);
        C1900390zRa c1900390zRa = new C1900390zRa() { // from class: X.0zRZ
            @Override // X.C1900390zRa, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                long totalBytes;
                sendEmptyMessage(1);
                this.a.LJFF = true;
                String str7 = str;
                String str8 = str4;
                if (downloadInfo != null) {
                    totalBytes = downloadInfo.getTotalBytes();
                } else {
                    totalBytes = 0;
                }
                StickPointMonitorHelper.LIZ(true, str7, str8, null, totalBytes);
            }

            @Override // X.C1900390zRa, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                sendEmptyMessage(1);
                StickPointMonitorHelper.LIZ(false, str, str4, baseException, 0L);
            }
        };
        if (applicationLIZIZ != null && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str5)) {
            if (FileUtils.LIZJ(str6)) {
                c1900390zRa.onSuccessed(new DownloadInfo());
                return;
            }
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[StickPointDownloadHelper#downloadFile] url: ");
            sb.append(str5);
            C1G59.LJIILIIL(c432510Gqs, StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            if (MusicBeatFileDownloadGzip.enable()) {
                arrayList.add(new HttpHeader("Accept-Encoding", "gzip"));
            }
            File file = new File(str6);
            DownloadTask downloadTaskWith = BaseDownloader.with(applicationLIZIZ);
            downloadTaskWith.url(str5);
            downloadTaskWith.ignoreDataVerify(true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(file.getParent());
            sb2.append(File.separator);
            downloadTaskWith.savePath(StringBuilderCache.release(sb2));
            downloadTaskWith.name(file.getName());
            downloadTaskWith.monitorScene("music_beat_file");
            downloadTaskWith.mainThreadListener(c1900390zRa);
            downloadTaskWith.extraHeaders(arrayList);
            List<DownloadTask> list = C1879590yu2.LIZIZ;
            Intrinsics.checkNotNull(downloadTaskWith);
            ((ArrayList) list).add(downloadTaskWith);
            downloadTaskWith.download();
            return;
        }
        c1900390zRa.onFailed(new DownloadInfo(), new BaseException());
    }

    public final void LIZIZ(StickPointMusicAlg stickPointMusicAlg) {
        if (stickPointMusicAlg == null) {
            InterfaceC1879410ytk interfaceC1879410ytk = this.LIZLLL;
            if (interfaceC1879410ytk != null) {
                interfaceC1879410ytk.LIZ(stickPointMusicAlg, this.LJFF);
                return;
            }
            return;
        }
        this.LJ = stickPointMusicAlg;
        this.LJFF = false;
        this.LIZIZ.clear();
        this.LIZJ.clear();
        this.LIZ = 0;
        if (!TextUtils.isEmpty(stickPointMusicAlg.getVeBeatsUrl())) {
            this.LIZIZ.add(stickPointMusicAlg.getVeBeatsUrl());
            this.LIZJ.add(stickPointMusicAlg.getVeBeatsPath());
            this.LJI.add("ve-beats");
        }
        if (!TextUtils.isEmpty(stickPointMusicAlg.getDownBeatsUrl())) {
            this.LIZIZ.add(stickPointMusicAlg.getDownBeatsUrl());
            this.LIZJ.add(stickPointMusicAlg.getDownBeatsPath());
            this.LJI.add("down-beats");
        }
        if (!TextUtils.isEmpty(stickPointMusicAlg.getNoStrengthBeatsUrl())) {
            this.LIZIZ.add(stickPointMusicAlg.getNoStrengthBeatsUrl());
            this.LIZJ.add(stickPointMusicAlg.getNoStrengthBeatsPath());
            this.LJI.add("no-strength-beats");
        }
        if (!TextUtils.isEmpty(stickPointMusicAlg.getManModeBeatsUrl())) {
            this.LIZIZ.add(stickPointMusicAlg.getManModeBeatsUrl());
            this.LIZJ.add(stickPointMusicAlg.getManModeBeatsPath());
            this.LJI.add("man_mode");
        }
        if (this.LIZIZ.size() == 0) {
            InterfaceC1879410ytk interfaceC1879410ytk2 = this.LIZLLL;
            if (interfaceC1879410ytk2 != null) {
                interfaceC1879410ytk2.LIZ(stickPointMusicAlg, this.LJFF);
                return;
            }
            return;
        }
        LIZ();
    }
}
