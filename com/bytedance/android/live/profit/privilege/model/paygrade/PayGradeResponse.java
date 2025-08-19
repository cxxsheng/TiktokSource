package com.bytedance.android.live.profit.privilege.model.paygrade;

import X.C21208217sL;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface PayGradeResponse extends FlexModel<PayGradeResponse> {
    public static final C21208217sL Companion = C21208217sL.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IGradeBuffInfo getBuffInfo();

    int getDescribeType();

    Map<String, String> getExtra();

    String getGradeDescribe();

    boolean getGradeDescribeShining();

    long getLevel();

    IImageModel getNewImIconWithLevel();

    IImageModel getNewLiveIcon();

    long getScore();

    long getThisGradeMaxDiamond();

    long getThisGradeMinDiamond();
}
