package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420401dX {
    public static final C420501dY LIZ;

    static {
        C886203Rp c886203Rp = C886203Rp.LIZ;
        LIZ = new C420501dY("global");
        Iterator it = ((ArrayList) C420201dV.LIZIZ).iterator();
        while (it.hasNext()) {
            SceneStoreConfig sceneStoreConfig = (SceneStoreConfig) it.next();
            C420501dY c420501dY = LIZ;
            for (String str : sceneStoreConfig.getScenes()) {
                C886203Rp c886203Rp2 = C886203Rp.LIZ;
                if (!Intrinsics.areEqual(str, "global")) {
                    C420501dY c420501dY2 = c420501dY.LIZJ.get(str);
                    if (c420501dY2 == null) {
                        c420501dY2 = new C420501dY(str);
                        c420501dY.LIZJ.put(str, c420501dY2);
                    }
                    c420501dY = c420501dY2;
                }
            }
            c420501dY.LIZIZ = sceneStoreConfig;
        }
    }
}
