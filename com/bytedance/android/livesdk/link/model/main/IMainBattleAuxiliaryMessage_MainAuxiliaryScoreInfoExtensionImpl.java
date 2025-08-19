package com.bytedance.android.livesdk.link.model.main;

import X.C07WH;
import X.C0AU6;
import X.C21248617yr;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainBattleAuxiliaryMessage_MainAuxiliaryScoreInfoExtensionImpl extends ModelExtensionBase<IBattleAuxiliaryMessage.AuxiliaryScoreInfo, IMainBattleAuxiliaryMessage.MainAuxiliaryScoreInfo> implements IMainBattleAuxiliaryMessage.MainAuxiliaryScoreInfo, C07WH {
    public final boolean noNeedUpdateScore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainBattleAuxiliaryMessage_MainAuxiliaryScoreInfoExtensionImpl(IBattleAuxiliaryMessage.AuxiliaryScoreInfo flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final String getAnchorScore() {
        return getFlexInstance().getAnchorScore();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final long getAnchorScoreInt() {
        return getFlexInstance().getAnchorScoreInt();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final IImageModel getAuxiliaryImg() {
        return getFlexInstance().getAuxiliaryImg();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final long getAuxiliaryType() {
        return getFlexInstance().getAuxiliaryType();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final long getGiftId() {
        return getFlexInstance().getGiftId();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage.AuxiliaryScoreInfo
    public final long getIndex() {
        return getFlexInstance().getIndex();
    }

    public IMainBattleAuxiliaryMessage_MainAuxiliaryScoreInfoExtensionImpl() {
        this((IBattleAuxiliaryMessage.AuxiliaryScoreInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAuxiliaryMessage.AuxiliaryScoreInfo.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.main.IMainBattleAuxiliaryMessage.MainAuxiliaryScoreInfo
    public boolean getNoNeedUpdateScore() {
        FlexDataNode dataNode = getDataNode();
        IMainBattleAuxiliaryMessage.MainAuxiliaryScoreInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AU6.LIZIZ, Boolean.FALSE)).booleanValue();
    }
}
