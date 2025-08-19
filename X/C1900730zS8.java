package X;

import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusicAlg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900730zS8 {
    public final C1900570zRs LIZ;
    public Context LIZIZ;
    public int LIZJ;
    public final ArrayList<String> LIZLLL;
    public final ArrayList<String> LJ;
    public InterfaceC1900780zSD LJFF;
    public CXStickPointMusicAlg LJI;
    public boolean LJII;
    public final ArrayList<String> LJIIIIZZ;
    public final HandlerC1900740zS9 LJIIIZ;

    public final void LIZ() {
        if (this.LIZJ >= this.LIZLLL.size()) {
            InterfaceC1900780zSD interfaceC1900780zSD = this.LJFF;
            if (interfaceC1900780zSD != null) {
                interfaceC1900780zSD.LIZ(this.LJI, this.LJII);
            }
            QmiHandler.removeCallbacksAndMessages2(this.LJIIIZ, null);
            return;
        }
        String str = this.LIZLLL.get(this.LIZJ);
        String str2 = this.LJ.get(this.LIZJ);
        if (TextUtils.isEmpty(str)) {
            sendEmptyMessage(1);
            return;
        }
        if (FileUtils.LIZJ(str2)) {
            this.LJII |= true;
            sendEmptyMessage(1);
            return;
        }
        C1900570zRs c1900570zRs = this.LIZ;
        Context context = this.LIZIZ;
        String str3 = this.LIZLLL.get(this.LIZJ);
        String str4 = this.LJ.get(this.LIZJ);
        C1900760zSB c1900760zSB = new C1900760zSB() { // from class: X.0zSA
            @Override // X.C1900760zSB, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                sendEmptyMessage(1);
                this.a.LJII = true;
            }

            @Override // X.C1900760zSB, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                sendEmptyMessage(1);
            }
        };
        c1900570zRs.getClass();
        if (context != null && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            if (FileUtils.LIZJ(str4)) {
                c1900760zSB.onSuccessed(new DownloadInfo((Cursor) null));
                return;
            }
            File file = new File(str4);
            DownloadTask downloadTaskWith = BaseDownloader.with(context);
            downloadTaskWith.url(str3);
            downloadTaskWith.ignoreDataVerify(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getParent());
            sb.append(File.separator);
            downloadTaskWith.savePath(StringBuilderCache.release(sb));
            downloadTaskWith.name(file.getName());
            downloadTaskWith.mainThreadListener(c1900760zSB);
            downloadTaskWith.download();
            return;
        }
        c1900760zSB.onFailed(new DownloadInfo((Cursor) null), new BaseException());
    }

    public C1900730zS8(C1900570zRs stickPointDownloadHelper) {
        Intrinsics.checkNotNullParameter(stickPointDownloadHelper, "stickPointDownloadHelper");
        this.LIZ = stickPointDownloadHelper;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ArrayList<>();
        this.LJIIIIZZ = new ArrayList<>();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0zS9
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        C1900730zS8 c1900730zS8 = this.r;
                        c1900730zS8.LIZJ++;
                        c1900730zS8.LIZ();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "StickPointMusicAlgFileDownload_<init>_mainHandler");
        this.LJIIIZ = (HandlerC1900740zS9) transmitHandler;
    }
}
