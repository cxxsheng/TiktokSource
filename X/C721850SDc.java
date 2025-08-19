package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721850SDc {
    public final ObjectContainer LIZ;
    public final List<InterfaceC729590Scs> LIZIZ;
    public final List<Pair<C0RDW, Integer>> LIZJ;

    public C721850SDc(ObjectContainer objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    public final void LIZ(InterfaceC729590Scs config, OptimizeEditToolbarLocalPosition id) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(id, "id");
        ((ArrayList) this.LIZIZ).add(config);
        ((ArrayList) this.LIZJ).add(TuplesKt.to(id, Integer.valueOf(config.getConfig().getAnchor())));
    }
}
