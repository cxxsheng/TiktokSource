package X;

import X.C1E3S;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3Q, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E3Q<T extends C1E3S> {
    public final String LIZ = "AsrEngine";
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public volatile String LIZJ;
    public final SpeechEngine LIZLLL;
    public volatile boolean LJ;
    public T LJFF;

    public final boolean LIZIZ() {
        int i = this.LIZIZ.get();
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public C1E3Q() {
        SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
        Intrinsics.checkNotNullExpressionValue(speechEngineGenerator, "getInstance(...)");
        this.LIZLLL = speechEngineGenerator;
    }

    public static File LIZ(String str) {
        boolean z;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ())) == null) {
            return null;
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, str);
        if (!file.exists()) {
            try {
                file.mkdir();
                return file;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.bas69", "gdirinfil3", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return file;
    }

    public final void LIZJ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(info);
        C1484260ocP.LIZLLL("MultiLinkAsrEngine", StringBuilderCache.release(sb), false);
    }

    public final void LIZLLL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": ");
        sb.append(info);
        C1484260ocP.LIZIZ("MultiLinkAsrEngine", StringBuilderCache.release(sb), false);
    }
}
