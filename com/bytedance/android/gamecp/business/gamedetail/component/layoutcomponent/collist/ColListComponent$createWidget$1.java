package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist;

import X.C19660911pM;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public /* synthetic */ class ColListComponent$createWidget$1 extends FunctionReferenceImpl implements Function2<Integer, SVEAdapter<DetailPageViewItemProps, ?>, RecyclerViewItemWidget<? extends DetailPageViewItemProps>> {
    public ColListComponent$createWidget$1(Object obj) {
        super(2, obj, C19660911pM.class, "createWidget", "createWidget(ILcom/bytedance/ies/sve_list/SVEAdapter;)Lcom/bytedance/ies/sve_list/RecyclerViewItemWidget;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ RecyclerViewItemWidget<? extends DetailPageViewItemProps> invoke(Integer num, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter) {
        return invoke(num.intValue(), sVEAdapter);
    }

    public final RecyclerViewItemWidget<? extends DetailPageViewItemProps> invoke(int i, SVEAdapter<DetailPageViewItemProps, ?> p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ((C19660911pM) this.receiver).LIZLLL(i, p1);
    }
}
