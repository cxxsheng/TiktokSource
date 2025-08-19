package com.bytedance.android.live.profit.dress.config;

import X.C21197117qY;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IRolePropConfig extends FlexModel<IRolePropConfig> {
    public static final C21197117qY Companion = C21197117qY.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAllowListId();

    String getBloodBarStyleWebp();

    List<Integer> getEffectScenes();

    boolean getGlobalValid();

    String getMvpEmojiDecorationId();

    String getMvpEmojiDecorationImg();

    List<Integer> getPlayType();

    Map<Long, IPropConfig> getPlayerProp();

    Map<Long, IPlayerDecoration> getTeamPlayerProp();

    List<Long> getTopic();

    void setMvpEmojiDecorationImg(String str);
}
