package X;

import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUiConfigData;

/* renamed from: X.1IUR, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IUR {
    public static final void LIZ(InfiniUiConfigData infiniUiConfigData, EditUiConfig editUiConfig) {
        if (editUiConfig == null) {
            return;
        }
        infiniUiConfigData.setNextBtnConfig(editUiConfig.getNextBtnConfig());
        infiniUiConfigData.setSaveBtnConfig(editUiConfig.getSaveBtnConfig());
        infiniUiConfigData.setQuickPublishBtnConfig(editUiConfig.getQuickPublishBtnConfig());
        infiniUiConfigData.setShareBtnConfig(editUiConfig.getShareBtnConfig());
        infiniUiConfigData.setDropDraftOnExit(editUiConfig.getDropDraftOnExit());
        infiniUiConfigData.setEnableMusicSelection(editUiConfig.getEnableMusicSelection());
        infiniUiConfigData.setDisableToolbarList(editUiConfig.getDisableToolbarList());
        infiniUiConfigData.setAllowList(editUiConfig.getAllowList());
        infiniUiConfigData.setBlockList(editUiConfig.getBlockList());
        infiniUiConfigData.setAutoFold(editUiConfig.getAutoFold());
    }
}
