package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.144u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202489144u {
    public static final /* synthetic */ int LJII = 0;
    public MidAdLoadStep LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public Map<MidAdLoadStep, String> LJI;

    public final void LIZ() {
        ((LinkedHashMap) this.LJI).clear();
        this.LIZ = MidAdLoadStep.AD_PLAY_SUCCESS;
        this.LIZIZ = true;
        this.LIZLLL = true;
        this.LJ = this.LJFF;
    }

    public final void LIZJ(String source) {
        MidAdLoadStep midAdLoadStep;
        Intrinsics.checkNotNullParameter(source, "source");
        LIZIZ("interstitial_ad_load_step_track");
        MidAdLoadStep midAdLoadStep2 = this.LIZ;
        MidAdLoadStep midAdLoadStep3 = MidAdLoadStep.AD_DATA_NOT_INIT;
        if ((midAdLoadStep2 != midAdLoadStep3 || this.LIZIZ || this.LIZJ || this.LIZLLL || this.LJ.length() != 0 || !this.LJI.isEmpty()) && (((midAdLoadStep = this.LIZ) != MidAdLoadStep.DISLIKE_AD || this.LIZIZ) && (midAdLoadStep != MidAdLoadStep.ENTER_INTERSTITIAL_AD_FREE_SCENE || this.LIZIZ || this.LIZJ || this.LIZLLL || this.LJ.length() != 0 || this.LJI.size() > 1))) {
            LIZIZ("interstitial_ad_load_step_monitor");
        }
        if (Intrinsics.areEqual(source, "onUnbind")) {
            this.LIZ = midAdLoadStep3;
            ((LinkedHashMap) this.LJI).clear();
            this.LIZIZ = false;
            this.LIZJ = false;
            this.LIZLLL = false;
            this.LJ = "";
        }
    }

    public final void LIZIZ(String str) {
        Object obj;
        Object obj2;
        String strLJIIZILJ = AnonymousClass1454.LIZIZ.LJIIZILJ();
        HashMap map = new HashMap();
        map.put("enter_from", this.LJFF);
        map.put("previous_page", this.LJFF);
        String lowerCase = this.LIZ.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put("step", lowerCase);
        boolean z = this.LIZIZ;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_ad_data_ready", obj);
        if (!this.LIZJ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_surface_ready", obj2);
        if (!this.LIZLLL) {
            str2 = "0";
        }
        map.put("is_ad_player_ready", str2);
        map.put("previous_played_page", this.LJ);
        Map<MidAdLoadStep, String> map2 = this.LJI;
        ArrayList arrayList = new ArrayList(map2.size());
        Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getValue());
        }
        map.put("error_msg", CollectionsKt___CollectionsKt.joinToString$default(arrayList, "|", null, null, 0, null, null, 62, null));
        map.put("interstitial_ad_free_scene", strLJIIZILJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStepMonitor", "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStepMonitor", "realReport", "(Ljava/lang/String;)V", "0");
    }

    public C202489144u(MidAdLoadStep step, boolean z, boolean z2, boolean z3, String previousPlayedPage) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(previousPlayedPage, "previousPlayedPage");
        this.LIZ = step;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = previousPlayedPage;
        this.LJFF = "";
        this.LJI = new LinkedHashMap();
    }
}
