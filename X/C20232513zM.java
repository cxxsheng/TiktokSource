package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.enterprise.store.Scene;
import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20232513zM {
    public static final EnumMap<Scene, Object> LIZ = new EnumMap<>(Scene.class);

    public static void LIZIZ(Scene scene, Object obj) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!(obj instanceof View) && !(obj instanceof Context)) {
            LIZ.put((EnumMap<Scene, Object>) scene, (Scene) obj);
        }
    }

    public static Object LIZ(Scene scene, Class objectClass) {
        Object obj;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        EnumMap<Scene, Object> enumMap = LIZ;
        if (!enumMap.containsKey(scene) || (obj = enumMap.get(scene)) == null || !Intrinsics.areEqual(obj.getClass(), objectClass)) {
            return null;
        }
        return obj;
    }
}
