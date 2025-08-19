package X;

import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMediaResourceManager;
import com.bytedance.ies.nle.editor_jni.NLEResourceManager;
import com.ss.android.ugc.aweme.tools.infini.resource.LazyNLECKDownloader;
import com.ss.android.ugc.aweme.tools.infini.resource.NLEMusicDownloader;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0f0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115050f0u {
    static {
        C1766520vxf.LIZ.LIZ();
    }

    @JvmStatic
    public static final void LIZIZ() {
        NLEMediaResourceManager nLEMediaResourceManager;
        C1115080f0x c1115080f0x;
        NLEResourceManager nLEResourceManager = C1766520vxf.LIZJ;
        if ((nLEResourceManager instanceof C1115080f0x) && (c1115080f0x = (C1115080f0x) nLEResourceManager) != null) {
            Iterator<Map.Entry<String, String>> it = c1115080f0x.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue();
            }
        }
        C1766520vxf.LIZJ = null;
        if (C1766520vxf.LIZIZ) {
            long jNLEMediaResourceManager_obtain = NLEMediaPublicJniJNI.NLEMediaResourceManager_obtain();
            if (jNLEMediaResourceManager_obtain == 0) {
                nLEMediaResourceManager = null;
            } else {
                nLEMediaResourceManager = new NLEMediaResourceManager(jNLEMediaResourceManager_obtain, false);
            }
            nLEMediaResourceManager.LIZ(null);
        }
    }

    @JvmStatic
    public static final void LIZ(NLEMusicDownloader nLEMusicDownloader, LazyNLECKDownloader lazyNLECKDownloader) {
        NLEMediaResourceManager nLEMediaResourceManager;
        C1115070f0w.LIZ = nLEMusicDownloader;
        C1115060f0v.LIZ = lazyNLECKDownloader;
        C1115080f0x c1115080f0x = new C1115080f0x();
        C1766520vxf.LIZJ = c1115080f0x;
        if (C1766520vxf.LIZIZ) {
            long jNLEMediaResourceManager_obtain = NLEMediaPublicJniJNI.NLEMediaResourceManager_obtain();
            if (jNLEMediaResourceManager_obtain == 0) {
                nLEMediaResourceManager = null;
            } else {
                nLEMediaResourceManager = new NLEMediaResourceManager(jNLEMediaResourceManager_obtain, false);
            }
            nLEMediaResourceManager.LIZ(c1115080f0x);
        }
    }
}
