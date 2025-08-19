package com.bytedance.android.live.profit.vip;

import X.C0AY9;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainEmoji extends InterfaceC21248217yn<IEmoji>, IEmoji {
    public static final C0AY9 Companion = C0AY9.LIZ;

    @Override // com.bytedance.android.live.profit.vip.IEmoji, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.profit.vip.IEmoji, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getCanDelTime();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getRejectReason();

    int getStatus();

    long getType();
}
