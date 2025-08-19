package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896320YzD extends BaseModule {
    public InterfaceC1200350hEU d;
    public String e;
    public final C897710Z3m f = new InterfaceC883870Yf8() { // from class: X.0Z3m
        @Override // X.InterfaceC883870Yf8
        public final void LIZ(C1172020gUn requestEnv, Map requestParams) {
            FragmentActivity fragmentActivity;
            C0ZHL c0zhlB0;
            Fragment fragment;
            C0Z4V c0z4vLIZ;
            C1205140hMD c1205140hMD;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ;
            AiCardClientDataHolder aiCardClientDataHolderLJLJLJ;
            String str;
            C1205140hMD c1205140hMD2;
            InterfaceC1203780hK1 interfaceC1203780hK1LJ2;
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
            C0ZHL c0zhlB02 = this.LIZ.B0();
            if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (c0zhlB0 = this.LIZ.B0()) != null && (fragment = c0zhlB0.LIZIZ) != null && (c0z4vLIZ = C0Z4X.LIZ(fragment)) != null && (c1205140hMD = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLJLJLJ = interfaceC1203780hK1LJ.LJLJLJ()) != null && (str = aiCardClientDataHolderLJLJLJ.c) != null && Intrinsics.areEqual(str, this.LIZ.e) && c0z4vLIZ != null && (c1205140hMD2 = c0z4vLIZ.b) != null && (interfaceC1203780hK1LJ2 = c1205140hMD2.LJ()) != null) {
                int token = interfaceC1203780hK1LJ2.getToken(str);
                C1203130hIy c1203130hIyLIZ = C897720Z3n.LIZ(fragmentActivity);
                if (c1203130hIyLIZ != null) {
                    C1203130hIy.al1(c1203130hIyLIZ, token, null, 6);
                }
            }
        }
    };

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
                if (next == null || (next instanceof InterfaceC1200350hEU)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1200350hEU) {
            obj = next;
        }
        InterfaceC1200350hEU interfaceC1200350hEU = (InterfaceC1200350hEU) obj;
        this.d = interfaceC1200350hEU;
        if (interfaceC1200350hEU != null) {
            interfaceC1200350hEU.LLJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 274));
        }
    }
}
