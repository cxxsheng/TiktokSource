package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore;

import X.C19636411lP;
import X.C19638011lf;
import X.C19664911q0;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BottomLoadingComponent extends GameDetailComponent<C19636411lP> {
    public BottomLoadingComponent() {
        super("col_list_bottom_loading");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        return new C19636411lP(Boolean.TRUE, (C19638011lf) null, 0, (String) null, 30);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19636411lP> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19636411lP>, Unit> function1) {
        return new BottomLoadingWidget(new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 146));
    }
}
