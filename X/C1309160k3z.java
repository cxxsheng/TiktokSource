package X;

import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLegoShowIconExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0k3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309160k3z {
    public Aweme LIZ;
    public String LIZIZ;
    public MobParams LIZJ;
    public View LIZLLL;
    public boolean LJ;
    public Boolean LJFF;

    public final void LIZ(boolean z) throws JSONException {
        if (Intrinsics.areEqual(this.LJFF, Boolean.valueOf(z))) {
            return;
        }
        this.LJFF = Boolean.valueOf(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onControlVisibleChanged：");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (z) {
            Aweme aweme = this.LIZ;
            String str = this.LIZIZ;
            MobParams mobParams = this.LIZJ;
            boolean z2 = this.LJ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("video_id", C1311660k81.LIZIZ(aweme));
            jSONObject.put("has_bubble", z2 ? 1 : 0);
            C1312790k9q.LIZIZ("castsdk_mobile_screen_cast_show", jSONObject, aweme, str, mobParams);
        }
    }

    public final void LIZIZ(DmtTextView dmtTextView) throws JSONException {
        if (dmtTextView == null || !CastLegoShowIconExperiment.getDistance() || !C1D7C.LIZIZ() || !C1311660k81.LIZ(this.LIZ) || dmtTextView.getVisibility() == 0) {
            return;
        }
        Keva keva = C1309230k46.LIZ;
        int i = keva.getInt("teen_cast_guide_show_times", 0);
        if (i > 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowGuideView：showTimes ");
            sb.append(i);
            sb.append('>');
            sb.append(3);
            StringBuilderCache.release(sb);
            return;
        }
        if (System.currentTimeMillis() - keva.getLong("teen_cast_guide_show_timestamp", 0L) < 1000 * 604800) {
            return;
        }
        dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f1188a5));
        dmtTextView.setVisibility(0);
        keva.storeInt("teen_cast_guide_show_times", i + 1);
        keva.storeLong("teen_cast_guide_show_timestamp", System.currentTimeMillis());
        Aweme aweme = this.LIZ;
        String str = this.LIZIZ;
        MobParams mobParams = this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("video_id", C1311660k81.LIZIZ(aweme));
        C1312790k9q.LIZIZ("castsdk_screen_cast_bubble_show", jSONObject, aweme, str, mobParams);
        this.LJ = true;
    }
}
