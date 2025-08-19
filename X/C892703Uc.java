package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.03Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892703Uc {
    public static final void LIZ(Bundle bundle, Aweme aweme, boolean z) {
        Object objCreateFailure;
        try {
            Pair[] pairArr = new Pair[6];
            int i = 0;
            pairArr[0] = TuplesKt.to("music_id", bundle.getString("detail_id"));
            pairArr[1] = TuplesKt.to("group_id", bundle.getString("aweme_id"));
            pairArr[2] = TuplesKt.to("from_prop_id", bundle.getString("from_prop_id"));
            if ((aweme instanceof LvTemplateAweme) || (aweme instanceof AwemeTemplate)) {
                i = 1;
            }
            pairArr[3] = TuplesKt.to("is_music_template", Integer.valueOf(i));
            pairArr[4] = TuplesKt.to("enter_from", bundle.getString("enter_from"));
            pairArr[5] = TuplesKt.to("is_half_screen", Integer.valueOf(z ? 1 : 0));
            objCreateFailure = new JSONObject(MapsKt__MapsKt.mapOf(pairArr));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ut.tem13", "mmus", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail_show", (JSONObject) objCreateFailure, "com.ss.android.ugc.aweme.music.utils.TemplateUtilsKt", "com.ss.android.ugc.aweme.music.utils.TemplateUtilsKt", "mobMusicShow", "(Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", ProfileManager.VERSION);
    }
}
