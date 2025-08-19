package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;
import java.util.Map;

/* loaded from: classes27.dex */
public interface INotifyEffectMessage extends IBaseLiveMessage {
    IBackground getBackground();

    Map<String, String> getBuriedPoint();

    CombinedText getCombinedText();

    IDynamicConfig getDynamicConfig();

    List<IImageModel> getIconList();

    ISceneConfig getSceneConfig();

    long getScenePriority();

    long getShowTime();

    boolean getSupportLandscape();

    IText getText();

    void setBuriedPoint(Map<String, String> map);

    void setShowTime(long j);

    void setSupportLandscape(boolean z);
}
