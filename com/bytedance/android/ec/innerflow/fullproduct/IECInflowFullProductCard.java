package com.bytedance.android.ec.innerflow.fullproduct;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IECInflowFullProductCard {
    void bindProductCardData(int i, Fragment fragment, Fragment fragment2, String str, String str2, Map<String, String> map);

    ViewGroup getProductCard();

    void productCardSelected();

    void productCardUnSelected();

    void setCardTranslationY(int i);

    void setCartView(View view);

    void setProductCardHeightAndStatus(int i, boolean z);
}
