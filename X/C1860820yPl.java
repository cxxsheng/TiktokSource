package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.smartclient.ImSmartClientScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860820yPl {
    public final ImSmartClientScene LIZ;
    public final C1860760yPf LIZIZ;

    public final C1860760yPf LIZ() {
        this.LIZIZ.LIZJ.put(Scene.SCENE_SERVICE, this.LIZ.name());
        C1860760yPf c1860760yPf = this.LIZIZ;
        c1860760yPf.LIZ = this.LIZ;
        return c1860760yPf;
    }

    public C1860820yPl(ImSmartClientScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new C1860760yPf();
    }

    public final void LIZIZ(String str) {
        String str2;
        Map<String, String> map = this.LIZIZ.LIZJ;
        if (str == null) {
            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        } else {
            str2 = str;
        }
        map.put("conversation_id", str2);
        this.LIZIZ.LIZIZ = str;
    }
}
