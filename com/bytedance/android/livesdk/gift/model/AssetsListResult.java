package com.bytedance.android.livesdk.gift.model;

import X.C0AKC;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.core.resources.AssetPoolConfig;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface AssetsListResult extends FlexModel<AssetsListResult> {
    public static final C0AKC Companion = C0AKC.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<String, AssetPoolConfig> getAssetPools();

    List<IAssetsModel> getAssets();

    List<Long> getDeleteAssets();

    boolean getEnableEffectListV2();

    IImageTemplate getImageTemplate();

    List<Long> getZipSweepMarkAssets();

    void setAssets(List<? extends IAssetsModel> list);

    void setDeleteAssets(List<Long> list);

    void setEnableEffectListV2(boolean z);

    void setImageTemplate(IImageTemplate iImageTemplate);

    void setZipSweepMarkAssets(List<Long> list);
}
