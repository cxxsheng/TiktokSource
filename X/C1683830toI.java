package X;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0toI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683830toI {
    public final DClientConfig LIZ;

    public C1683830toI(DPlayerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = new DClientConfig(scene);
    }

    public final void LJFF(C1683860toL renderParams) {
        Intrinsics.checkNotNullParameter(renderParams, "renderParams");
        DClientConfig dClientConfig = this.LIZ;
        dClientConfig.getClass();
        dClientConfig.LJIILJJIL = renderParams;
    }

    public final void LJI(RenderType renderType) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        DClientConfig dClientConfig = this.LIZ;
        dClientConfig.getClass();
        dClientConfig.LJIIIZ = renderType;
    }

    public final void LJII(ISimPlayer simPlayer) {
        Intrinsics.checkNotNullParameter(simPlayer, "simPlayer");
        DClientConfig dClientConfig = this.LIZ;
        dClientConfig.getClass();
        dClientConfig.LJIIIIZZ = simPlayer;
    }

    public final void LIZ(QUIModule module) {
        Intrinsics.checkNotNullParameter(module, "module");
        List list = (List) ((LinkedHashMap) this.LIZ.LIZJ).get(DVideoContainerModule.class);
        if (list == null) {
            this.LIZ.LIZJ.put(DVideoContainerModule.class, CollectionsKt__CollectionsKt.mutableListOf(module));
        } else {
            list.add(module);
        }
    }

    public final void LIZJ(List modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        List list = (List) ((LinkedHashMap) this.LIZ.LIZJ).get(DVideoContainerModule.class);
        if (list == null) {
            this.LIZ.LIZJ.put(DVideoContainerModule.class, CollectionsKt___CollectionsKt.toMutableList((Collection) modules));
        } else {
            list.addAll(modules);
        }
    }

    public final void LIZLLL(QIPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        List list = (List) ((LinkedHashMap) this.LIZ.LIZLLL).get(DVideoContainerModule.class);
        if (list == null) {
            this.LIZ.LIZLLL.put(DVideoContainerModule.class, CollectionsKt__CollectionsKt.mutableListOf(presenter));
        } else {
            list.add(presenter);
        }
    }

    public final void LJ(List presenters) {
        Intrinsics.checkNotNullParameter(presenters, "presenters");
        List list = (List) ((LinkedHashMap) this.LIZ.LIZLLL).get(DVideoContainerModule.class);
        if (list == null) {
            this.LIZ.LIZLLL.put(DVideoContainerModule.class, CollectionsKt___CollectionsKt.toMutableList((Collection) presenters));
        } else {
            list.addAll(presenters);
        }
    }

    public final void LIZIZ(QUIModule subModule, Class module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(subModule, "subModule");
        List list = (List) ((LinkedHashMap) this.LIZ.LIZJ).get(module);
        if (list == null) {
            this.LIZ.LIZJ.put(module, CollectionsKt__CollectionsKt.mutableListOf(subModule));
        } else {
            list.add(subModule);
        }
    }
}
