package com.bytedance.android.live.room.api;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

@ServiceLookup("com.bytedance.android.live.MatchShareService")
/* loaded from: classes48.dex */
public interface IMatchShareService extends IService {
    boolean allowQuickRecordShare();

    boolean allowQuickShotShare();

    HashMap<String, String> generateShareLogParams(DataCenter dataCenter, String str);

    void launchMatchShare(Context context, boolean z, MatchShareParam matchShareParam);

    void launchMatchShareByCollectionId(Context context, String str, Room room, Episode episode, boolean z, String str2, String str3, String str4, HashMap<String, String> map);

    void launchMatchShareByRoomId(Context context, String str, int i, String str2, String str3, String str4, boolean z);

    void launchMatchTicketShare(Activity activity, boolean z, String str, String str2, String str3);

    void launchVsMultiPosterShare(boolean z, List<String> list, String str, String str2);

    void logMatchSharePublishPageShow(HashMap<String, String> map);

    void logQuickRecordAudioOpen(Map<String, String> map);

    void logQuickRecordBtnClick(long j);

    void logQuickRecordBtnShow(DataCenter dataCenter);

    void logQuickRecordFinish();

    void logQuickRecordShareDialogClick();

    void logQuickRecordShareDialogShow(long j, long j2);

    void logQuickRecordTaskFinish(Map<String, String> map);

    void logQuickRecordTaskFinish201(Map<String, String> map);

    void logQuickShotBtnClick(long j);

    void logQuickShotBtnShow(DataCenter dataCenter);

    void logQuickShotFinish(Map<String, String> map);

    void logQuickShotShareDialogClick();

    void logQuickShotShareDialogShow(long j);

    Pair<Integer, String> openPushGuideDialogForSaas();

    void showShareDialog(FragmentActivity fragmentActivity, MatchShareParam matchShareParam, CollectionItem collectionItem);
}
