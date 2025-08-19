package X;

import com.ss.android.ugc.awemepushapi.PermissionScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ER, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15ER {
    public static final PermissionScene LIZ(String permissionScene) {
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        for (PermissionScene permissionScene2 : PermissionScene.values()) {
            if (Intrinsics.areEqual(permissionScene, permissionScene2.getScene())) {
                return permissionScene2;
            }
        }
        PermissionScene permissionScene3 = PermissionScene.SCENE_DYNAMIC_CONTAINER;
        permissionScene3.setScene(permissionScene);
        return permissionScene3;
    }
}
