package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.AbstractC21109717cS;
import X.C21109117cM;
import X.C21111217ch;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import android.view.ViewGroup;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public final class GiftTopicVerticalPageItem extends AbstractC21109717cS<TopicPagerListData> {
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<TopicPagerListData, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        c21109117cM.LIZ(AFLambdaS458S0000000_43.get$arr$(52), new ALambdaS980S0100000_43(this, 55), this.LJJIII, new ALambdaS916S0100000_32(this, 320));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        TopicPagerListData state = (TopicPagerListData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<TopicPagerListData, Boolean> visibility = state.getVisibility();
        Object objLIZ = c21111217ch.LIZJ.LIZ(visibility);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(visibility);
            if (((Boolean) objLIZ).booleanValue()) {
                this.LJIIJ.setVisibility(0);
            } else {
                this.LJIIJ.setVisibility(8);
            }
        }
        InterfaceC21118117do<TopicPagerListData, ItemListData> itemDataList = state.getItemDataList();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(itemDataList);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemDataList);
            if (((List) objLIZ2).isEmpty()) {
                LJIJI();
            } else {
                LJIJJLI();
            }
        }
        InterfaceC21118517ds<TopicPagerListData, Integer> topicId = state.getTopicId();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(topicId);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(topicId);
            long jIntValue = ((Number) objLIZ3).intValue();
            long j = this.LJJIIZI;
            if (jIntValue != j) {
                this.LJJIJ.put(Long.valueOf(j), new IntRange(-1, -1));
            }
            this.LJJIIZI = jIntValue;
        }
        InterfaceC21118517ds<TopicPagerListData, Integer> tabType = state.getTabType();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(tabType);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(tabType);
            int iIntValue = ((Number) objLIZ4).intValue();
            LJIJJ(iIntValue);
            this.LJIILJJIL = iIntValue;
        }
        InterfaceC21118517ds<TopicPagerListData, Boolean> hasMoreData = state.getHasMoreData();
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(hasMoreData);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(hasMoreData);
            this.LJIILL = ((Boolean) objLIZ5).booleanValue();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftTopicVerticalPageItem(int i, int i2, ViewGroup parent, Function0 animationFun) {
        super(i, i2, parent, animationFun);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(animationFun, "animationFun");
    }
}
