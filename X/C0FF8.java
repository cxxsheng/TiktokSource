package X;

import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FF8, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FF8 {
    public final UserRequestParam LIZ = new UserRequestParam();

    public final void LIZIZ(UserRequestParam.Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        UserRequestParam userRequestParam = this.LIZ;
        userRequestParam.getClass();
        userRequestParam.LJI = scene;
    }

    public final void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ.LJ = source;
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        UserRequestParam userRequestParam = this.LIZ;
        if (userRequestParam.LJIIJ == null) {
            userRequestParam.LJIIJ = new LinkedHashMap();
        }
        Map<String, String> map = this.LIZ.LJIIJ;
        if (map != null) {
            map.put(key, value);
        }
    }
}
