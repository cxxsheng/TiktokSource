package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.homepage.tab.ui.inflate.HomeBottomTabNitaView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208731BPw implements NitaViewFactory {
    public static final C2208731BPw LIZ = new C2208731BPw();

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        return NitaViewFactory.DefaultImpls.name(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.homepage.ui.view.MainTab LIZJ(android.content.Context r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "tabId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r3 = X.C2208711BPu.LIZJ(r3)
            r0 = 0
            com.ss.android.ugc.aweme.im.service.IIMCoreService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService.createIIMCoreServicebyMonsterPlugin(r0)
            android.content.Context r2 = r0.wrapZoomContext(r2)
            int r0 = r3.hashCode()
            switch(r0) {
                case -572154146: goto L76;
                case 356388102: goto L62;
                case 482617583: goto L4e;
                case 2006143391: goto L32;
                default: goto L1e;
            }
        L1e:
            X.1BVs r1 = new X.1BVs
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = 1
            r1.<init>(r2, r3, r0)
        L27:
            java.lang.String r0 = "tab"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1BPy r0 = X.InterfaceC2208741BPx.LIZ
            r0.getClass()
            return r1
        L32:
            java.lang.String r0 = "AI_SEARCH"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.hubble.api.service.IHubbleService> r0 = com.ss.android.ugc.aweme.hubble.api.service.IHubbleService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.hubble.api.service.IHubbleService r0 = (com.ss.android.ugc.aweme.hubble.api.service.IHubbleService) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            X.1BVs r1 = r0.LJ()
            goto L27
        L4e:
            java.lang.String r0 = "PUBLISH"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService r0 = com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl.LJJJJZI()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton r1 = r0.LJJIFFI(r2)
            goto L27
        L62:
            java.lang.String r0 = "homepage_shopping_cart"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility r0 = com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl.LJJIJIIJIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            X.1BVs r1 = r0.LJIIJJI(r2, r3)
            goto L27
        L76:
            java.lang.String r0 = "LEGOU_TASK_PAGE"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1e
            com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility r0 = com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl.LJJIJIIJIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            X.1BVs r1 = r0.LJJIIJ(r2, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2208731BPw.LIZJ(android.content.Context, java.lang.String):com.ss.android.ugc.aweme.homepage.ui.view.MainTab");
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup parent, int i) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        HomeBottomTabNitaView homeBottomTabNitaView = (HomeBottomTabNitaView) Nita.INSTANCE.getNitaView("HomeBottomTabNitaView");
        Context context2 = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).wrapZoomContext(context);
        Intrinsics.checkNotNull(context2);
        homeBottomTabNitaView.getClass();
        Intrinsics.checkNotNullParameter(context2, "context");
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        for (String str : C2208461BOv.LIZIZ().LIZJ()) {
            C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
            C1BNJ c1bnjLJIIL = C2208461BOv.LIZIZ().LJIIL(str);
            if (c1bnjLJIIL != null) {
                strLIZLLL = c1bnjLJIIL.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = c1bnjLJIIL.LJFF();
                } else {
                    ((ConcurrentHashMap) homeBottomTabNitaView.a.getValue()).put(strLIZLLL, LIZJ(context2, strLIZLLL));
                }
            } else {
                strLIZLLL = null;
            }
            Intrinsics.checkNotNull(strLIZLLL);
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            ((ConcurrentHashMap) homeBottomTabNitaView.a.getValue()).put(strLIZLLL, LIZJ(context2, strLIZLLL));
        }
        return new View(context);
    }
}
