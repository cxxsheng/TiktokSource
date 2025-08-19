package X;

import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803906vC {
    public final LoginGuideScene LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;

    public C1803906vC(LoginGuideScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        this.LIZJ = linkedHashMap;
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(key, value);
    }
}
