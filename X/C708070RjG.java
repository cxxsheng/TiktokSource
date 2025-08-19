package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mvtheme.BeatMvInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708070RjG {
    public static final boolean LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        boolean zOptBoolean = false;
        if (TextUtils.isEmpty(effect.getSdkExtra())) {
            return false;
        }
        try {
            zOptBoolean = new JSONObject(effect.getSdkExtra()).optBoolean("mv_music_beat_tracking_offline", false);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return zOptBoolean;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mv.bea4", "isbea3mv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return zOptBoolean;
        }
    }

    public static final BeatMvInfo LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        BeatMvInfo beatMvInfo = null;
        if (TextUtils.isEmpty(effect.getSdkExtra())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(effect.getSdkExtra());
            String strOptString = jSONObject.optString("mv_music_file_path", "");
            int iOptInt = jSONObject.optInt("mv_music_src_in_time", 0);
            int iOptInt2 = jSONObject.optInt("mv_music_src_out_time", 0);
            int iOptInt3 = jSONObject.optInt("mv_music_dst_in_time", 0);
            int iOptInt4 = jSONObject.optInt("mv_music_dst_out_time", 0) * 1000;
            Intrinsics.checkNotNull(strOptString);
            BeatMvInfo beatMvInfo2 = new BeatMvInfo(null, null, iOptInt * 1000, iOptInt2 * 1000, iOptInt3 * 1000, iOptInt4, strOptString, strOptString);
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return beatMvInfo2;
            } catch (Throwable th) {
                th = th;
                beatMvInfo = beatMvInfo2;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mv.bea4", "gbea3i", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return beatMvInfo;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
