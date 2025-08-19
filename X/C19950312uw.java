package X;

import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureServiceTabTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.12uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19950312uw extends C19948612uf implements InterfaceC19936012sd {
    public static boolean d;
    public static C19950412ux e;
    public static final C19950312uw b = new C19950312uw();
    public static boolean c = true;
    public static List<String> f = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureServiceTabTypeConfig fTypeServiceTab;
        List<String> listEmptyList;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeServiceTab = features.getFTypeServiceTab()) != null && fTypeServiceTab.getEnable()) {
            if (c) {
                String subTabId = fTypeServiceTab.getSubTabId();
                if (subTabId == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) subTabId, new String[]{"|"}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                f = listEmptyList;
                c = false;
                C19950512uy c19950512uy = C19950412ux.LIZLLL;
                C595102Dq.LIZ().LJIIJ(C19959612wR.a);
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                C19950312uw c19950312uw = b;
                iMLCommonService.addCommonEventListener("exit_user_detail", c19950312uw);
                iMLCommonService.addCommonEventListener("show_store_entrance", c19950312uw);
                iMLCommonService.addCommonEventListener("personal_tab_stay_duration", c19950312uw);
                iMLCommonService.addCommonEventListener("change_profile_tab", c19950312uw);
                iMLCommonService.addCommonEventListener("app_enter_background", c19950312uw);
            }
            if (fTypeServiceTab.containSubType("track")) {
                C19950512uy c19950512uy2 = C19950412ux.LIZLLL;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01cd  */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r14, com.ss.ugc.clientai.core.api.SmartInputData r15) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19950312uw.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ca  */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r13, X.C19948512ue r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19950312uw.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
