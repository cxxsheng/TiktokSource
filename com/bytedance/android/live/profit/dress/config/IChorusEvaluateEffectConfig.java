package com.bytedance.android.live.profit.dress.config;

import X.C21195117qE;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface IChorusEvaluateEffectConfig extends FlexModel<IChorusEvaluateEffectConfig> {
    public static final C21195117qE Companion = C21195117qE.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getGoodIcon();

    IImageModel getNiceIcon();

    IImageModel getPerfectIcon();

    void setGoodIcon(IImageModel iImageModel);

    void setNiceIcon(IImageModel iImageModel);

    void setPerfectIcon(IImageModel iImageModel);
}
