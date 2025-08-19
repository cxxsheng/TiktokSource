package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C1895200zJD;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes32.dex */
public interface IInteractEmojiAnim extends FlexModel<IInteractEmojiAnim> {
    public static final C1895200zJD Companion = new Object() { // from class: X.0zJD
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel dynamicImage();

    IImageModel extraDynamicImage();

    long getDuration();

    IImageModel getDynamicImage();

    long getExtraDuration();

    IImageModel getExtraDynamicImage();

    int getLevel();

    long getOffset();

    int getOffsetStart();

    boolean getReshape();

    Long getReshapeStart();

    List<IImageModel> getResources();

    long getSizeScale();

    String getSoundUrl();

    long getStart();

    int getTimeOffset();

    int getType();

    int getX();

    int getY();

    boolean isExtraValid();

    boolean isValid();

    <T extends IImageModel> List<T> resources();

    void setDuration(long j);

    void setExtraDuration(long j);

    void setLevel(int i);

    void setOffset(long j);

    void setOffsetStart(int i);

    void setReshape(boolean z);

    void setReshapeStart(Long l);

    void setSizeScale(long j);

    void setSoundUrl(String str);

    void setStart(long j);

    void setTimeOffset(int i);

    void setType(int i);

    void setX(int i);

    void setY(int i);
}
