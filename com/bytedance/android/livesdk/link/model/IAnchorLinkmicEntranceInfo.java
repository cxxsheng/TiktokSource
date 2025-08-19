package com.bytedance.android.livesdk.link.model;

import X.C2584409xn;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorLinkmicEntranceInfo extends FlexModel<IAnchorLinkmicEntranceInfo> {
    public static final C2584409xn Companion = C2584409xn.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAnchorIcon();

    IImageModel getIcon();

    Map<Long, ILeadInfo> getLeadBubbleMap();

    String getLeadPkFreqKey();

    IImageModel getLeadPkImage();

    IImageModel getLink2PkImage();

    int getPanelType();

    IImageModel getPk2LinkImage();

    IImageModel getPkIcon();

    String getText();

    String getWordType();
}
