package com.bytedance.android.livesdk.link.model;

import X.C0AE2;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IVoteSetting extends FlexModel<IVoteSetting> {
    public static final C0AE2 Companion = C0AE2.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ long getDurationTime();

    /* synthetic */ String getVoteDes();

    /* synthetic */ long getVoteType();

    /* synthetic */ void setDurationTime(long j);

    /* synthetic */ void setVoteDes(String str);

    /* synthetic */ void setVoteType(long j);
}
