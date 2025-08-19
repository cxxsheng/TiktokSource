package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21562019Jv {
    public static void LIZIZ(C19OA c19oa) {
        String pageName;
        long startTime;
        DrawTrackModel drawTrackModelLJFF = c19oa.LJFF();
        if (drawTrackModelLJFF != null) {
            DrawTrackModel.Companion.getClass();
            if (Intrinsics.areEqual(drawTrackModelLJFF.getPageName(), "game_video_task")) {
                JSONObject jSONObject = new JSONObject();
                DrawTrackModel drawTrackModelLJFF2 = c19oa.LJFF();
                String enterFrom = null;
                if (drawTrackModelLJFF2 != null) {
                    pageName = drawTrackModelLJFF2.getPageName();
                } else {
                    pageName = null;
                }
                jSONObject.putOpt("page_name", pageName);
                DrawTrackModel drawTrackModelLJFF3 = c19oa.LJFF();
                if (drawTrackModelLJFF3 != null) {
                    enterFrom = drawTrackModelLJFF3.getEnterFrom();
                }
                jSONObject.putOpt("enter_from", enterFrom);
                long jCurrentTimeMillis = System.currentTimeMillis();
                DrawTrackModel drawTrackModelLJFF4 = c19oa.LJFF();
                if (drawTrackModelLJFF4 != null) {
                    startTime = drawTrackModelLJFF4.getStartTime();
                } else {
                    startTime = 0;
                }
                jSONObject.putOpt("duration", Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis - startTime)));
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("gamevideo_page_stay", jSONObject, "com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegate", "com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegate$DefaultImpls", "onLeftDraw", "(Lcom/ss/android/ugc/aweme/draw/api/IDrawRewardAdDelegate;)V", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZ(C19OA c19oa, FragmentActivity activity) {
        String pageName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        DrawTrackModel drawTrackModelLJFF = c19oa.LJFF();
        if (drawTrackModelLJFF != null) {
            drawTrackModelLJFF.setStartTime(System.currentTimeMillis());
        }
        DrawTrackModel drawTrackModelLJFF2 = c19oa.LJFF();
        if (drawTrackModelLJFF2 != null) {
            DrawTrackModel.Companion.getClass();
            if (Intrinsics.areEqual(drawTrackModelLJFF2.getPageName(), "game_video_task")) {
                JSONObject jSONObject = new JSONObject();
                DrawTrackModel drawTrackModelLJFF3 = c19oa.LJFF();
                String enterFrom = null;
                if (drawTrackModelLJFF3 != null) {
                    pageName = drawTrackModelLJFF3.getPageName();
                } else {
                    pageName = null;
                }
                jSONObject.putOpt("page_name", pageName);
                DrawTrackModel drawTrackModelLJFF4 = c19oa.LJFF();
                if (drawTrackModelLJFF4 != null) {
                    enterFrom = drawTrackModelLJFF4.getEnterFrom();
                }
                jSONObject.putOpt("enter_from", enterFrom);
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("gamevideo_page_view", jSONObject, "com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegate", "com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegate$DefaultImpls", "initAndShowPendant", "(Lcom/ss/android/ugc/aweme/draw/api/IDrawRewardAdDelegate;Landroidx/fragment/app/FragmentActivity;)V", ProfileManager.VERSION);
            }
        }
    }
}
