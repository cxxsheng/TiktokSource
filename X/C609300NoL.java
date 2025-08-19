package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.product.presenter.element.source.ECWindowProductCardSourceInfoElementPresenter;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609300NoL extends ECWindowProductCardSourceInfoElementPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C609300NoL(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.bytedance.android.ec.window.base.product.presenter.element.source.ECWindowProductCardSourceInfoElementPresenter, X.AbstractC609120No3
    public final void LLJJL(WindowV2ProductItemVO windowV2ProductItemVO) {
        C606080Nj9 c606080Nj9;
        if (windowV2ProductItemVO != null && (c606080Nj9 = windowV2ProductItemVO.C) != null) {
            C605410Ni4<String> c605410Ni4 = C608240Nmd.LIZ;
            if (Intrinsics.areEqual(c606080Nj9.LIZ(C608240Nmd.LJIILLIIL), Boolean.TRUE)) {
                getQuery().find(R.id.store_product_card_source_wrapper).gone();
                return;
            }
        }
        super.LLJJL(windowV2ProductItemVO);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[PHI: r0
      0x0094: PHI (r0v16 java.lang.Object) = (r0v9 java.lang.Object), (r0v18 java.lang.Object) binds: [B:46:0x00c5, B:33:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.ec.window.base.product.presenter.element.source.ECWindowProductCardSourceInfoElementPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r7) {
        /*
            r6 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            r3 = 1
            java.lang.String r2 = "ecom_window_show_store_logo"
            if (r0 == 0) goto L7c
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L4a
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L4a
        L2b:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
        L2f:
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            if (r0 != r3) goto Lc9
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r6.getQuery()
            r0 = 2131403809(0x7f0aa421, float:1.8428567E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r0 = r0.view()
            X.C0DU9.LJII(r0, r5)
            return
        L4a:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto L68
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L62
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L63
        L62:
            r0 = r4
        L63:
            java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2b
        L68:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L2b
        L7a:
            r0 = r4
            goto L2b
        L7c:
            com.bytedance.android.ec.base.service.ECServiceManager r1 = com.bytedance.android.ec.base.service.ECServiceManager.INSTANCE
            java.lang.Class<com.bytedance.android.shopping.api.host.IEShoppingHostService> r0 = com.bytedance.android.shopping.api.host.IEShoppingHostService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.shopping.api.host.IEShoppingHostService r0 = (com.bytedance.android.shopping.api.host.IEShoppingHostService) r0
            if (r0 == 0) goto L96
            com.bytedance.android.shopping.api.host.IECABHostService r0 = r0.getIECHostABService()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.getRawValue(r2)
            if (r0 == 0) goto L96
        L94:
            r4 = r0
            goto L2f
        L96:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()
            if (r0 == 0) goto Lb5
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto Laf
        Lae:
            r0 = r4
        Laf:
            java.lang.Object r4 = com.bytedance.android.ec.ab.opt.OptSettingManager.getHostSettings(r2, r0, r4)
            goto L2f
        Lb5:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r0.getValue(r2, r4, r3)
            if (r0 != 0) goto L94
            goto L2f
        Lc9:
            super.LLJLIL(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C609300NoL.LLJLIL(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO):void");
    }
}
