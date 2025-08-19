package X;

import android.app.Application;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.api.SceneInfoType;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ieB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254720ieB {
    public static Application LIZ;
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;

    @JvmStatic
    public static final SceneInfoNode LIZ() {
        Object obj = null;
        if (!LIZIZ) {
            return null;
        }
        Object nearby = TransmitDataHolder.getNearby("scene_info");
        if (nearby instanceof SceneInfoNode) {
            obj = nearby;
        }
        return (SceneInfoNode) obj;
    }

    public static SceneInfoNode LIZIZ(SceneInfoType sceneInfoType) {
        SceneInfoNode sceneInfoNodeLIZ;
        if (LIZIZ && (sceneInfoNodeLIZ = LIZ()) != null) {
            while (sceneInfoNodeLIZ.getType() != sceneInfoType) {
                sceneInfoNodeLIZ = sceneInfoNodeLIZ.getProducer();
                if (sceneInfoNodeLIZ != null) {
                }
            }
            return sceneInfoNodeLIZ;
        }
        return null;
    }
}
