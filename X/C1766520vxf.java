package X;

import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEMediaResourceManager;
import com.bytedance.ies.nle.editor_jni.NLEResourceManager;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.tecommonenvinitializer.MultiMediaEnv;
import com.ss.android.tecommonenvinitializer.MultiMediaEnvContext;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0vxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766520vxf {
    public static final C1766520vxf LIZ = new C1766520vxf();
    public static boolean LIZIZ;
    public static NLEResourceManager LIZJ;

    public final synchronized void LIZ() {
        boolean zLIZ;
        NLEMediaResourceManager nLEMediaResourceManager;
        if (!LIZIZ) {
            TENativeLibsLoader.loadLibrary();
            C1766490vxc c1766490vxc = MultiMediaEnv.LIZ;
            if (MultiMediaEnv.LJFF == MultiMediaEnvContext.HostBuildType.INTERNAL && C1766490vxc.LIZIZ().LIZ) {
                NLE nle = NLE.LIZ;
                zLIZ = NLE.LIZ(NLE.LIZLLL, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NLEMediaPublicJni", "NLEMediaJni"}));
            } else {
                zLIZ = NLE.LIZLLL.LIZ(CollectionsKt__CollectionsKt.arrayListOf("NLEMediaPublicJni", "NLEMediaJni"));
            }
            if (zLIZ) {
                if (!LIZIZ && LIZJ != null) {
                    long jNLEMediaResourceManager_obtain = NLEMediaPublicJniJNI.NLEMediaResourceManager_obtain();
                    if (jNLEMediaResourceManager_obtain == 0) {
                        nLEMediaResourceManager = null;
                    } else {
                        nLEMediaResourceManager = new NLEMediaResourceManager(jNLEMediaResourceManager_obtain, false);
                    }
                    nLEMediaResourceManager.LIZ(LIZJ);
                }
                NLE nle2 = NLE.LIZ;
                NLE.LIZJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NLEMediaPublicJni", "NLEMediaJni"}));
                LIZIZ = true;
            }
        }
    }
}
