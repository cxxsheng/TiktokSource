package com.bytedance.android.livesdk.link.model;

import X.C0AUM;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPkResult extends FlexModel<IPkResult> {
    public static final C0AUM Companion = C0AUM.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<IPKResultPointsDescription> getDescriptions();

    IImageModel getEnergyImg();

    IImageModel getResultImg();

    String getResultStr();

    void setEnergyImg(IImageModel iImageModel);

    void setResultImg(IImageModel iImageModel);

    void setResultStr(String str);
}
