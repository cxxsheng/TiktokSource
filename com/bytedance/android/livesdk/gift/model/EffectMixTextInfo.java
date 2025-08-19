package com.bytedance.android.livesdk.gift.model;

import X.C1639010se0;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface EffectMixTextInfo extends FlexModel<EffectMixTextInfo> {
    public static final C1639010se0 Companion = C1639010se0.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getContent();

    String getFontColor();

    Long getFontSize();

    String getPlaceholderKey();

    void setContent(String str);

    void setFontColor(String str);

    void setFontSize(Long l);

    void setPlaceholderKey(String str);
}
