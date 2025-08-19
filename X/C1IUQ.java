package X;

import com.ss.android.ugc.aweme.familiar.EditActionHook;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ActionHook;
import com.ss.android.ugc.aweme.services.social.composer.slabs.NextBtnConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.QuickPublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.SaveConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ToolbarConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IUQ, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IUQ {
    public static final EditUiConfig LIZ(UiConfig uiConfig) {
        EditNextBtnConfig editNextBtnConfig;
        Integer visibility;
        String text;
        EditActionHook editActionHook;
        Function2<Object, Object, Unit> hook;
        QuickPublishBtnConfig quickPublishBtnConfig;
        Integer visibility2;
        String text2;
        EditActionHook editActionHook2;
        Function2<Object, Object, Unit> hook2;
        boolean z;
        ArrayList<Integer> arrayList;
        List<String> allowList;
        ArrayList<String> allowList2;
        Intrinsics.checkNotNullParameter(uiConfig, "<this>");
        EditUiConfig editUiConfig = new EditUiConfig();
        SaveBtnConfig saveBtnConfig = null;
        Integer visibility3 = null;
        if (uiConfig.getNextBtnConfig() == null) {
            editNextBtnConfig = null;
        } else {
            editNextBtnConfig = new EditNextBtnConfig();
            NextBtnConfig nextBtnConfig = uiConfig.getNextBtnConfig();
            if (nextBtnConfig != null) {
                visibility = nextBtnConfig.getVisibility();
            } else {
                visibility = null;
            }
            editNextBtnConfig.setVisibility(visibility);
            if (nextBtnConfig != null) {
                text = nextBtnConfig.getText();
            } else {
                text = null;
            }
            editNextBtnConfig.setText(text);
            if (nextBtnConfig != null && nextBtnConfig.getActionHook() != null) {
                editActionHook = new EditActionHook();
                ActionHook actionHook = nextBtnConfig.getActionHook();
                if (actionHook != null) {
                    hook = actionHook.getHook();
                } else {
                    hook = null;
                }
                editActionHook.setHook(hook);
            } else {
                editActionHook = null;
            }
            editNextBtnConfig.setActionHook(editActionHook);
        }
        editUiConfig.setNextBtnConfig(editNextBtnConfig);
        if (uiConfig.getQuickPublishConfig() == null) {
            quickPublishBtnConfig = null;
        } else {
            quickPublishBtnConfig = new QuickPublishBtnConfig();
            QuickPublishConfig quickPublishConfig = uiConfig.getQuickPublishConfig();
            if (quickPublishConfig != null) {
                visibility2 = quickPublishConfig.getVisibility();
            } else {
                visibility2 = null;
            }
            quickPublishBtnConfig.setVisibility(visibility2);
            if (quickPublishConfig != null) {
                text2 = quickPublishConfig.getText();
            } else {
                text2 = null;
            }
            quickPublishBtnConfig.setText(text2);
            if (quickPublishConfig != null && quickPublishConfig.getActionHook() != null) {
                editActionHook2 = new EditActionHook();
                ActionHook actionHook2 = quickPublishConfig.getActionHook();
                if (actionHook2 != null) {
                    hook2 = actionHook2.getHook();
                } else {
                    hook2 = null;
                }
                editActionHook2.setHook(hook2);
            } else {
                editActionHook2 = null;
            }
            quickPublishBtnConfig.setActionHook(editActionHook2);
        }
        editUiConfig.setQuickPublishBtnConfig(quickPublishBtnConfig);
        if (uiConfig.getSaveConfig() != null) {
            SaveBtnConfig saveBtnConfig2 = new SaveBtnConfig();
            SaveConfig saveConfig = uiConfig.getSaveConfig();
            if (saveConfig != null) {
                visibility3 = saveConfig.getVisibility();
            }
            saveBtnConfig2.setVisibility(visibility3);
            saveBtnConfig = saveBtnConfig2;
        }
        editUiConfig.setSaveBtnConfig(saveBtnConfig);
        boolean z2 = false;
        if (uiConfig.getDropDraftOnExit()) {
            z = true;
        } else {
            z = false;
        }
        editUiConfig.setDropDraftOnExit(z);
        ToolbarConfig toolbarConfig = uiConfig.getToolbarConfig();
        if (toolbarConfig != null && (allowList2 = toolbarConfig.getAllowList()) != null) {
            Object objClone = allowList2.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            editUiConfig.setAllowList((List) objClone);
        }
        ToolbarConfig toolbarConfig2 = uiConfig.getToolbarConfig();
        if (toolbarConfig2 == null || (arrayList = toolbarConfig2.getDisableList()) == null) {
            arrayList = new ArrayList<>();
        }
        editUiConfig.setDisableToolbarList(arrayList);
        if (uiConfig.getEnableMusicSelection() && (((allowList = editUiConfig.getAllowList()) != null && allowList.contains("music")) || !editUiConfig.getDisableToolbarList().contains(1))) {
            z2 = true;
        }
        editUiConfig.setEnableMusicSelection(z2);
        return editUiConfig;
    }
}
