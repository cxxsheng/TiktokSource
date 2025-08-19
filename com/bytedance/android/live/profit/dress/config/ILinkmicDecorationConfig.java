package com.bytedance.android.live.profit.dress.config;

import X.C21198117qi;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkmicDecorationConfig extends FlexModel<ILinkmicDecorationConfig> {
    public static final C21198117qi Companion = C21198117qi.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBeautyEffectId();

    IImageModel getHonorIcon();

    String getLinkmicDynamicEffect();

    String getLinkmicStaticEffect();

    String getName();

    List<Integer> getPlayType();

    String getPlayValueIcon();

    boolean getShowFlymicEffect();

    ILinkmicPlayModeStarWishConfig getStarWishConfig();

    String getValueBgColor();

    String getValueNumberColor();
}
