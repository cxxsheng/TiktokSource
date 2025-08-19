package com.bytedance.android.livesdk.link.model.main;

import X.C0AUJ;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainBanUser extends InterfaceC21248217yn<IBanUser>, IBanUser {
    public static final C0AUJ Companion = C0AUJ.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.IBanUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.IBanUser, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();
}
