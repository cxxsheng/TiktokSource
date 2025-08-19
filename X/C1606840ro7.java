package X;

import com.bytedance.live.artist.core.CoreEngine;
import com.bytedance.live.artist.core.CoreEngine$submitAsyncTask$1;
import com.bytedance.live.artist.core.EntityManager;
import com.bytedance.live.artist.render.RenderEntity$prepareAsync$1;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0ro7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606840ro7 {
    public final EntityManager LIZ = new EntityManager(this);
    public final CoreEngine LIZIZ;

    public C1606840ro7(CoreEngine coreEngine) {
        this.LIZIZ = coreEngine;
    }

    public final void LIZ(RenderEntity$prepareAsync$1.AnonymousClass1 anonymousClass1) {
        CoreEngine coreEngine = this.LIZIZ;
        if (!coreEngine.LJFF) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coreEngine.LIZLLL, null, null, new CoreEngine$submitAsyncTask$1(coreEngine, anonymousClass1, null), 3, null);
    }
}
