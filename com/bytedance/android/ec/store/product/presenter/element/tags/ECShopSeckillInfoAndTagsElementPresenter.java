package com.bytedance.android.ec.store.product.presenter.element.tags;

import X.AbstractC605140Nhd;
import X.C605700NiX;
import X.C606060Nj7;
import X.InterfaceC605660NiT;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.commerce.base.view.ViewKt;
import com.google.android.material.internal.FlowLayout;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ECShopSeckillInfoAndTagsElementPresenter extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener, InterfaceC605660NiT {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C606060Nj7 c606060Nj7;
        super.onUnBind();
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.y7y).view();
        List<View> children = ViewKt.getChildren(viewGroup);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        for (View view : children) {
            if ((view instanceof C606060Nj7) && (c606060Nj7 = (C606060Nj7) view) != null) {
                View tagView = c606060Nj7.getTagView();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c606060Nj7);
                C605700NiX c605700NiXLJFF = this.a.LJFF();
                if (c605700NiXLJFF != null) {
                    Class<?> cls = tagView.getClass();
                    Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<android.view.View>");
                    c605700NiXLJFF.LIZIZ(tagView, cls);
                }
            }
        }
    }

    @Override // X.AbstractC605140Nhd
    public void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        if (storeV2ProductItemVO != null) {
            LLJLILLLLZIIL(storeV2ProductItemVO);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopSeckillInfoAndTagsElementPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01e1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(final com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO r28) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenter.LLJLILLLLZIIL(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO):void");
    }

    @Override // X.InterfaceC605660NiT
    public final boolean LJIL(View view, FlowLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (view != null && (view instanceof C606060Nj7)) {
            C606060Nj7 c606060Nj7 = (C606060Nj7) view;
            if (c606060Nj7.getChildCount() != 0) {
                this.b.LIZ(c606060Nj7.getTagView());
                return true;
            }
        }
        return false;
    }
}
