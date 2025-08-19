package com.bytedance.android.livehostapi.business.depend.gamecp;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes25.dex */
public interface IGameCpLiveService {
    void LIZ(Context context, String str, boolean z);

    void LIZIZ(long j, String str, String str2);

    void fillGameCpTrackAttrMap(Map<String, String> map, String str, boolean z);

    String getCurrentGameId();

    Object getGameCpRoomControllerProvider();

    Object getPreloadToolbarHandler(String str, String str2, String str3);

    void injectPreviewData(Bundle bundle);

    boolean isCardVisible();

    void isCleanModeChange(boolean z);

    Pair<Boolean, Boolean> isGameCpToolbarShowSuccess(String str, String str2, String str3);

    void onAnchorClickToolbarIcon();

    void onAnchorPreRequestTransferPage();

    void onAudienceClickMoreIcon(Context context, String str, boolean z);

    void onCardDataRaw(String str, long j);

    void onInteractionVisibilityChanged(boolean z);

    void onMoveToFold(boolean z, int i);

    void onOrientationChange(int i);

    void onReplaceResult(boolean z, int i);

    void onWebDialogShow(String str);

    void reportCardDynamicEvent(HashMap<String, String> map);

    void roomEnterGameCpForPreload(String str, String str2, String str3, String str4, String str5);

    void sendGameCpToolbarCancelEvent(String str, String str2, String str3);

    void setParentView(View view, Boolean bool);

    /* renamed from: com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void onReplaceResult$default(IGameCpLiveService iGameCpLiveService, boolean z, int i, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    i = -1;
                }
                iGameCpLiveService.onReplaceResult(z, i);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onReplaceResult");
        }
    }
}
