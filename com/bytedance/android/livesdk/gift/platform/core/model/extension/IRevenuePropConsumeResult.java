package com.bytedance.android.livesdk.gift.platform.core.model.extension;

import X.C1644720snD;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IRevenuePropConsumeResult extends InterfaceC21248217yn<IPropConsumeResult>, IPropConsumeResult {
    public static final C1644720snD Companion = C1644720snD.LIZ;

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.gift.model.IPropConsumeResult, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getClientGiftSource();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IGift getGift();
}
