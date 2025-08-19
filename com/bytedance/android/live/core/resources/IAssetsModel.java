package com.bytedance.android.live.core.resources;

import X.C0AKR;
import X.C179W;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IAssetsModel extends FlexModel<IAssetsModel> {
    public static final C179W Companion = C179W.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    AssetCleanStrategy getCleanStrategy();

    String getDescribe();

    int getDownloadType();

    /* synthetic */ ResourceH265Model getH265ResourceModel();

    /* synthetic */ ResourceH265SuperModel getH265SuperResourceModel();

    long getId();

    String getLokiExtra();

    C0AKR getLokiExtraModel();

    String getLynxSchema();

    String getMD5();

    List<String> getModelRequirements();

    /* synthetic */ long getModifyVersion();

    String getName();

    ResourceModel getResourceModel();

    int getResourceType();

    String getResourceUri();

    long getSize();

    boolean isHighCostAsset();

    void setCdnDomainOpt(boolean z);

    void setDescribe(String str);

    void setDownloadType(int i);

    /* synthetic */ void setH265ResourceModel(ResourceH265Model resourceH265Model);

    /* synthetic */ void setH265SuperResourceModel(ResourceH265SuperModel resourceH265SuperModel);

    void setId(long j);

    void setLokiExtra(String str);

    void setLokiExtraModel(C0AKR c0akr);

    void setLynxSchema(String str);

    void setMD5(String str);

    /* synthetic */ void setModifyVersion(long j);

    void setName(String str);

    void setResourceModel(ResourceModel resourceModel);

    void setResourceType(int i);

    void setResourceUri(String str);

    void setSize(long j);
}
