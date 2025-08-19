package com.bytedance.android.livesdk.link.model;

import X.C0AWK;
import X.InterfaceC20984416xL;
import X.InterfaceC20984616xN;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IRecommendAutoMatchInfo extends FlexModel<IRecommendAutoMatchInfo>, InterfaceC20984416xL {
    public static final C0AWK Companion = C0AWK.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getAccelerateLimit();

    @Override // X.InterfaceC20984416xL
    /* synthetic */ InterfaceC20984616xN getConfig();

    @Override // X.InterfaceC20984416xL
    IRecommendAutoMatchInfoConfig getConfig();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getDefaultWaitLimit();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ String getMainTitle();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ String getSubTitle();

    @Override // X.InterfaceC20983916xG
    /* synthetic */ long getWaitSec();

    IText get_matchText();

    IText get_newAnchorMatchText();

    /* synthetic */ void setAccelerateLimit(long j);

    void setConfig(IRecommendAutoMatchInfoConfig iRecommendAutoMatchInfoConfig);

    /* synthetic */ void setDefaultWaitLimit(long j);

    /* synthetic */ void setMainTitle(String str);

    /* synthetic */ void setSubTitle(String str);

    @Override // X.InterfaceC20983916xG
    /* synthetic */ void setWaitSec(long j);

    void set_matchText(IText iText);

    void set_newAnchorMatchText(IText iText);
}
