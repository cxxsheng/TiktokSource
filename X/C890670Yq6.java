package X;

import Y.AObjectS159S0100000_21;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890670Yq6 extends BaseModule implements InterfaceC890690Yq8 {
    public final InterfaceC890680Yq7 d = C2359731HIq.LIZIZ.LJI();

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        this.d.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.d.LIZ(new C2359781HIv(moduleContext));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 371));
        }
    }

    @Override // X.InterfaceC890690Yq8
    public final void LJII(C1063303z2 root, Function1 checkAndAddView) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(checkAndAddView, "checkAndAddView");
        this.d.LJII(root, checkAndAddView);
    }
}
