package com.bytedance.android.format.service;

import X.C0LPT;
import X.C1E0S;
import X.C1J3K;
import X.InterfaceC1297250jkm;
import X.InterfaceC1500105nI;
import X.InterfaceC1707870uR4;
import X.InterfaceC1751700vZl;
import X.InterfaceC2269211Dl6;
import X.InterfaceC928400a9r;
import X.InterfaceC928620aAD;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.live.base.IService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public interface IFormatSDKService extends IService {
    void bindSearchAvatarListCardView(View view, String str, ArrayList<String> arrayList, JSONObject jSONObject);

    boolean checkFormatImEnterSwitch();

    boolean checkFormatLiveEnterSwitch();

    void checkUserLogin(Context context, C1E0S<C1J3K> c1e0s);

    Observable<Pair<Integer, String>> createArtifact(Context context, String str, String str2);

    InterfaceC1751700vZl createFormatAudioManager();

    InterfaceC1297250jkm createFormatLiveFragment(Bundle bundle);

    InterfaceC1707870uR4 createGiftService();

    boolean enterImChatOptSwitch();

    boolean enterRoomApiOpt();

    void exitFormatLiveRoom(Function0<Unit> function0);

    String getCopyContent(View view);

    C0LPT getFormatLiveCloudPlayManager();

    InterfaceC928400a9r getFormatLiveFeedCard(FormatLiveRoomType formatLiveRoomType, FormatLivePlayType formatLivePlayType);

    InterfaceC1500105nI getFormatProfitService();

    Map<String, String> getFormatSettingMap();

    InterfaceC928620aAD getFormatTraceMonitor();

    View getSearchAvatarListCardView(Context context);

    boolean getTraceEnable();

    boolean inFormatLiveRoom();

    void launchPrivacyPage(Context context);

    void launchReportView(Context context, long j, Pair<String, String> pair);

    void launchUserProfile(String str, Context context, boolean z, HashMap<String, String> map);

    void onSearchAvatarListCardViewAttach(View view);

    void openMyActivatePage(Context context, Map<String, String> map);

    void openMyManagerPage(Context context, Map<String, String> map);

    void openSugPage(Context context, Map<String, String> map);

    void sendLog(String str, HashMap<String, String> map);

    void translateFormatEnterParams(long j, long j2, InterfaceC2269211Dl6 interfaceC2269211Dl6);

    boolean useNativeProfile();
}
