package com.bytedance.android.live.broadcastgame.api.interactgame;

import X.C1439110nRa;
import X.C1463530o4y;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.List;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.broadcastgame.InteractGameMonitorService")
/* loaded from: classes25.dex */
public interface IInteractGameMonitorService extends IService {
    public static final C1439110nRa Companion = new Object() { // from class: X.0nRa
    };

    String getCurrentGameIdentifier();

    void logEffectBatchLoadEnd(int i, List<C1463530o4y> list, long j, int i2, String str);

    void logEffectBatchLoadStart(List<C1463530o4y> list);

    void logEffectGameResourceLoad(int i, C1463530o4y c1463530o4y, int i2, long j, int i3, String str);

    void logFetchInteractItemList(int i, long j, Throwable th);

    void logGameIntroClick(int i, C1463530o4y c1463530o4y);

    void logGameIntroShow(int i, C1463530o4y c1463530o4y);

    void logGameStartupResult(int i, C1463530o4y c1463530o4y, JSONObject jSONObject);

    void logGameStatusStart(int i, C1463530o4y c1463530o4y, long j, Throwable th, String str);

    void logGameStatusStop(int i, C1463530o4y c1463530o4y, long j, Throwable th, String str);

    void logGameStop(int i, C1463530o4y c1463530o4y, boolean z);

    void logInteractGameItemClick(int i, C1463530o4y c1463530o4y, JSONObject jSONObject);

    void logInteractGamePreCheck(int i, C1463530o4y c1463530o4y, String str, String str2, String str3);

    void recordGameIdentifier(String str);
}
