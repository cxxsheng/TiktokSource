package X;

import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.storage.CleanType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13m1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20149813m1 implements InterfaceC2221041Bpb {
    public final CleanType LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        if (this.LIZ == CleanType.NORMAL_CLEAN) {
            return "CACHE";
        }
        return "DEEPCLEAN";
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        long jLJFF = FileHelper.LJFF(LIZIZ().getAbsolutePath());
        if (this.LIZ != CleanType.EXTREME_LOW_STORAGE) {
            int i = this.LIZIZ;
            if (jLJFF - i > 0) {
                return jLJFF - i;
            }
            return 0L;
        }
        return jLJFF;
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("Pitaya");
        return new File(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        SmartClientManager.INSTANCE.cleanStorage(this.LIZ, new C13E3() { // from class: X.13m2
            @Override // X.C13E3
            public final void LIZ(boolean z) {
                linkedBlockingQueue.offer(Boolean.valueOf(z));
            }
        });
        boolean zBooleanValue = false;
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(15L, TimeUnit.SECONDS);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
                return zBooleanValue;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.aw.sma1.sto1.sma85", "cle1saf1", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    public C20149813m1(CleanType cleanType) {
        Intrinsics.checkNotNullParameter(cleanType, "cleanType");
        this.LIZ = cleanType;
        this.LIZIZ = 15728640;
    }
}
