package X;

import Y.AObjectS164S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209860hTp extends BaseModule {
    public C1209890hTs d;
    public C1209880hTr e = new C1209880hTr();
    public final Keva f;
    public boolean g;
    public int h;

    public C1209860hTp() {
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append("_repo_search_ai_gaokao_tips");
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.e = C1201960hH5.LIZ(moduleContext.LIZJ);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL;
        InterfaceC1197140h9J interfaceC1197140h9JLJIILL2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0Z4V c0z4vLIZ = C0Z4X.LIZ(moduleContext.LIZIZ);
        if (c0z4vLIZ != null) {
            C1205140hMD c1205140hMD = c0z4vLIZ.b;
            if (c1205140hMD != null && (interfaceC1197140h9JLJIILL2 = c1205140hMD.LJIILL()) != null) {
                interfaceC1197140h9JLJIILL2.LLJJJ(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 110));
            }
            C1205140hMD c1205140hMD2 = c0z4vLIZ.b;
            if (c1205140hMD2 != null && (interfaceC1197140h9JLJIILL = c1205140hMD2.LJIILL()) != null) {
                interfaceC1197140h9JLJIILL.LJJIIZI(moduleContext.LIZJ, new AObjectS164S0100000_26(this, 111));
            }
        }
    }
}
