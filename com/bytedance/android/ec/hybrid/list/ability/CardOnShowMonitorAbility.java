package com.bytedance.android.ec.hybrid.list.ability;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public interface CardOnShowMonitorAbility extends IAbility {
    void DM(BaseViewHolder baseViewHolder, ECHybridListItemVO eCHybridListItemVO, int i, int i2, int i3, boolean z);

    void HC(BaseViewHolder baseViewHolder, int i, List<String> list, Map<String, ? extends Object> map);
}
