package X;

import com.bytedance.locallife.aweme.groupon.struct.NearbyUndertakeScene;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994460bsP {
    public final boolean LIZ;
    public final NearbyUndertakeScene LIZIZ;
    public NearbyPageType LIZJ;
    public boolean LIZLLL;

    public C994460bsP() {
        this(false, null, null, 63);
    }

    public C994460bsP(boolean z, NearbyUndertakeScene scene, NearbyPageType pageType, int i) {
        z = (i & 1) != 0 ? false : z;
        scene = (i & 8) != 0 ? NearbyUndertakeScene.ALL : scene;
        pageType = (i & 16) != 0 ? NearbyPageType.TAB_NEARBY : pageType;
        boolean z2 = (i & 32) != 0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = z;
        this.LIZIZ = scene;
        this.LIZJ = pageType;
        this.LIZLLL = z2;
    }
}
