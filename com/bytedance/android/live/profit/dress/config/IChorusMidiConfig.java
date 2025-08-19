package com.bytedance.android.live.profit.dress.config;

import X.C21198917qq;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface IChorusMidiConfig extends FlexModel<IChorusMidiConfig> {
    public static final C21198917qq Companion = C21198917qq.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAdvanScatterDecoA();

    IImageModel getAdvanScatterDecoB();

    IImageModel getBuoyAreaBg();

    IImageModel getBuoyBall();

    IImageModel getBuoyTailing();

    String getScoreColor();

    IImageModel getUnivScatterDecoA();

    IImageModel getUnivScatterDecoB();
}
