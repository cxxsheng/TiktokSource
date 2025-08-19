package X;

import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordSegmentData;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0RXV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXV {
    public static SharedPreferences.Editor LIZ;

    public static int LIZIZ() {
        return KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getInt("shoot_mode", 0);
    }

    public static void LIZLLL() {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishSharedPref reset");
        DraftMonitorLog.LIZ("publishsharedpref reset invoked");
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putString("music_path", "");
        editorEdit.putString("music_model", "");
        editorEdit.putInt("music_start", 0);
        editorEdit.putInt("face_beauty", 0);
        editorEdit.putString("segment_video", "");
        editorEdit.putInt("hard_encode", 0);
        editorEdit.putString("mp4_path", "");
        editorEdit.putString("duet_video_path", "");
        editorEdit.putString("duet_audio_path", "");
        editorEdit.putString("creation_id", "");
        editorEdit.putInt("record_mode", 0);
        editorEdit.putString("poi_model", "");
        editorEdit.putString("poi_context", "");
        editorEdit.putString("challenge", "");
        editorEdit.putString("comment_video_moodel", "");
        editorEdit.putString("video_segment_data_list", "");
        editorEdit.putInt("checkpoint_scene", 3);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJ() {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishSharedPref reset without checkout point scene");
        DraftMonitorLog.LIZ("publishsharedpref reset without checkout point scene");
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putString("music_path", "");
        editorEdit.putString("music_model", "");
        editorEdit.putInt("music_start", 0);
        editorEdit.putInt("face_beauty", 0);
        editorEdit.putString("segment_video", "");
        editorEdit.putInt("hard_encode", 0);
        editorEdit.putString("mp4_path", "");
        editorEdit.putString("duet_video_path", "");
        editorEdit.putString("duet_audio_path", "");
        editorEdit.putString("creation_id", "");
        editorEdit.putInt("record_mode", 0);
        editorEdit.putString("poi_context", "");
        editorEdit.putString("challenge", "");
        editorEdit.putString("comment_video_moodel", "");
        editorEdit.putString("video_segment_data_list", "");
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static List<InfiniRecordSegmentData> LIZJ() {
        List<InfiniRecordSegmentData> list;
        int size = 0;
        String string = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getString("video_segment_data_list", "");
        C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordDraftOpti# get segment string :" + string);
        try {
            list = (List) C2325508x8.LIZIZ().fromJson(string, new TypeToken<ArrayList<InfiniRecordSegmentData>>() { // from class: X.0RXc
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.bl.pub8", "gvisegli", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, e.getMessage());
            list = null;
        }
        if (list != null) {
            for (InfiniRecordSegmentData infiniRecordSegmentData : list) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordDraftOpti# get segment " + infiniRecordSegmentData.getVideoPath());
            }
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = new StringBuilder("RecordDraftOpti# get segment list is");
        if (list != null) {
            size = list.size();
        }
        sb.append(size);
        C1G59.LJIILIIL(c1339120kqJ, sb.toString());
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.model.RecordScene LIZ() {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RXV.LIZ():com.ss.android.ugc.aweme.shortvideo.model.RecordScene");
    }

    public static void LJIIIIZZ(String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putString("creation_id", str);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJIIJ(int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putInt("shoot_mode", i);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJFF(ChallengeCenter challengeCenter) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putString("challenge_center", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), challengeCenter));
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJI(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishsharedpref savecheckpoint scene invoked, scene:");
        sb.append(i);
        DraftMonitorLog.LIZ(StringBuilderCache.release(sb));
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putInt("checkpoint_scene", i);
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJII(CommentVideoModel commentVideoModel) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        if (commentVideoModel != null) {
            editorEdit.putString("comment_video_moodel", GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), commentVideoModel));
        } else {
            editorEdit.remove("comment_video_moodel");
        }
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    public static void LJIIIZ(POIModel pOIModel) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).edit();
        editorEdit.putString("poi_model", GsonProtectorUtils.toJson(new Gson(), pOIModel));
        SharedPrefsEditorCompat.apply(editorEdit);
    }
}
