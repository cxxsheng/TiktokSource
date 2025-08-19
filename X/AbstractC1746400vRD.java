package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;

/* renamed from: X.0vRD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1746400vRD extends RunnableC1744890vOm implements InterfaceC1746370vRA {
    public static int k;
    public CallbackRunnable _d_p;
    public UrlModel e;
    public String f;
    public InterfaceC1746370vRA h;
    public final long j;
    public long i = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public final C2320621Flp g = new C2320621Flp();

    public boolean LJIILJJIL(String str) {
        return false;
    }

    public String LJIJJ(String str) {
        return str;
    }

    public String LJJI(String str) {
        return "download";
    }

    public AbstractC1746400vRD() {
        int i = k + 1;
        k = i;
        this.a = String.valueOf(i);
        this.j = SystemClock.elapsedRealtime();
    }

    @Override // X.RunnableC1744890vOm
    public final void LJIIIIZZ() {
        C2320621Flp c2320621Flp = this.g;
        c2320621Flp.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C19586211dJ downloadTask = platformAbility.getDownload().getDownloadTask(c2320621Flp.LIZIZ);
        if (downloadTask != null) {
            downloadTask.LJJIIZ(null);
            platformAbility.getDownload().cancel(c2320621Flp.LIZIZ);
        }
    }

    public String LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("/im/download");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C1740710vI2.LIZJ(), StringBuilderCache.release(sb)).getAbsolutePath();
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public void run() throws InterruptedException {
        IMLog.i("DownloadItem run");
        this.f = LJIJJLI();
        String absolutePath = new File(LJIJJ(this.f)).getAbsolutePath();
        if (LJIILJJIL(absolutePath)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadItem has cache cacheFilePath = ");
            sb.append(absolutePath);
            IMLog.i(StringBuilderCache.release(sb));
            onSuccess(absolutePath, null);
            return;
        }
        UrlModel urlModel = this.e;
        C2320621Flp c2320621Flp = this.g;
        if (c2320621Flp == null) {
            C558610Lom c558610Lom = new C558610Lom(4);
            c558610Lom.LIZ(-26L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "checkState";
            LIZJ(c558620Lon);
        } else {
            c2320621Flp.LIZ = this;
            if (urlModel != null && urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
                String strLJJI = LJJI("download");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downloadByDownloaderSdk taskKey = ");
                sb2.append(this.a);
                sb2.append(" mDownloadFilePath = ");
                sb2.append(this.f);
                sb2.append(" fileName = ");
                sb2.append(strLJJI);
                IMLog.i(StringBuilderCache.release(sb2));
                this.g.LIZ(this.i, this.f, strLJJI, this.e);
                return;
            }
            C558610Lom c558610Lom2 = new C558610Lom(4);
            c558610Lom2.LIZ(-25L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "checkState";
            LIZJ(c558620Lon2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkState false mDownloadUrl = ");
        sb3.append(this.e);
        IMLog.i(StringBuilderCache.release(sb3));
    }

    @Override // X.InterfaceC1746370vRA
    public final void LIZIZ(double d) {
        InterfaceC1746370vRA interfaceC1746370vRA = this.h;
        if (interfaceC1746370vRA != null) {
            interfaceC1746370vRA.LIZIZ(d);
        }
    }

    public void LIZJ(C558620Lon c558620Lon) {
        InterfaceC1746370vRA interfaceC1746370vRA = this.h;
        if (interfaceC1746370vRA != null) {
            interfaceC1746370vRA.LIZJ(c558620Lon);
        }
        LJIILIIL();
    }

    public final void LJJIFFI(InterfaceC1746370vRA interfaceC1746370vRA) {
        this.h = interfaceC1746370vRA;
        C2320621Flp c2320621Flp = this.g;
        if (c2320621Flp != null) {
            c2320621Flp.LIZ = this;
        }
    }

    public static String LJJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadItem");
        sb.append(C0IF4.LJ(str));
        return StringBuilderCache.release(sb);
    }

    public static String LJIL(Message message) {
        if (message == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadItem");
        sb.append(message.getIndex());
        sb.append("_");
        sb.append(message.getUuid());
        return StringBuilderCache.release(sb);
    }

    public void onSuccess(String str, UrlModel urlModel) {
        InterfaceC1746370vRA interfaceC1746370vRA = this.h;
        if (interfaceC1746370vRA != null) {
            interfaceC1746370vRA.onSuccess(str, urlModel);
        }
        LJIILIIL();
    }
}
