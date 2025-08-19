package com.bytedance.android.ec.innerflow.di;

import X.InterfaceC8312036l;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.innerflow.fullproduct.IECInflowFullProductCard;

/* loaded from: classes12.dex */
public interface IECInnerFlowService {
    InterfaceC8312036l LIZ(Fragment fragment, FragmentManager fragmentManager);

    View getECInflowCartView(Context context);

    IECInflowFullProductCard getECInflowFullProductCard(Context context);

    IECInnerFlowDetailService getIECInnerFlowDetailService();
}
