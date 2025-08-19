package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.ClientAIGlobalDegradeConfig;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.12uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19947012uP {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "client_ai_global_disable_switch", 31744, false);
    public static boolean LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append('#');
        sb.append(LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(final SmartSceneConfig smartSceneConfig) {
        final String scene;
        final ClientAIGlobalDegradeConfig clientAIGlobalDegradeConfig;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (smartSceneConfig != null) {
            scene = smartSceneConfig.getScene();
        } else {
            scene = null;
        }
        if (LIZIZ && smartSceneConfig != null && scene != null) {
            if (C19947312uS.LIZJ) {
                clientAIGlobalDegradeConfig = C19947312uS.LIZIZ;
            } else {
                C19947312uS.LIZJ = true;
                clientAIGlobalDegradeConfig = (ClientAIGlobalDegradeConfig) ABManager.getInstance().getValueSafely(true, "client_ai_global_degrade_config", 31744, ClientAIGlobalDegradeConfig.class, C19947312uS.LIZ);
                C19947312uS.LIZIZ = clientAIGlobalDegradeConfig;
            }
            if (clientAIGlobalDegradeConfig != null) {
                C20012013Br.LIZ(new Runnable() { // from class: X.12sn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Ref.BooleanRef booleanRef2 = booleanRef;
                        MLCommonService.Companion.getClass();
                        booleanRef2.element = C03W1.LIZ.needDegrade(scene, clientAIGlobalDegradeConfig, smartSceneConfig);
                    }
                }, "needDegrade");
            }
        }
        return booleanRef.element;
    }
}
