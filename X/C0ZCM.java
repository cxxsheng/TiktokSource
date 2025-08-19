package X;

import Y.AObjectS77S0200000_21;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCM, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZCM extends BaseModule {
    public C1193520h3T d;
    public boolean e;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        NextLiveData<Boolean> nextLiveData;
        C1193520h3T c1193520h3T = this.d;
        if (c1193520h3T != null && (nextLiveData = c1193520h3T.a) != null) {
            nextLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreate(Bundle bundle) {
        C1193520h3T c1193520h3T;
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            c1193520h3T = (C1193520h3T) ViewModelProviders.of(fragment, new C1185250gq8(c0zhlB0)).get(C1193520h3T.class);
        } else {
            c1193520h3T = null;
        }
        this.d = c1193520h3T;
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
                if (next == null || (next instanceof AbstractC1184630gp8)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof AbstractC1184630gp8) {
            obj = next;
        }
        AbstractC1184630gp8 abstractC1184630gp8 = (AbstractC1184630gp8) obj;
        if (abstractC1184630gp8 != null) {
            abstractC1184630gp8.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 3));
        }
    }
}
