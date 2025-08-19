package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import X.C17XT;
import X.C21248617yr;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMainParticipateIncentiveExtensionImpl extends ModelExtensionBase<IFansclubParticipateIncentive, IMainParticipateIncentive> implements IMainParticipateIncentive, C07WH {
    public final String popupData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainParticipateIncentiveExtensionImpl(IFansclubParticipateIncentive flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive
    public final String getAwardUnit() {
        return getFlexInstance().getAwardUnit();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive
    public final Long getGoldCoinsCount() {
        return getFlexInstance().getGoldCoinsCount();
    }

    public IMainParticipateIncentiveExtensionImpl() {
        this((IFansclubParticipateIncentive) ((FlexModel) C21248617yr.LIZLLL(IFansclubParticipateIncentive.class)));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IMainParticipateIncentive
    public String getPopupData() {
        FlexDataNode dataNode = getDataNode();
        IMainParticipateIncentive.Companion.getClass();
        return (String) dataNode.get(C17XT.LIZIZ, null);
    }
}
