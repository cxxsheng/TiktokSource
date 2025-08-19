package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0l2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346730l2a {
    public static final /* synthetic */ int LIZ = 0;

    public static ArrayList LIZ(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public static int LIZIZ(TaskAnchorInfo taskAnchorInfo) {
        String content;
        if (taskAnchorInfo != null && taskAnchorInfo.getType() == 3 && (content = taskAnchorInfo.getContent()) != null && content.length() != 0) {
            try {
                String strOptString = new JSONObject(taskAnchorInfo.getContent()).optString("drafts");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    return 0;
                }
                JSONArray jSONArray = new JSONArray(strOptString);
                if (jSONArray.length() == 0) {
                    return 0;
                }
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                    if (jSONObject.optInt("promotion_source") != 0) {
                        return jSONObject.optInt("promotion_source");
                    }
                }
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.ut.nat27", "gooty", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return 0;
    }

    public static C701360RWh LIZJ(AVNationalTask aVNationalTask) {
        String str;
        AVMusic aVMusic;
        String id = aVNationalTask.getId();
        List<String> stickerIds = aVNationalTask.getStickerIds();
        String str2 = null;
        if (stickerIds != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) stickerIds);
        } else {
            str = null;
        }
        List<AVMusic> connectMusic = aVNationalTask.getConnectMusic();
        if (connectMusic != null) {
            aVMusic = (AVMusic) CollectionsKt___CollectionsKt.firstOrNull((List) connectMusic);
        } else {
            aVMusic = null;
        }
        List<String> mvIds = aVNationalTask.getMvIds();
        if (mvIds != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) mvIds);
        }
        return new C701360RWh(id, str, null, aVMusic, str2, aVNationalTask.getStickerText(), aVNationalTask.getChallengeNames(), aVNationalTask.getMentionedUsers(), aVNationalTask.getOptionalMaterials());
    }
}
