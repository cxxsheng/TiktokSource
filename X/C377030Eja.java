package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377030Eja {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C377080Ejf param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "uid_not_match");
        linkedHashMap.put(Scene.SCENE_SERVICE, param.LIZ);
        linkedHashMap.put("method", param.LIZJ);
        linkedHashMap.put("new_arch", 1);
        OutAbilityKt.LIZ().LIZJ("user_center_data_error", linkedHashMap);
    }
}
