package X;

import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.190r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215122190r {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static Map LIZ(Aweme aweme) {
        String strLIZJ;
        long jLJIILIIL;
        if (aweme == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
            Intrinsics.checkNotNull(anonymousClass1939LIZ);
            strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
            AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
            Intrinsics.checkNotNull(anonymousClass1939LIZ2);
            jLJIILIIL = anonymousClass1939LIZ2.LJIILIIL(aweme);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        linkedHashMap.put("anchor_id", strLIZJ);
        linkedHashMap.put("room_id", Long.valueOf(jLJIILIIL));
        return linkedHashMap;
    }

    public static JSONObject LIZIZ(Aweme aweme) throws JSONException {
        String strLIZJ;
        long jLJIILIIL;
        JSONObject jSONObject = new JSONObject();
        if (aweme == null) {
            return jSONObject;
        }
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            AnonymousClass1939 anonymousClass1939LIZ = adCardDependManager.LIZ();
            Intrinsics.checkNotNull(anonymousClass1939LIZ);
            strLIZJ = anonymousClass1939LIZ.LIZJ(aweme);
            AnonymousClass1939 anonymousClass1939LIZ2 = adCardDependManager.LIZ();
            Intrinsics.checkNotNull(anonymousClass1939LIZ2);
            jLJIILIIL = anonymousClass1939LIZ2.LJIILIIL(aweme);
        } else {
            strLIZJ = "";
            jLJIILIIL = 0;
        }
        jSONObject.put("anchor_id", strLIZJ);
        jSONObject.put("room_id", jLJIILIIL);
        return jSONObject;
    }

    public static Map LIZJ(ComponentData componentData) {
        String componentId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_mannor", Boolean.TRUE);
        if (componentData != null) {
            ComponentData.LayoutInformation layoutInformation = componentData.getLayoutInformation();
            String str = "";
            if (layoutInformation == null || (componentId = layoutInformation.getComponentId()) == null) {
                componentId = "";
            }
            linkedHashMap.put("mannor_component_id", componentId);
            String uri = componentData.getUri();
            if (uri != null) {
                str = uri;
            }
            linkedHashMap.put("url", str);
        }
        return linkedHashMap;
    }

    public static void LIZLLL(ComponentData componentData, String str, Aweme aweme, Fragment lifecycleOwner) throws JSONException {
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ;
        C146D c146d;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        JSONObject jSONObjectLIZIZ = LIZIZ(aweme);
        C19EJ c19ejLIZ = C19EK.LIZ();
        c19ejLIZ.LIZ = "draw_ad";
        c19ejLIZ.LJFF = "live_card_showfail";
        c19ejLIZ.LJFF("card");
        C146D c146d2 = null;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ2.getLogExtra();
        } else {
            logExtra = null;
        }
        c19ejLIZ.LIZLLL(logExtra);
        jSONObjectLIZIZ.put("fail_reason", str);
        c19ejLIZ.LIZ(jSONObjectLIZIZ);
        c19ejLIZ.LJI = ProfileManager.VERSION;
        c19ejLIZ.LJII();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
        c19818112ZcLJ.LIZLLL("card", "refer");
        c19818112ZcLJ.LIZ(LIZ(aweme));
        c19818112ZcLJ.LIZ(LIZJ(componentData));
        c19818112ZcLJ.LIZJ(Long.valueOf(SystemClock.elapsedRealtime() - LIZ), "card_show_duration");
        c19818112ZcLJ.LIZJ(str, "fail_reason");
        C1673830tYA c1673830tYALIZ = C1572980qvV.LIZ(lifecycleOwner);
        if (c1673830tYALIZ != null) {
            c146d = (C146D) c1673830tYALIZ.getValue();
        } else {
            c146d = null;
        }
        c19818112ZcLJ.LIZJ(Boolean.valueOf(MannorSlideBackExperiment.LIZ(c146d)), "is_scroll_back");
        C1673830tYA c1673830tYALIZ2 = C1572980qvV.LIZ(lifecycleOwner);
        if (c1673830tYALIZ2 != null) {
            c146d2 = (C146D) c1673830tYALIZ2.getValue();
        }
        c19818112ZcLJ.LIZJ(Boolean.valueOf(AdComponentDirectShowExperiment.LIZ(c146d2, true)), "is_direct_show");
        c19818112ZcLJ.LJIIIZ();
    }
}
