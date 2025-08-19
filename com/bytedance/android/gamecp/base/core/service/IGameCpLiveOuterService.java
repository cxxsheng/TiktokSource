package com.bytedance.android.gamecp.base.core.service;

import X.C0PEI;
import X.C19701811vx;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public interface IGameCpLiveOuterService extends C0PEI {
    void fillGameCpTrackAttrMap(Map<String, String> map, String str, boolean z);

    String getCurrentGameId();

    Object getGameCpRoomControllerProvider();

    Pair<Boolean, String> getIntroduceCardEnterData(String str, Function2<? super C19701811vx, ? super Boolean, Unit> function2);

    List<String> getPendingIntroduceCardMessage();

    Object getPreloadToolbarHandler(String str, String str2, String str3);

    View getTrackRootView(String str);

    void injectPreviewData(Bundle bundle);

    boolean isCardVisible();

    void isCleanModeChange(boolean z);

    Pair<Boolean, Boolean> isGameCpToolbarShowSuccess(String str, String str2, String str3);

    Boolean isIntroducingCardManually(String str, String str2, String str3);

    void onAnchorClickToolbarIcon();

    void onAnchorPreRequestTransferPage();

    void onAudienceClickMoreIcon(Context context, String str, boolean z);

    void onCardDataRaw(String str, long j);

    void onInteractionVisibilityChanged(boolean z);

    void onMoveToFold(boolean z, int i);

    void onOrientationChange(int i);

    void onReplaceResult(boolean z, int i);

    void onWebDialogShow(String str);

    void preloadImage(String str);

    void reportCardDynamicEvent(HashMap<String, String> map);

    void roomEnterGameCpForPreload(String str, String str2, String str3, String str4, String str5);

    void sendGameCpToolbarCancelEvent(String str, String str2, String str3);

    void sendResultGameStatus(Context context, boolean z, String str, boolean z2);

    void setParentView(View view, Boolean bool);
}
