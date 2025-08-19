package com.bytedance.android.live.core.resources;

import X.C0AL2;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface AnchorGuide extends FlexModel<AnchorGuide> {
    public static final C0AL2 Companion = C0AL2.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getImageMaxShowTimes();

    IImageModel getPictureImageModel();

    IImageModel getTextImageModel();

    int getTextMaxShowTimes();

    void setImageMaxShowTimes(int i);

    void setPictureImageModel(IImageModel iImageModel);

    void setTextImageModel(IImageModel iImageModel);

    void setTextMaxShowTimes(int i);
}
