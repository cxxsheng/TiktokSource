package com.bytedance.android.live.broadcast.preview.toolbar;

import X.C1441490nVQ;
import X.C2238741Cd3;
import Y.AComparatorS57S0000000_3;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewDouplusToolbarItem extends C1441490nVQ {
    public final HashMap<String, Boolean> M;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIIJ(RecyclerView.ViewHolder holder) {
        List<CommonBubble> bubble;
        String subItemName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList arrayList = new ArrayList();
        ItemBubbleInfo itemBubbleInfo = this.h.f5578t;
        if (itemBubbleInfo != null && (bubble = itemBubbleInfo.getBubble()) != null) {
            for (CommonBubble commonBubble : bubble) {
                if (commonBubble != null) {
                    subItemName = commonBubble.getSubItemName();
                } else {
                    subItemName = null;
                }
                if (Intrinsics.areEqual(subItemName, this.F)) {
                    arrayList.add(commonBubble);
                }
            }
        }
        Boolean bool = this.M.get(this.F);
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) && (!arrayList.isEmpty())) {
            this.M.put(this.F, bool2);
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS57S0000000_3(2));
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C2238741Cd3.LIZ(itemView, new ALambdaS528S0200000_3(listSortedWith, (List<CommonBubble>) holder, (RecyclerView.ViewHolder) 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewDouplusToolbarItem(RoomCreateInfo.ConfigItem config, IPreviewWidget iPreviewWidget) {
        super(config, iPreviewWidget);
        Intrinsics.checkNotNullParameter(config, "config");
        this.M = new HashMap<>();
    }
}
