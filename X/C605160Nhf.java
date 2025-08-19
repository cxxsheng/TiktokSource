package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.presenter.baseinf.EventTags;
import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.view.ECTagListView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nhf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605160Nhf extends ViewOnClickListenerC605620NiP {
    public ViewOnLayoutChangeListenerC605220Nhl i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C605160Nhf(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Nhl, android.view.View$OnLayoutChangeListener] */
    @Override // X.ViewOnClickListenerC605620NiP, X.AbstractC605140Nhd
    public final void LLJL(final StoreV2ProductItemVO storeV2ProductItemVO) {
        ECTagListDTO eCTagListDTO;
        if (storeV2ProductItemVO != null) {
            final ECTagListView eCTagListView = (ECTagListView) C0NMO.LIZ(getQuery().find(R.id.y7s));
            View view = getQuery().find(R.id.y7r).view();
            Map<String, ECTagListDTO> map = storeV2ProductItemVO.f5325J;
            if (map != null && (eCTagListDTO = map.get("recommend_info")) != null) {
                if (eCTagListView != 0) {
                    eCTagListView.setVisibility(0);
                }
                view.setVisibility(8);
                if (eCTagListView != 0) {
                    eCTagListView.LIZ(eCTagListDTO, null, null, null, this.a.LJIIJ(), null);
                    ?? r0 = new View.OnLayoutChangeListener() { // from class: X.0Nhl
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            List<ECTagContainerDTO> listEmptyList;
                            eCTagListView.removeOnLayoutChangeListener(this.i);
                            ECTagListView eCTagListView2 = eCTagListView;
                            if (eCTagListView2 == null || (listEmptyList = eCTagListView2.getVisibleTagList()) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            this.c.LIZ(storeV2ProductItemVO, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), C605180Nhh.LIZIZ(listEmptyList), C605180Nhh.LIZ(listEmptyList), EventTags.RECOMMEND_INFO);
                        }
                    };
                    this.i = r0;
                    eCTagListView.addOnLayoutChangeListener(r0);
                    return;
                }
            } else if (eCTagListView != 0) {
                eCTagListView.setVisibility(8);
            }
            this.c.LIZ(storeV2ProductItemVO, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), EventTags.RECOMMEND_INFO);
            LLJLILLLLZIIL(storeV2ProductItemVO);
        }
    }
}
