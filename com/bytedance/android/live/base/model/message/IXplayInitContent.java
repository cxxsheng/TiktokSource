package com.bytedance.android.live.base.model.message;

import X.C648020PNd;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface IXplayInitContent extends FlexModel<IXplayInitContent> {
    public static final C648020PNd Companion = new Object() { // from class: X.0PNd
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getChannel();

    String getGameId();

    IXplayHamletAvatarInitContent getHamletAvatarInit();

    String getInitParam();

    long getInitType();

    String getRtcAppId();

    String getVideoSimulcast();

    long getVideoSimulcastIndex();

    void setInitParam(String str);
}
