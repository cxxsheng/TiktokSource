package com.bytedance.android.live.base.model.message;

import X.C2381871I5u;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes49.dex */
public interface IChannelLinkerPermitContent extends FlexModel<IChannelLinkerPermitContent> {
    public static final C2381871I5u Companion = new Object() { // from class: X.1I5u
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getApplicantUserId();

    String getApplicantUserIdString();

    long getApproverUserId();

    int getPermitResult();

    String getPrompt();
}
