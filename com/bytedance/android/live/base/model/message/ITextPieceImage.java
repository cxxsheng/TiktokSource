package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface ITextPieceImage extends FlexModel<ITextPieceImage> {

    public enum ExtraOpt {
        NONE,
        OTHER
    }

    public enum ResourceType {
        Local,
        NetWork
    }

    public enum ScaleType {
        DEFAULT,
        FIT_Y,
        FIT_TEXT_SIZE,
        FIT_TEXT_SIZE_CENTER_CANVAS
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ITextPieceImage doClone();

    boolean getEnableTextWhenFailed();

    ExtraOpt getExtraOpt();

    int getHeight();

    IImageModel getImageModel();

    int getLocalResId();

    ResourceType getResourceType();

    ScaleType getScaleType();

    float getScaleX();

    float getScaleY();

    float getScalingRate();

    int getWidth();

    boolean isNeedExtraSpace();

    void setEnableTextWhenFailed(boolean z);

    void setExtraOpt(ExtraOpt extraOpt);

    void setHeight(int i);

    void setImageModel(IImageModel iImageModel);

    void setLocalResId(int i);

    void setNeedExtraSpace(boolean z);

    void setResourceType(ResourceType resourceType);

    void setScaleType(ScaleType scaleType);

    void setScaleX(float f);

    void setScaleY(float f);

    void setScalingRate(float f);

    void setWidth(int i);
}
