package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Gdg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424330Gdg {
    public static final String LIZJ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String strLJII = C699860RQn.LJII(newFaceStickerBean.extra, "ReferenceImageInfo");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final boolean LJ(TemplateResponseItem templateResponseItem) {
        Intrinsics.checkNotNullParameter(templateResponseItem, "<this>");
        List<String> featureList = templateResponseItem.getFeatureList();
        if (featureList != null) {
            return featureList.contains("AI_AVATAR");
        }
        return false;
    }

    public static final boolean LJFF(TemplateResponseItem templateResponseItem) {
        Boolean boolValueOf;
        String extra;
        if (templateResponseItem != null && (extra = templateResponseItem.getExtra()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains((CharSequence) extra, (CharSequence) "DYNAMIC_T", true));
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public static final LoraUgcPrompt LIZLLL(NewFaceStickerBean newFaceStickerBean) {
        boolean z;
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String str = newFaceStickerBean.extra;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (LoraUgcPrompt) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(new JSONObject(newFaceStickerBean.extra), "ugc_tags"), LoraUgcPrompt.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.ins13", "gugtag1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LJI(Effect effect) {
        if (effect == null || Intrinsics.areEqual(C699860RQn.LJII(effect.getExtra(), "aigc_type"), "aidance") || C418540GMn.LJIJI(effect)) {
            return true;
        }
        if (TextUtils.isEmpty(effect.getLabels())) {
            return false;
        }
        return C699860RQn.LJIIZILJ(effect.getLabels(), "2989");
    }

    public static final String LJIIIIZZ(int i) {
        if (i == InspirationMaterialType.Effect.getType()) {
            return "prop";
        }
        if (i == InspirationMaterialType.AigcEffect.getType()) {
            return "ai_prop";
        }
        if (i == InspirationMaterialType.ImageTemplate.getType()) {
            return "photo_template";
        }
        return "mv";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.extra
            r5 = 0
            if (r0 == 0) goto L44
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r6.extra     // Catch: java.lang.Throwable -> L38
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = "aigc_type"
            java.lang.String r0 = ""
            java.lang.String r1 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "lora_ai"
            r1.equals(r0)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = "lora_ai_multi_person_template"
            org.json.JSONArray r2 = r2.optJSONArray(r0)     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L29
            r2.length()     // Catch: java.lang.Throwable -> L38
        L29:
            if (r2 == 0) goto L44
            X.0Gdh r3 = new X.0Gdh     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.ALambdaS840S0100000_9 r1 = new kotlin.jvm.internal.ALambdaS840S0100000_9     // Catch: java.lang.Throwable -> L38
            r0 = 543(0x21f, float:7.61E-43)
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L38
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L38
            goto L45
        L38:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.ga.rec1.ins1.ins13"
            java.lang.String r0 = "gmulper9numca"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L44:
            r3 = r5
        L45:
            if (r3 == 0) goto L4f
            kotlin.Lazy r0 = r3.LIZ
            java.lang.Object r5 = r0.getValue()
            java.lang.String r5 = (java.lang.String) r5
        L4f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C424330Gdg.LIZIZ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean):java.lang.String");
    }

    public static final String LIZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setExtra(newFaceStickerBean.extra);
        String str = newFaceStickerBean.sdkExtra;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        effect.setSdkExtra(str);
        String str3 = newFaceStickerBean.sdkExtra;
        if (str3 != null) {
            str2 = str3;
        }
        effect.setSdk_extra(str2);
        return C418540GMn.LJIIJ(effect);
    }

    public static final boolean LJII(TemplateResponseItem templateResponseItem) {
        String extra;
        boolean z;
        boolean z2;
        boolean z3;
        if (templateResponseItem != null && (extra = templateResponseItem.getExtra()) != null) {
            templateResponseItem.getId();
            try {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = new JSONArray(new JSONObject(new JSONObject(extra).optString("template_summary")).optString("slots"));
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONArray jSONArrayOptJSONArray = JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optJSONArray("processor");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(Boolean.valueOf(z2));
                    if (JSONArrayProtectorUtils.getJSONObject(jSONArray, i).optInt("frozentime", -1) >= 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    arrayList.add(Boolean.valueOf(z3));
                }
                if ((!arrayList.isEmpty()) && arrayList.contains(Boolean.TRUE)) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.ins1.ins13", "temsum2gaslo", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C0RK7.LIZIZ, "template", "get template game slots info fail");
            }
            templateResponseItem.getId();
            try {
                ArrayList arrayList2 = new ArrayList();
                JSONArray jSONArray2 = new JSONArray(new JSONObject(extra).optString("fragments"));
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2).optString("gameplay_algorithm");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(Boolean.valueOf(z));
                }
                if ((!arrayList2.isEmpty()) && arrayList2.contains(Boolean.TRUE)) {
                    return true;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.ins1.ins13", "lvexgaslo", "java/lang/Exception", ProfileManager.VERSION);
                ToolsLogUtil.e(C0RK7.LIZIZ, "template", "get template game slots info fail");
            }
        }
        return false;
    }
}
