package com.bytedance.android.livesdk.gift.model;

import X.C0AOI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface TrayPreEffect extends FlexModel<TrayPreEffect> {
    public static final C0AOI Companion = C0AOI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getExtra();

    long getPreDuration();

    IImageModel getPreEffectImg();

    int getPreEffectSource();

    String getPreSchema();

    IImageModel getTrayRipple();

    long getTrayStartTime();

    void setExtra(String str);

    void setPreDuration(long j);

    void setPreEffectImg(IImageModel iImageModel);

    void setPreEffectSource(int i);

    void setPreSchema(String str);

    void setTrayRipple(IImageModel iImageModel);

    void setTrayStartTime(long j);
}
