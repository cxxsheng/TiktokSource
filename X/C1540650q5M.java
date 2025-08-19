package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.InputStream;
import java.util.Map;

/* renamed from: X.0q5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540650q5M implements InterfaceC1540550q5C {
    public final C1540750q5W LIZ;

    @Override // X.InterfaceC1540550q5C
    public final String LIZIZ() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC1540550q5C
    public final Map<String, Long> getChannelVersion() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1540550q5C
    public final void release() {
        this.LIZ.LJFF();
    }

    public final void finalize() throws Throwable {
        super.finalize();
        try {
            release();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.loa.gec20", "fin10", "java/lang/Exception", ProfileManager.VERSION);
            GeckoLogger.LJII("finalize:", e);
        }
    }

    @Override // X.InterfaceC1540550q5C
    public final InputStream LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoResLoader ready to load, file:");
        sb.append(str);
        GeckoLogger.LIZIZ("WebOffline-falcon", StringBuilderCache.release(sb));
        return this.LIZ.LJ(str);
    }

    public C1540650q5M(Context context, File file, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (file != null) {
                    this.LIZ = new C1540750q5W(context, file, str);
                    return;
                }
                throw new RuntimeException("resRootDir is null");
            }
            throw new RuntimeException("access key is empty");
        }
        throw new RuntimeException("context is null");
    }
}
