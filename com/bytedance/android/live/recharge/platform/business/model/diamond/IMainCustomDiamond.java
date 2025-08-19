package com.bytedance.android.live.recharge.platform.business.model.diamond;

import X.C21173517mk;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IMainCustomDiamond extends InterfaceC21248217yn<ICustomDiamond>, ICustomDiamond {
    public static final C21173517mk Companion = C21173517mk.LIZ;

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IImageModel getIconImage();
}
