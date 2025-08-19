package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204900hLp extends BaseModule implements InterfaceC1207370hPo {
    public C0Z4V d;

    @Override // X.InterfaceC1207370hPo
    public final boolean LLLILZLLLI(String str) {
        return C601602Gd.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.d = C0Z4X.LIZ(moduleContext.LIZIZ);
    }

    @Override // X.InterfaceC1207370hPo
    public final void LLLLLZIL(String str, String str2, String content) {
        C0Z4V c0z4v;
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        Intrinsics.checkNotNullParameter(content, "content");
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && (c0z4v = this.d) != null && (c1205140hMD = c0z4v.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(str, true)) != null) {
            aiCardClientDataHolderLLLLLJIL.LJIIJJI(str2, content);
        }
    }
}
