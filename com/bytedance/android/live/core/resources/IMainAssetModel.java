package com.bytedance.android.live.core.resources;

import X.C0AL3;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainAssetModel extends InterfaceC21248217yn<IAssetsModel>, IAssetsModel {
    public static final C0AL3 Companion = C0AL3.LIZ;

    @Override // com.bytedance.android.live.core.resources.IAssetsModel, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.core.resources.IAssetsModel, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ AnchorGuide getAnchorGuide();

    /* synthetic */ int getAssetSource();

    /* synthetic */ long getExpireTime();

    /* synthetic */ boolean getFaceResourceRepelHighSticker();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ ResourceH265Model getH265ResourceModel();

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ ResourceH265SuperModel getH265SuperResourceModel();

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ long getModifyVersion();

    /* synthetic */ boolean isTest();

    /* synthetic */ void setAssetSource(int i);

    /* synthetic */ void setExpireTime(long j);

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ void setH265ResourceModel(ResourceH265Model resourceH265Model);

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ void setH265SuperResourceModel(ResourceH265SuperModel resourceH265SuperModel);

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    /* synthetic */ void setModifyVersion(long j);
}
