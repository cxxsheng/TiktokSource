package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AK1;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface DelegateSettingData extends FlexModel<DelegateSettingData> {
    public static final C0AK1 Companion = C0AK1.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getEnableDelegate();

    String getPrompt();

    boolean getShowPanel();

    Integer getStatus();

    IImageModel getTagImageUrl();

    void setEnableDelegate(boolean z);

    void setPrompt(String str);

    void setShowPanel(boolean z);

    void setStatus(Integer num);

    void setTagImageUrl(IImageModel iImageModel);
}
