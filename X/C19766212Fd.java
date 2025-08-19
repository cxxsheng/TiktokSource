package X;

import android.content.Context;
import android.text.format.Formatter;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19766212Fd implements InterfaceC1881260ywj {
    public static final C19766212Fd i = C19767812Ft.LIZ;
    public static long j = 51200;
    public static long k = Long.MAX_VALUE;
    public Context a;
    public HandlerC19766312Fe b;
    public long c;
    public final List<String> d = new CopyOnWriteArrayList();
    public boolean e;
    public boolean f;
    public PlayerEvent g;
    public XGroundPlayer h;

    @Override // X.InterfaceC1881260ywj
    public void onXPlayerEvent(PlayerEvent playerEvent) {
        this.g = playerEvent;
    }

    public final void LIZ(String str) {
        if (this.f && str != null && str.length() != 0) {
            if (!((CopyOnWriteArrayList) this.d).contains(str)) {
                ((CopyOnWriteArrayList) this.d).add(str);
            }
            if (!this.e) {
                this.e = true;
                HandlerC19766312Fe handlerC19766312Fe = this.b;
                if (handlerC19766312Fe != null) {
                    handlerC19766312Fe.sendEmptyMessage(0);
                }
            }
        }
    }

    public final void LIZIZ(long j2) {
        boolean z;
        int id;
        long j3 = k;
        if (1 <= j3 && j3 < j2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("达到最大限速, ");
            sb.append(j2);
            sb.append(" -> ");
            sb.append(j3);
            ALog.i("DownloadSpeedController", StringBuilderCache.release(sb));
            j2 = j3;
        }
        if (((CopyOnWriteArrayList) this.d).size() > 0) {
            long size = j2 / ((CopyOnWriteArrayList) this.d).size();
            Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
            while (it.hasNext()) {
                String downloadUrl = (String) it.next();
                C1881290ywm c1881290ywm = C1881280ywl.LIZ;
                Context context = this.a;
                c1881290ywm.getClass();
                Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
                try {
                    id = TTDownloader.inst(context).getDownloadInfo(downloadUrl).getId();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.ut.xpl5", "gadid", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    id = 0;
                }
                Downloader.getInstance(this.a).setThrottleNetSpeed(id, size);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setThrottleNetSpeed, ");
                sb2.append(downloadUrl);
                sb2.append(", ");
                sb2.append(id);
                sb2.append(", ");
                sb2.append(size);
                ALog.i("DownloadSpeedController", StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setThrottleNetSpeed: throttle = ");
            sb3.append(Formatter.formatFileSize(this.a, size));
            sb3.append(", download tasks = ");
            sb3.append(((CopyOnWriteArrayList) this.d).size());
            StringBuilderCache.release(sb3);
        }
    }
}
