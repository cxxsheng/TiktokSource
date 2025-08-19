package com.bytedance.android.live.wallet.model.queryorder;

import X.C0A4Y;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainQueryOrderExtra extends InterfaceC21248217yn<IQueryOrderExtra>, IQueryOrderExtra {
    public static final C0A4Y Companion = C0A4Y.LIZ;

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getSuccessToastMsg();
}
