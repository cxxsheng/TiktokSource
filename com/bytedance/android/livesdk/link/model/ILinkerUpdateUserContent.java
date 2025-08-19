package com.bytedance.android.livesdk.link.model;

import X.C0AUZ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerUpdateUserContent extends FlexModel<ILinkerUpdateUserContent> {
    public static final C0AUZ Companion = C0AUZ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getExtra();

    String getFromUid();

    List<IAnchorLinkUser> getLinkUsers();

    Map<Long, IRoomLinkerContent> getLinkerContentMap();

    String getToUid();

    Map<String, String> getUpdateInfo();

    long getVersion();
}
