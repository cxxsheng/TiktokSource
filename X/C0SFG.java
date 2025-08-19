package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFG, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SFG {
    public final ObjectContainer LIZ;
    public final List<InterfaceC729590Scs> LIZIZ;
    public final List<Pair<OptimizeEditToolbarLocalPosition, Integer>> LIZJ;

    public final FragmentActivity LIZ() {
        Object objLJII = this.LIZ.LJII(null, FragmentActivity.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        return (FragmentActivity) objLJII;
    }

    public final CreationData LIZIZ() {
        Object objLJII = this.LIZ.LJII(null, CreationData.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        return (CreationData) objLJII;
    }

    public C0SFG(ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    public final void LIZJ(InterfaceC729590Scs config, OptimizeEditToolbarLocalPosition id) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(id, "id");
        ((ArrayList) this.LIZIZ).add(config);
        ((ArrayList) this.LIZJ).add(TuplesKt.to(id, Integer.valueOf(config.getConfig().getAnchor())));
    }
}
