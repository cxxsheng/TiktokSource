package com.bytedance.android.livesdk.link.model;

import X.C2584309xm;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorBottomToolbarExt extends InterfaceC21248217yn<IAnchorBottomToolbar>, IAnchorBottomToolbar {
    public static final C2584309xm Companion = C2584309xm.LIZ;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorLinkmicEntranceInfo getAnchorLinkmicentrance();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
