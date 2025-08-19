package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdkapi.depend.model.match.CollectionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.07f1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1958407f1 {
    Boolean allowQuickRecordShare();

    Boolean allowQuickShotShare();

    HashMap<String, String> generateShareLogParams(DataCenter dataCenter, String str);

    void launchMatchShare(Context context, boolean z, MatchShareParam matchShareParam);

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

    void showShareDialog(FragmentActivity fragmentActivity, MatchShareParam matchShareParam, CollectionItem collectionItem);
}
