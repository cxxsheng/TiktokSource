package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status.ExpStatusViewModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZA6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA6 extends C900150ZCw {
    public ExpStatusViewModule l;

    @Override // X.C900150ZCw, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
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
                if (next instanceof ExpStatusViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof ExpStatusViewModule) {
            obj = next;
        }
        this.l = (ExpStatusViewModule) obj;
        C1178160geh c1178160geh = this.h;
        if (c1178160geh != null) {
            FragmentActivity owner = moduleContext.LIZJ;
            AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, 279);
            Intrinsics.checkNotNullParameter(owner, "owner");
            c1178160geh.f2989m.observe(owner, aObjectS159S0100000_21);
        }
    }
}
