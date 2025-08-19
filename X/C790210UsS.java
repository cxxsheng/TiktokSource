package X;

import android.content.Context;
import com.bytedance.android.anniex.scene.data.SceneDbManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UsS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790210UsS {
    public final SceneDbManager LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SceneDbManager sceneDbManager = SceneDbManager.LJIIZILJ;
        if (sceneDbManager == null) {
            synchronized (this) {
                sceneDbManager = SceneDbManager.LJIIZILJ;
                if (sceneDbManager == null) {
                    sceneDbManager = new SceneDbManager(context);
                    SceneDbManager.LJIIZILJ = sceneDbManager;
                }
            }
        }
        return sceneDbManager;
    }
}
