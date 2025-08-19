package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920670ZxO {
    @JvmStatic
    public static final void LIZ(Room mRoom, Bundle bundle, boolean z, boolean z2) {
        int i;
        Object objCreateFailure;
        PreviewExposeData previewExposeData;
        PreviewExposeData previewExposeData2;
        PreviewGuide previewGuide;
        PreviewGuide previewGuide2;
        Long lValueOf;
        int i2;
        Long lValueOf2;
        PreviewGuide previewGuide3;
        PreviewGuide previewGuide4;
        List<String> rollTips;
        String str;
        PreviewGuide previewGuide5;
        PreviewGuide previewGuide6;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (z2) {
            i = 2;
        } else {
            i = 0;
        }
        bundle.putInt("live.intent.extra.SCENARIO", i);
        if (bundle.getInt("is_auto_enter") == 1) {
            bundle.putBoolean("live.intent.extra.FROM_CLICK_BUTTON", false);
        } else {
            bundle.putBoolean("live.intent.extra.FROM_CLICK_BUTTON", z);
        }
        int i3 = bundle.getInt("is_auto_enter_new", 0);
        List<String> list = C909400ZfD.LIZ;
        C909400ZfD.LIZJ(bundle, new Pair("is_auto_enter", String.valueOf(i3)));
        PreviewExposeData previewExposeData3 = mRoom.exposeData;
        if (previewExposeData3 != null && (previewGuide6 = previewExposeData3.getPreviewGuide()) != null) {
            bundle.putLong("live.intent.extra.PREVIEW_GUIDE_TYPE", previewGuide6.getType());
        }
        String str2 = "";
        boolean z3 = !C1020003s3.LIZIZ(bundle.getString("extra_adx_coin_task_info", ""));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        try {
            PreviewExposeData previewExposeData4 = mRoom.exposeData;
            if (previewExposeData4 != null && (previewGuide5 = previewExposeData4.getPreviewGuide()) != null) {
                lValueOf = Long.valueOf(previewGuide5.getUserTagGetCoin());
            } else {
                lValueOf = null;
            }
            jSONObject.put("user_coin_type", lValueOf);
            PreviewExposeData previewExposeData5 = mRoom.exposeData;
            if (previewExposeData5 != null && (previewGuide4 = previewExposeData5.getPreviewGuide()) != null && (rollTips = previewGuide4.getRollTips()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(rollTips, 0)) != null) {
                str2 = str;
            }
            jSONObject.put("box_tip", str2);
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is_from_preview_guide", i2);
            PreviewExposeData previewExposeData6 = mRoom.exposeData;
            if (previewExposeData6 != null && (previewGuide3 = previewExposeData6.getPreviewGuide()) != null) {
                lValueOf2 = Long.valueOf(previewGuide3.getLiveMessionStyleABkey());
            } else {
                lValueOf2 = null;
            }
            objCreateFailure = jSONObject.put("live_mession_style", lValueOf2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mob.fee307", "propepar", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject3 = (JSONObject) objCreateFailure;
        if (jSONObject3 != null) {
            if (z3) {
                if (z) {
                    jSONObject3.put("auto_open_task_panel_source", "feed_treasure");
                }
            } else if (z && (((previewExposeData = mRoom.exposeData) != null && (previewGuide2 = previewExposeData.getPreviewGuide()) != null && previewGuide2.getType() == 10001) || ((previewExposeData2 = mRoom.exposeData) != null && (previewGuide = previewExposeData2.getPreviewGuide()) != null && previewGuide.getType() == 10012))) {
                jSONObject3.put("auto_open_task_panel_source", "feed_liveplay_btn");
            }
            jSONObject2 = jSONObject3;
        }
        C909400ZfD.LJFF(bundle, jSONObject2);
    }
}
