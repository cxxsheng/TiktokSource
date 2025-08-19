package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895740YyH extends DataFetchModule {
    public boolean j = true;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
        C1211390hWI.LIZJ(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H<Object> c0z4hI0 = I0();
        if (c0z4hI0 != null) {
            c0z4hI0.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 262));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, X.C0Z12
    public final void LJLJLLL(HashMap<String, Object> params, C1172020gUn requestEnv) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        if (this.k) {
            return;
        }
        super.LJLJLLL(params, requestEnv);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.data.DataFetchModule, X.C0Z12
    public final void c(HashMap<String, Object> params, C1172020gUn requestEnv) {
        Context context;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        super.c(params, requestEnv);
        C1183620gnV.LIZIZ();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null) {
            C1193130h2q.a.LIZLLL(C1165780gKj.LJIIIZ, context, this.j);
        }
        this.j = false;
    }
}
