package com.bytedance.android.live.profit.dress.config;

import X.C21200517r6;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IOpenAssetConfig extends FlexModel<IOpenAssetConfig> {
    public static final C21200517r6 Companion = C21200517r6.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAlignType();

    long getAssetId();

    String getAvatarBorderDressId();

    String getExtra();

    long getPrice();

    String getSchema();

    IText getTemplateText();

    long getTextHeight();

    long getTextWidth();
}
