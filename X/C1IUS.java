package X;

import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IUS, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IUS {
    public static final EditUiConfigSessionReference LIZ(EditUiConfig editUiConfig, String str) {
        Intrinsics.checkNotNullParameter(editUiConfig, "<this>");
        if (str == null && (str = editUiConfig.getSessionId()) == null) {
            return null;
        }
        EditUiConfigSessionReference editUiConfigSessionReference = (EditUiConfigSessionReference) C02ZG.LIZ(str, EditUiConfigSessionReference.class);
        editUiConfigSessionReference.setSessionId(str);
        editUiConfigSessionReference.setNextBtnConfig(editUiConfig.getNextBtnConfig());
        editUiConfigSessionReference.setSaveBtnConfig(editUiConfig.getSaveBtnConfig());
        editUiConfigSessionReference.setQuickPublishBtnConfig(editUiConfig.getQuickPublishBtnConfig());
        editUiConfigSessionReference.setDisableBegForStayDialog(editUiConfig.getDisableBegForStayDialog());
        editUiConfigSessionReference.setShareBtnConfig(editUiConfig.getShareBtnConfig());
        editUiConfigSessionReference.setDropDraftOnExit(editUiConfig.getDropDraftOnExit());
        editUiConfigSessionReference.setEnableMusicSelection(editUiConfig.getEnableMusicSelection());
        editUiConfigSessionReference.setDisableToolbarList(editUiConfig.getDisableToolbarList());
        editUiConfigSessionReference.setAllowList(editUiConfig.getAllowList());
        editUiConfigSessionReference.setBlockList(editUiConfig.getBlockList());
        editUiConfigSessionReference.setAutoFold(editUiConfig.getAutoFold());
        return editUiConfigSessionReference;
    }
}
