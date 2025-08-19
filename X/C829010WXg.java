package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C829010WXg extends BaseSideBarCellComponent {
    public InterfaceC828980WXd<C829490WZc> p;
    public Map<String, ViewGroup> q;
    public C829020WXh r;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        C1BN0 mPFTabChangeAbility;
        C829020WXh c829020WXh = this.r;
        if (c829020WXh != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.zM0(c829020WXh, "root");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C829010WXg(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    public InterfaceC828980WXd LJJJJL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_ui_type", "");
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        return homeSideBarServiceProxy.createTemplateCellView(string, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Object obj = this.p;
        if (obj != null) {
            if (!(obj instanceof View)) {
                return null;
            }
            return (View) obj;
        }
        InterfaceC828980WXd<C829490WZc> interfaceC828980WXdLJJJJL = LJJJJL(bundle);
        this.p = interfaceC828980WXdLJJJJL;
        if (!(interfaceC828980WXdLJJJJL instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdLJJJJL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0WXh] */
    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJJIJ(android.view.ViewGroup r7, android.os.Bundle r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r9) {
        /*
            r6 = this;
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0WXd<X.0WZc> r4 = r6.p
            r5 = 0
            if (r4 == 0) goto L5f
            boolean r0 = r4 instanceof android.view.View
            if (r0 == 0) goto L87
            android.view.View r4 = (android.view.View) r4
        L10:
            if (r4 == 0) goto L87
            X.0WXc r3 = new X.0WXc
            X.0XFl r0 = r6.a
            r3.<init>(r0)
            java.lang.String r0 = "module_support_tabs"
            java.util.ArrayList r1 = r8.getStringArrayList(r0)
            java.util.Map<java.lang.String, android.view.ViewGroup> r0 = r6.q
            if (r0 != 0) goto L2a
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r6.q = r0
        L2a:
            if (r1 == 0) goto L6c
            java.util.Iterator r2 = r1.iterator()
        L30:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r2.next()
            java.util.Map<java.lang.String, android.view.ViewGroup> r0 = r6.q
            if (r0 == 0) goto L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.put(r1, r3)
        L44:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.currentShowTab()
            if (r0 != 0) goto L52
        L50:
            java.lang.String r0 = ""
        L52:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L30
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIZ(r4)
            r3.addView(r4)
            goto L30
        L5f:
            X.0WXd r4 = r6.LJJJJL(r8)
            r6.p = r4
            boolean r0 = r4 instanceof android.view.View
            if (r0 == 0) goto L87
            android.view.View r4 = (android.view.View) r4
            goto L10
        L6c:
            X.0WXh r0 = r6.r
            if (r0 != 0) goto L77
            X.0WXh r0 = new X.0WXh
            r0.<init>()
            r6.r = r0
        L77:
            X.0WXh r2 = r6.r
            if (r2 == 0) goto L86
            X.1BN0 r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getMPFTabChangeAbility(r5)
            if (r1 == 0) goto L86
            java.lang.String r0 = "root"
            r1.yV(r2, r0)
        L86:
            return r3
        L87:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C829010WXg.LJJIJ(android.view.ViewGroup, android.os.Bundle, java.util.Map):android.view.View");
    }
}
