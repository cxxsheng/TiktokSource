package com.bytedance.android.live.liveinteract.model.main;

import X.C0A5M;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainListUserExtra extends InterfaceC21248217yn<IListUserExtraBridge>, IListUserExtraBridge {
    public static final C0A5M Companion = C0A5M.LIZ;

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    List<Long> getRankUserIds();
}
