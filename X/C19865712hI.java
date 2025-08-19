package X;

import com.bytedance.ies.nle.editor_jni.INLEHTTPClientDelegateWrapper;
import com.bytedance.ies.nle.editor_jni.NLEMediaRemoteJniJNI;
import com.ss.android.ugc.gamora.editor.nle.NLENetworkTTNetClient;

/* renamed from: X.12hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19865712hI {
    public static final C19865712hI LIZ = new C19865712hI();
    public static boolean LIZIZ;
    public static INLEHTTPClientDelegateWrapper LIZJ;

    public final void LIZ(NLENetworkTTNetClient nLENetworkTTNetClient) {
        synchronized (this) {
            LIZJ = nLENetworkTTNetClient;
            if (LIZIZ) {
                NLEMediaRemoteJniJNI.NLENetworkClientDelegateWrapper_setHttpClientWrapper(INLEHTTPClientDelegateWrapper.getCPtr(nLENetworkTTNetClient), nLENetworkTTNetClient);
            }
        }
    }
}
