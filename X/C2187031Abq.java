package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureColorModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureInfoModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Abq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187031Abq {
    public static List LIZIZ(ProfileNaviUserConfigureModel config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ArrayList arrayList = new ArrayList();
        try {
            String config2 = config.getConfig();
            Intrinsics.checkNotNull(config2);
            JSONObject jSONObject = new JSONObject(config2);
            if (jSONObject.has("features")) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "features");
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = (ProfileNaviFeatureInfoModel) new Gson().fromJson(JSONObjectProtectorUtils.getString(JSONArrayProtectorUtils.getJSONObject(jSONArray, i), "info"), ProfileNaviFeatureInfoModel.class);
                    if (profileNaviFeatureInfoModel.getEffectId() != null) {
                        String effectId = profileNaviFeatureInfoModel.getEffectId();
                        Intrinsics.checkNotNull(effectId);
                        arrayList.add(effectId);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.pro33", "extconefna", "java/lang/Exception", ProfileManager.VERSION);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x013c, code lost:
    
        r5.LIZIZ.put(r3.getKey(), r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2187041Abr LIZ(com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2187031Abq.LIZ(com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel, java.util.Map):X.1Abr");
    }

    public static void LIZLLL(InterfaceC2187131Ac0 interfaceC2187131Ac0, String str, C2187041Abr c2187041Abr) {
        Iterator<InterfaceC2186311Aag> it = interfaceC2187131Ac0.getEffects().iterator();
        while (it.hasNext()) {
            InterfaceC2186311Aag next = it.next();
            if (Intrinsics.areEqual(next.getKey(), str)) {
                if (next != null) {
                    String groupId = interfaceC2187131Ac0.getGroupId();
                    if (groupId != null && groupId.length() != 0) {
                        c2187041Abr.LIZIZ.put(groupId, next);
                        return;
                    } else {
                        c2187041Abr.LIZIZ.put(interfaceC2187131Ac0.getKey(), next);
                        return;
                    }
                }
                return;
            }
        }
    }

    public static void LJ(InterfaceC2187131Ac0 interfaceC2187131Ac0, String str, C2187041Abr c2187041Abr) {
        Iterator<C2186131AaO> it = interfaceC2187131Ac0.LIZ().iterator();
        while (it.hasNext()) {
            C2186131AaO next = it.next();
            if (Intrinsics.areEqual(next.LIZ, str)) {
                if (next != null) {
                    String groupId = interfaceC2187131Ac0.getGroupId();
                    if (groupId != null && groupId.length() != 0) {
                        c2187041Abr.LIZJ.put(groupId, next);
                        return;
                    } else {
                        c2187041Abr.LIZJ.put(interfaceC2187131Ac0.getKey(), next);
                        return;
                    }
                }
                return;
            }
        }
    }

    public static void LIZJ(InterfaceC2187131Ac0 interfaceC2187131Ac0, ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel, C2187041Abr c2187041Abr) {
        C2187221Ac9 c2187221Ac9LIZIZ;
        ProfileNaviFeatureColorModel color = profileNaviFeatureInfoModel.getColor();
        if (color != null && !color.isIllegal() && (c2187221Ac9LIZIZ = interfaceC2187131Ac0.LIZIZ()) != null) {
            Iterator<C2187201Ac7> it = c2187221Ac9LIZIZ.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C2187201Ac7 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C2187201Ac7 c2187201Ac7 = next;
                if (Intrinsics.areEqual(c2187201Ac7.LIZ, color.getKey())) {
                    C2187081Abv c2187081Abv = new C2187081Abv(interfaceC2187131Ac0.getKey(), null, false, 30);
                    C2187191Ac6 c2187191Ac6 = new C2187191Ac6(c2187201Ac7.LIZ);
                    Float sliderProgress = color.getSliderProgress();
                    if (sliderProgress != null) {
                        c2187191Ac6.LJIIIIZZ((int) sliderProgress.floatValue());
                    }
                    String sliderColor = color.getSliderColor();
                    if (sliderColor != null) {
                        c2187191Ac6.LJIIIZ(sliderColor);
                    }
                    Boolean metal = color.getMetal();
                    if (metal != null) {
                        c2187191Ac6.LJI(metal.booleanValue());
                    }
                    Boolean passSlider = color.getPassSlider();
                    if (passSlider != null) {
                        c2187191Ac6.LJII(passSlider.booleanValue());
                    }
                    c2187081Abv.LIZIZ = c2187191Ac6;
                    ConcurrentHashMap<String, C2187081Abv> concurrentHashMap = c2187041Abr.LIZ;
                    String groupId = interfaceC2187131Ac0.getGroupId();
                    if (groupId == null) {
                        groupId = interfaceC2187131Ac0.getKey();
                    }
                    concurrentHashMap.put(groupId, c2187081Abv);
                    return;
                }
            }
        }
    }

    public static void LJFF(InterfaceC2187131Ac0 interfaceC2187131Ac0, ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel, C2187041Abr c2187041Abr) {
        C2187221Ac9 c2187221Ac9LIZIZ = interfaceC2187131Ac0.LIZIZ();
        if (c2187221Ac9LIZIZ == null) {
            return;
        }
        C2187081Abv c2187081Abv = new C2187081Abv(interfaceC2187131Ac0.getKey(), null, false, 30);
        Iterator<C2187201Ac7> it = c2187221Ac9LIZIZ.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C2187201Ac7 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2187201Ac7 c2187201Ac7 = next;
            ProfileNaviFeatureColorModel singleColor = profileNaviFeatureInfoModel.getSingleColor();
            if (singleColor != null && Intrinsics.areEqual(c2187201Ac7.LIZ, singleColor.getKey())) {
                C2187191Ac6 c2187191Ac6 = new C2187191Ac6(c2187201Ac7.LIZ);
                Float sliderProgress = singleColor.getSliderProgress();
                if (sliderProgress != null) {
                    c2187191Ac6.LJIIIIZZ((int) sliderProgress.floatValue());
                }
                String sliderColor = singleColor.getSliderColor();
                if (sliderColor != null) {
                    c2187191Ac6.LJIIIZ(sliderColor);
                }
                Boolean metal = singleColor.getMetal();
                if (metal != null) {
                    c2187191Ac6.LJI(metal.booleanValue());
                }
                Boolean passSlider = singleColor.getPassSlider();
                if (passSlider != null) {
                    c2187191Ac6.LJII(passSlider.booleanValue());
                }
                c2187081Abv.LIZIZ = c2187191Ac6;
            }
            ProfileNaviFeatureColorModel gradientColor = profileNaviFeatureInfoModel.getGradientColor();
            if (gradientColor != null && Intrinsics.areEqual(c2187201Ac7.LIZ, gradientColor.getKey())) {
                C2187191Ac6 c2187191Ac62 = new C2187191Ac6(c2187201Ac7.LIZ);
                Float sliderProgress2 = gradientColor.getSliderProgress();
                if (sliderProgress2 != null) {
                    c2187191Ac62.LJIIIIZZ((int) sliderProgress2.floatValue());
                }
                String sliderColor2 = gradientColor.getSliderColor();
                if (sliderColor2 != null) {
                    c2187191Ac62.LJIIIZ(sliderColor2);
                }
                Boolean metal2 = gradientColor.getMetal();
                if (metal2 != null) {
                    c2187191Ac62.LJI(metal2.booleanValue());
                }
                Boolean passSlider2 = gradientColor.getPassSlider();
                if (passSlider2 != null) {
                    c2187191Ac62.LJII(passSlider2.booleanValue());
                }
                c2187191Ac62.LJFF = "gradient";
                c2187081Abv.LIZJ = c2187191Ac62;
            }
            ProfileNaviFeatureColorModel streakColor = profileNaviFeatureInfoModel.getStreakColor();
            if (streakColor != null && Intrinsics.areEqual(c2187201Ac7.LIZ, streakColor.getKey())) {
                C2187191Ac6 c2187191Ac63 = new C2187191Ac6(c2187201Ac7.LIZ);
                Float sliderProgress3 = streakColor.getSliderProgress();
                if (sliderProgress3 != null) {
                    c2187191Ac63.LJIIIIZZ((int) sliderProgress3.floatValue());
                }
                String sliderColor3 = streakColor.getSliderColor();
                if (sliderColor3 != null) {
                    c2187191Ac63.LJIIIZ(sliderColor3);
                }
                Boolean metal3 = streakColor.getMetal();
                if (metal3 != null) {
                    c2187191Ac63.LJI(metal3.booleanValue());
                }
                Boolean passSlider3 = streakColor.getPassSlider();
                if (passSlider3 != null) {
                    c2187191Ac63.LJII(passSlider3.booleanValue());
                }
                c2187191Ac63.LJFF = "select";
                c2187081Abv.LIZLLL = c2187191Ac63;
            }
        }
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap = c2187041Abr.LIZ;
        String groupId = interfaceC2187131Ac0.getGroupId();
        if (groupId == null) {
            groupId = interfaceC2187131Ac0.getKey();
        }
        concurrentHashMap.put(groupId, c2187081Abv);
    }
}
