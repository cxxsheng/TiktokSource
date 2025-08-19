package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.consumer.LogUploader;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1247670iSo implements Runnable {
    public CallbackRunnable _d_p;
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.0iSx] */
    @Override // java.lang.Runnable
    public final void run() {
        if (C1237500iCP.LIZIZ()) {
            try {
                long j = this.b;
                long j2 = this.c;
                ?? r5 = new InterfaceC1248230iTi() { // from class: X.0iSx
                    @Override // X.InterfaceC1248230iTi
                    public final void LIZ(String str, String str2, boolean z) {
                        if (z) {
                            Lazy lazy = LogUploader.LIZ;
                            LogUploader.LIZIZ = this.LIZ.c;
                            InterfaceC1247890iTA interfaceC1247890iTALIZJ = LogUploader.LIZJ();
                            if (interfaceC1247890iTALIZJ != null) {
                                interfaceC1247890iTALIZJ.putLong("alog_last_upload_time", LogUploader.LIZIZ);
                            }
                            InterfaceC1247890iTA interfaceC1247890iTALIZJ2 = LogUploader.LIZJ();
                            if (interfaceC1247890iTALIZJ2 != null) {
                                interfaceC1247890iTALIZJ2.remove("alog_last_request_start_time");
                            }
                            InterfaceC1247890iTA interfaceC1247890iTALIZJ3 = LogUploader.LIZJ();
                            if (interfaceC1247890iTALIZJ3 != null) {
                                interfaceC1247890iTALIZJ3.remove("alog_last_request_end_time");
                                return;
                            }
                            return;
                        }
                        Lazy lazy2 = LogUploader.LIZ;
                        C1247580iSf.LIZIZ(LogUploader.LIZ(str, str2));
                    }
                };
                InterfaceC1237510iCQ interfaceC1237510iCQ = C1237500iCP.LIZJ;
                if (interfaceC1237510iCQ != 0) {
                    interfaceC1237510iCQ.LIZJ(j, j2, r5);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.con37.LogUploader$upload$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = LogUploader.LIZ;
                C1247580iSf.LIZIZ(LogUploader.LIZ("-101", e.getMessage()));
                C1247580iSf.LIZIZ(new C1247740iSv((Thread) null, e, "label_upload_alog", (Map) null, 25));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAgain:");
        sb.append("-103");
        C1247770iSy.LJ("ALogUploader", StringBuilderCache.release(sb));
        int i = this.a + 1;
        this.a = i;
        if (i <= 6) {
            HandlerThreadC435700Gw1.LJ().postDelayed(this, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return;
        }
        Lazy lazy2 = LogUploader.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isFirstStart=");
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        sb2.append(heliosEnvImpl.LJ);
        C1247580iSf.LIZIZ(LogUploader.LIZ("-103", StringBuilderCache.release(sb2)));
    }

    public RunnableC1247670iSo(long j, long j2) {
        this.b = j;
        this.c = j2;
    }
}
