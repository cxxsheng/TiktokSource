package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GY1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GY1 {
    public static final boolean LJIIJJI(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        return C699860RQn.LJIILJJIL(newFaceStickerBean.extra, "isTextAI");
    }

    public static final String LJFF(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        String strLJII = C699860RQn.LJII(newFaceStickerBean.extra, "ReferenceImageInfo");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final boolean LJIIIZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        return Intrinsics.areEqual(C699860RQn.LJII(newFaceStickerBean.extra, "aigc_type"), "lora_ai");
    }

    public static final boolean LJIIJ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        return Intrinsics.areEqual(C699860RQn.LJII(newFaceStickerBean.extra, "aigc_type"), "lora_ai_ugc");
    }

    public static final boolean LJIIL(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        if (C699860RQn.LJ(0, newFaceStickerBean.extra, "ugc_version") != 1) {
            return false;
        }
        return true;
    }

    public static final Map<String, String> LIZLLL(String str) {
        Map<String, String> algorithmLabelMobData;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = (UGCFusionResultAlgorithmLabel) GsonUtil.fromJson(new JSONObject(str).optString("algorithm_label"), UGCFusionResultAlgorithmLabel.class);
            if (uGCFusionResultAlgorithmLabel == null || (algorithmLabelMobData = uGCFusionResultAlgorithmLabel.getAlgorithmLabelMobData()) == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return algorithmLabelMobData;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.pro10.w.new50", "getAlgorithmLabelMobData", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static final LoraUgcPrompt LJI(NewFaceStickerBean newFaceStickerBean) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.new50", "gugtag1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LJII(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        if ((C699860RQn.LJIILJJIL(newFaceStickerBean.extra, "isAI") || C699860RQn.LJIILJJIL(newFaceStickerBean.sdkExtra, "isAI")) && AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        if ((!C699860RQn.LJIILJJIL(newFaceStickerBean.extra, "isAI") && !C699860RQn.LJIILJJIL(newFaceStickerBean.sdkExtra, "isAI") && C699860RQn.LJ(0, newFaceStickerBean.sdkExtra, "AIGCPicNum") <= 0) || !AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        if (!LJIIJ(newFaceStickerBean) && !LJIIL(newFaceStickerBean)) {
            try {
                if (newFaceStickerBean.effectSource != 10002) {
                    String strLIZLLL = C699860RQn.LIZLLL(newFaceStickerBean.sdkExtra, "editor");
                    if (strLIZLLL != null && StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
                        if (!(!new JSONObject(strLIZLLL).optBoolean("as_template"))) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                }
                if (!C699860RQn.LIZJ(newFaceStickerBean.sdkExtra, "support_new_aigc_pipeline", false)) {
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.new50", "isaicrechi1ef", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0068 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r1 = r8.sdkExtra
            java.lang.String r0 = "AIType"
            java.lang.String r6 = X.C699860RQn.LJII(r1, r0)
            r7 = 0
            if (r6 == 0) goto L66
            int r0 = r6.length()
            if (r0 == 0) goto L66
            r0 = 0
        L17:
            r0 = r0 ^ 1
            r5 = 0
            if (r0 == 0) goto L1e
            if (r6 != 0) goto L2f
        L1e:
            java.lang.String r1 = r8.extra
            java.lang.String r0 = "aigc_type"
            java.lang.String r6 = X.C699860RQn.LJII(r1, r0)
            if (r6 == 0) goto L2e
            int r0 = r6.length()
            if (r0 != 0) goto L2f
        L2e:
            r6 = r5
        L2f:
            boolean r0 = LJIIIIZZ(r8)
            java.lang.String r4 = ""
            java.lang.String r3 = "ai_generated"
            java.lang.String r2 = "sticker_aigc"
            if (r0 == 0) goto L4a
            if (r6 == 0) goto L49
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r0 != 0) goto L49
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r0 == 0) goto L68
        L49:
            return r2
        L4a:
            java.lang.String r1 = r8.sdkExtra
            java.lang.String r0 = "time_consuming_generate_prop"
            boolean r0 = X.C699860RQn.LIZJ(r1, r0, r7)
            if (r0 == 0) goto L57
            java.lang.String r5 = "real_camera_ai"
            return r5
        L57:
            if (r6 == 0) goto L69
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3)
            if (r0 != 0) goto L49
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4)
            if (r0 == 0) goto L68
            return r2
        L66:
            r0 = 1
            goto L17
        L68:
            return r6
        L69:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GY1.LIZIZ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r6) {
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
            X.0GY2 r3 = new X.0GY2     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.internal.ALambdaS837S0100000_6 r1 = new kotlin.jvm.internal.ALambdaS837S0100000_6     // Catch: java.lang.Throwable -> L38
            r0 = 332(0x14c, float:4.65E-43)
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L38
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L38
            goto L45
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.pro10.w.new50"
            java.lang.String r2 = "gmulper9numca"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: X.C0GY1.LJ(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean):java.lang.String");
    }

    public static final LoraUgcPrompt LJIILL(NewFaceStickerBean newFaceStickerBean) {
        Intrinsics.checkNotNullParameter(newFaceStickerBean, "<this>");
        try {
            String strLJII = C699860RQn.LJII(newFaceStickerBean.extra, "ugc_prompt");
            if (strLJII != null && strLJII.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJII, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AigcPromptStruct((String) it.next(), 1, null));
                }
                return new LoraUgcPrompt(arrayList, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.new50", "ugcPrompt", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static final String LIZJ(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        boolean z4 = false;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            try {
                Intrinsics.checkNotNull(str);
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("resource_type", "");
                if (strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                ?? OptString = strOptString;
                if (z) {
                    OptString = jSONObject.optString("lora_resource_type", "");
                }
                Intrinsics.checkNotNullExpressionValue(OptString, "ifEmpty(...)");
                objectRef.element = OptString;
                if (OptString.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2 && StringExtKt.isNotNullOrEmpty(str2)) {
                    Intrinsics.checkNotNull(str2);
                    JSONObject jSONObject2 = new JSONObject(str2);
                    T tOptString = jSONObject2.optString("lora_resource_type", "");
                    if (tOptString.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        tOptString = jSONObject2.optString("lora_resource_type", "");
                    }
                    Intrinsics.checkNotNullExpressionValue(tOptString, "ifEmpty(...)");
                    objectRef.element = tOptString;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.new50", "getAigcResourceType", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence == null || charSequence.length() == 0) {
            z4 = true;
        }
        if (z4) {
            objectRef.element = AigcMediaEnum.Image.getValue();
        }
        return (String) objectRef.element;
    }

    public static final boolean LJIILIIL(Aweme aweme, NewFaceStickerBean stickerBean) {
        IABTestService iABTestServiceAbTestService;
        IABTestService iABTestServiceAbTestService2;
        String strOptString;
        int iOptInt;
        AwemeAigcStruct awemeAigcStruct;
        String str;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
        if (LJIIL(stickerBean)) {
            return true;
        }
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService == null || (iABTestServiceAbTestService = iExternalService.abTestService()) == null || !iABTestServiceAbTestService.AigcUgcFusionMainConfig() || !LIZ(stickerBean)) {
            return false;
        }
        ServiceManager serviceManager2 = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
        IExternalService iExternalService2 = (IExternalService) ServiceManagerExt.getOrNull(serviceManager2, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService2 == null || (iABTestServiceAbTestService2 = iExternalService2.abTestService()) == null || !iABTestServiceAbTestService2.aigcUgcFusionFollowDefault()) {
            return false;
        }
        String str2 = "";
        if (aweme != null && (awemeAigcStruct = aweme.aigcInfo) != null && (str = awemeAigcStruct.extra) != null) {
            try {
                jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("resource_type", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            } catch (Exception e) {
                e = e;
                strOptString = "";
            }
            try {
                iOptInt = jSONObject.optInt("is_ugc_fusion");
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.w.new50", "shouldFusionFollowRecord", "java/lang/Exception", ProfileManager.VERSION);
                str2 = strOptString;
                strOptString = str2;
                iOptInt = 0;
                if (C0GY3.LIZ == 2) {
                }
                return true;
            }
        } else {
            strOptString = str2;
            iOptInt = 0;
        }
        if ((C0GY3.LIZ == 2 || strOptString.length() != 0) && iOptInt == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData LJIILJJIL(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean r19, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow r20, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType r21, com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            r5 = r20
            java.lang.String r0 = "<this>"
            r2 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "objectType"
            r7 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r3 = new com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData
            r4 = 0
            r1 = r22
            if (r5 != 0) goto L2b
            boolean r0 = LJIILIIL(r1, r2)
            if (r0 == 0) goto L5e
            boolean r0 = LJIIJ(r2)
            if (r0 == 0) goto L52
            boolean r0 = X.C0GY3.LIZ()
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_TOOLS
        L2b:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r8 = LJI(r2)
            if (r8 != 0) goto L37
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r8 = LJIILL(r2)
        L37:
            r9 = 0
            boolean r19 = LJIILIIL(r1, r2)
            r10 = r9
            r11 = r9
            r12 = r9
            r13 = r9
            r14 = r9
            r15 = r9
            r16 = r9
            r17 = r9
            r18 = r9
            r20 = r9
            r21 = r9
            r22 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r3
        L52:
            boolean r0 = X.C0GY3.LIZ()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_TOOLS
            goto L2b
        L5b:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING
            goto L2b
        L5e:
            r5 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GY1.LJIILJJIL(com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType, com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData");
    }
}
