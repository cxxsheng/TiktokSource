package com.bytedance.android.livesdk.link.model;

import X.C0AVI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IUpGradeResult extends FlexModel<IUpGradeResult> {
    public static final C0AVI Companion = C0AVI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAfterGradeDesc();

    IImageModel getBeforeGradeImg();

    IImageModel getDescBgImg();

    IImageModel getGradeImg();

    String getPreGradeDesc();

    IImageModel getUpgradeImg();

    String getUpradeDesc();
}
