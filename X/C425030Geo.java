package X;

import O.O;
import X.C0GF5;
import X.C0GHA;
import X.C0GYJ;
import X.C2268221DjV;
import X.C425030Geo;
import X.C425070Ges;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.aigc.ab.AigcCoreMobOptimizeForCloudEdit;
import com.ss.android.ugc.aweme.aigc.net.params.AssembleRequestParams;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.pixelplastic.config.VideoTemplateAigcParseFromNode;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Geo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425030Geo {
    public static final List<Pair<String, String>> LJ(String str) {
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        String strOptString;
        boolean z;
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("Result");
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject2 != null && (itKeys2 = jSONObjectOptJSONObject2.keys()) != null) {
                        while (itKeys2.hasNext()) {
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(itKeys2.next());
                            if (jSONObjectOptJSONObject3 != null && (strOptString = jSONObjectOptJSONObject3.optString("ImageUrl")) != null) {
                                if (strOptString.length() <= 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    arrayList.add(TuplesKt.to(next, strOptString));
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pix.aig.aig10", "paaigfres", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, O.C("parseAigcResult error ", e.getMessage()));
            return new ArrayList();
        }
    }

    public static final boolean LIZLLL(List<AigcSlotParams> list, AigcItem aigcItem) {
        String str;
        String preAigcResult;
        boolean z;
        List<String> imagePathList = aigcItem.getImagePathList();
        String str2 = null;
        if (imagePathList != null) {
            str = (String) CollectionsKt___CollectionsKt.first((List) imagePathList);
        } else {
            str = null;
        }
        AigcItem aigcItemLIZIZ = C425070Ges.LIZIZ(str, aigcItem);
        if (aigcItemLIZIZ != null) {
            preAigcResult = aigcItemLIZIZ.getPreAigcResult();
        } else {
            preAigcResult = null;
        }
        aigcItem.setPreAigcResult(preAigcResult);
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hitAigcCache ");
        String preAigcResult2 = aigcItem.getPreAigcResult();
        if (preAigcResult2 != null && preAigcResult2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(!z);
        sb.append(" it.imagePath：");
        List<String> imagePathList2 = aigcItem.getImagePathList();
        if (imagePathList2 != null) {
            str2 = (String) CollectionsKt___CollectionsKt.first((List) imagePathList2);
        }
        sb.append(str2);
        sb.append(" aigc.preAigcResult:");
        sb.append(aigcItem.getPreAigcResult());
        ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
        String preAigcResult3 = aigcItem.getPreAigcResult();
        if (preAigcResult3 == null || preAigcResult3.length() == 0) {
            return false;
        }
        String uuid = aigcItem.getUuid();
        if (uuid == null) {
            uuid = "";
        }
        String preAigcResult4 = aigcItem.getPreAigcResult();
        Intrinsics.checkNotNull(preAigcResult4);
        LJFF(uuid, preAigcResult4, list);
        return true;
    }

    public static final void LJFF(String str, String str2, List list) {
        Object next;
        String str3;
        String strLIZ;
        String preAigcResult;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            List<AigcItem> aigcItems = ((AigcSlotParams) it.next()).getAigcItems();
            if (aigcItems != null) {
                Iterator<T> it2 = aigcItems.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((AigcItem) next).getUuid(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AigcItem aigcItem = (AigcItem) next;
                if (aigcItem != null) {
                    aigcItem.setPreAigcResult(str2);
                    List<String> imagePathList = aigcItem.getImagePathList();
                    if (imagePathList != null && (str3 = (String) CollectionsKt___CollectionsKt.first((List) imagePathList)) != null && str3.length() != 0 && (strLIZ = C425070Ges.LIZ(aigcItem)) != null && strLIZ.length() != 0 && (preAigcResult = aigcItem.getPreAigcResult()) != null && preAigcResult.length() != 0) {
                        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("putPipResultInCache getAigcKey: ");
                        sb.append(str3);
                        sb.append(C425070Ges.LIZ(aigcItem));
                        sb.append(" result : ");
                        sb.append(aigcItem.getPreAigcResult());
                        ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
                        ConcurrentHashMap<String, AigcItem> concurrentHashMap = C425070Ges.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str3);
                        sb2.append(C425070Ges.LIZ(aigcItem));
                        String strRelease = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNull(aigcItem);
                        concurrentHashMap.put(strRelease, aigcItem);
                    }
                }
            }
        }
    }

    public static final void LIZIZ(final C0GYJ input, final Function1<? super String, Unit> callbackError, final Function0<Unit> callbackSuccess) throws JSONException {
        Object objFirst;
        Object objFirst2;
        String str;
        boolean z;
        String str2;
        Object objFirst3;
        String str3;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(callbackError, "callbackError");
        Intrinsics.checkNotNullParameter(callbackSuccess, "callbackSuccess");
        final String strLIZLLL = input.LIZLLL();
        final List<AigcSlotParams> listLJFF = input.LJFF();
        final C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
        ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start aigcGoPrepareForImageTemplate creationID:");
        sb.append(strLIZLLL);
        sb.append(" scene:");
        sb.append(input.LIZJ());
        sb.append(" slots:");
        sb.append(listLJFF);
        ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        for (AigcSlotParams aigcSlotParams : listLJFF) {
            List<String> originPathList = aigcSlotParams.getOriginPathList();
            if (originPathList != null && (str3 = (String) CollectionsKt___CollectionsKt.first((List) originPathList)) != null && str3.length() != 0) {
                List<AigcItem> aigcItems = aigcSlotParams.getAigcItems();
                if (aigcItems != null && !aigcItems.isEmpty()) {
                    List<AigcItem> aigcItems2 = aigcSlotParams.getAigcItems();
                    if (aigcItems2 != null) {
                        for (AigcItem aigcItem : aigcItems2) {
                            arrayList.add(aigcItem.copy(aigcItem.uuid, aigcItem.imagePathList, aigcItem.aiPortraitList, aigcItem.preAigcID, aigcItem.preAigcPath, aigcItem.preAigcJson, aigcItem.preAigcResult, aigcItem.preAigcCoverResult, aigcItem.aigcParams, aigcItem.preAigcTextResult, aigcItem.presetKeyId, aigcItem.aiType, aigcItem.aigcCreateRoleType, aigcItem.cacheRuleIgnoreOriginPath));
                        }
                    }
                } else {
                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "start aigcGoPrepare items is null ");
                    callbackError.invoke("items is null");
                    return;
                }
            } else {
                ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "start aigcGoPrepare originPath is null ");
                callbackError.invoke("origin path is null");
                return;
            }
        }
        ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("processAigcItem size ");
        sb2.append(arrayList.size());
        ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb2));
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AigcItem aigcItem2 = (AigcItem) it.next();
                String preAigcJson = aigcItem2.getPreAigcJson();
                if (preAigcJson == null || preAigcJson.length() == 0) {
                    String preAigcID = aigcItem2.getPreAigcID();
                    if (preAigcID == null || preAigcID.length() == 0) {
                        if (!LIZLLL(listLJFF, aigcItem2)) {
                            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "has invalid item return");
                            callbackError.invoke("has invalid item");
                            return;
                        }
                    }
                }
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!LIZLLL(listLJFF, (AigcItem) next)) {
                arrayList2.add(next);
            }
        }
        ToolsLogBusiness.AigcCore aigcCore3 = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("needAigcItem size ");
        sb3.append(arrayList2.size());
        ToolsLogUtil.i(aigcCore3, StringBuilderCache.release(sb3));
        if (arrayList2.isEmpty()) {
            ToolsLogUtil.i(aigcCore3, "all has cache return");
            callbackSuccess.invoke();
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            AigcItem aigcItem3 = (AigcItem) next2;
            List<String> imagePathList = aigcItem3.getImagePathList();
            if (imagePathList != null && (objFirst3 = CollectionsKt___CollectionsKt.first((List<? extends Object>) imagePathList)) != null) {
                str = C425070Ges.LIZJ.get(objFirst3);
            } else {
                str = null;
            }
            ToolsLogBusiness.AigcCore aigcCore4 = ToolsLogBusiness.AigcCore.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("hitImageTos ");
            if (str != null) {
                z = true;
            } else {
                z = false;
            }
            sb4.append(z);
            sb4.append(" it.imagePath：");
            List<String> imagePathList2 = aigcItem3.getImagePathList();
            if (imagePathList2 != null) {
                str2 = (String) CollectionsKt___CollectionsKt.first((List) imagePathList2);
            } else {
                str2 = null;
            }
            sb4.append(str2);
            sb4.append(" it.imageTos:");
            sb4.append(str);
            ToolsLogUtil.i(aigcCore4, StringBuilderCache.release(sb4));
            if (str == null || str.length() == 0) {
                arrayList3.add(next2);
            }
        }
        HashSet hashSet = new HashSet();
        final ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            List<String> imagePathList3 = ((AigcItem) next3).getImagePathList();
            if (imagePathList3 != null) {
                objFirst2 = CollectionsKt___CollectionsKt.first((List<? extends Object>) imagePathList3);
            } else {
                objFirst2 = null;
            }
            if (hashSet.add(objFirst2)) {
                arrayList4.add(next3);
            }
        }
        if (arrayList4.isEmpty()) {
            LIZJ(callbackError, c0ghaLIZIZ, strLIZLLL, arrayList2, listLJFF, input, callbackSuccess);
            return;
        }
        C0GFD c0gfdLIZJ = input.LIZJ();
        final ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            List<String> imagePathList4 = ((AigcItem) it5.next()).getImagePathList();
            if (imagePathList4 == null || (objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) imagePathList4)) == null) {
                objFirst = "";
            }
            arrayList5.add(objFirst);
        }
        ToolsLogBusiness.AigcCore aigcCore5 = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("tosInput:");
        sb5.append(arrayList5);
        ToolsLogUtil.i(aigcCore5, StringBuilderCache.release(sb5));
        c0ghaLIZIZ.LJIILLIIL(c0gfdLIZJ, arrayList5, new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$uploadToTos$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) throws JSONException {
                String str4;
                List<? extends String> tosOutput = list;
                Intrinsics.checkNotNullParameter(tosOutput, "tosOutput");
                ToolsLogBusiness.AigcCore aigcCore6 = ToolsLogBusiness.AigcCore.INSTANCE;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("tosOutput:");
                sb6.append(tosOutput);
                ToolsLogUtil.i(aigcCore6, StringBuilderCache.release(sb6));
                if (tosOutput.size() != arrayList5.size()) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("tosList.size != tosInput.size tosOutput:");
                    sb7.append(tosOutput.size());
                    sb7.append(" tosInput size:");
                    sb7.append(arrayList5.size());
                    ToolsLogUtil.i(aigcCore6, StringBuilderCache.release(sb7));
                    callbackError.invoke("tosList.size not equall");
                } else {
                    int i = 0;
                    for (AigcItem aigcItem4 : arrayList4) {
                        String str5 = (String) CollectionsKt___CollectionsKt.getOrNull(tosOutput, i);
                        List<String> imagePathList5 = aigcItem4.getImagePathList();
                        String str6 = null;
                        if (imagePathList5 != null && (str4 = (String) CollectionsKt___CollectionsKt.first((List) imagePathList5)) != null && str4.length() != 0 && str5 != null && str5.length() != 0) {
                            C425070Ges.LIZJ.put(str4, str5);
                        }
                        ToolsLogBusiness.AigcCore aigcCore7 = ToolsLogBusiness.AigcCore.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("index:");
                        sb8.append(i);
                        sb8.append(" putImageTosInCache it.imagePath：");
                        List<String> imagePathList6 = aigcItem4.getImagePathList();
                        if (imagePathList6 != null) {
                            str6 = (String) CollectionsKt___CollectionsKt.first((List) imagePathList6);
                        }
                        sb8.append(str6);
                        sb8.append(" it.imageTos:");
                        sb8.append(str5);
                        ToolsLogUtil.i(aigcCore7, StringBuilderCache.release(sb8));
                        i++;
                    }
                    C425030Geo.LIZJ(callbackError, c0ghaLIZIZ, strLIZLLL, arrayList2, listLJFF, input, callbackSuccess);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS893S0100000_9((Function1) callbackError, 253));
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(X.C0GYJ r19, kotlin.jvm.functions.Function1<? super X.C425060Ger, kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse, ? super X.C0GQE, kotlin.Unit> r22) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C425030Geo.LIZ(X.0GYJ, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2):void");
    }

    public static final void LIZJ(final Function1 function1, final C0GHA c0gha, final String str, final List list, final List list2, final C0GYJ c0gyj, final Function0 function0) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object obj;
        String str2;
        Object objFirst;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            String str3 = "";
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AigcItem aigcItem = (AigcItem) next;
            ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index:");
            sb.append(i);
            sb.append(" aigcItem:");
            sb.append(aigcItem);
            ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
            String uuid = aigcItem.getUuid();
            if (uuid == null) {
                uuid = "";
            }
            List<String> imagePathList = aigcItem.getImagePathList();
            if (imagePathList == null || (objFirst = CollectionsKt___CollectionsKt.first((List<? extends Object>) imagePathList)) == null || (str2 = C425070Ges.LIZJ.get(objFirst)) == null) {
                str2 = "";
            }
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
            String preAigcID = aigcItem.getPreAigcID();
            if (preAigcID == null) {
                preAigcID = "";
            }
            String preAigcJson = aigcItem.getPreAigcJson();
            if (preAigcJson != null) {
                str3 = preAigcJson;
            }
            arrayList.add(new C425050Geq(uuid, listListOf, null, preAigcID, str3, ""));
            i = i2;
        }
        Lazy lazy = AssembleRequestParams.LIZ;
        C0GFD config = c0gyj.LIZJ();
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            JSONObject jSONObject = new JSONObject();
            if (AigcCoreMobOptimizeForCloudEdit.LIZ()) {
                obj = config.LIZLLL().LIZ;
            } else {
                obj = "dy-template";
            }
            jSONObject.put("User", obj);
            jSONObject.put("Application", "FunctionWorkflow");
            jSONObject.put("Uploader", "aweme_aigc_tmpl");
            jSONObject.put("TaskList", "realtime_aweme_aigc_tmpl");
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C425050Geq c425050Geq = (C425050Geq) it2.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("Type", SyncSampleEntry.TYPE);
                jSONObject3.put("Id", c425050Geq.LJFF());
                jSONObject3.put("Application", "EffectWorkflow");
                JSONObject jSONObject4 = new JSONObject();
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put("tos://" + ((String) CollectionsKt___CollectionsKt.first((List) c425050Geq.LIZIZ())));
                jSONObject4.put("Images", jSONArray2);
                if (c425050Geq.LJ().length() > 0) {
                    jSONObject4.put("Source", "loki://" + c425050Geq.LJ());
                }
                if (c425050Geq.LIZLLL().length() > 0) {
                    jSONObject4.put("RawGraph", c425050Geq.LIZLLL());
                }
                if (c425050Geq.LIZJ().length() > 0) {
                    jSONObject4.put("Params", new JSONObject(c425050Geq.LIZJ()));
                }
                jSONObject3.put("ParamJSON", jSONObject4);
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("Graph", jSONArray);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("FormatErrorCode", 1);
            jSONObject2.put("ExtraParam", jSONObject5);
            if (AigcCoreMobOptimizeForCloudEdit.LIZ()) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("UserScene", config.LJFF());
                jSONObject6.put("UserSceneCount", arrayList.size());
                jSONObject2.put("UserMonitor", jSONObject6);
            }
            jSONObject.put("ParamJson", jSONObject2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.ne.par2.ass22", "ass2temrep", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "assembleTemplateRequestParams error  " + e.getMessage());
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        c0gha.LIZIZ(c0gyj.LIZJ(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, list.size(), new Function1<C0GF5, Unit>() { // from class: com.ss.android.ugc.aweme.pixelplastic.aigc.AigcTemplatePrepareKt$aigcSyncPip$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0GF5 c0gf5) {
                List<Pair<String, String>> listLJ;
                ArrayList arrayList2;
                int length;
                JSONObject jSONObject7;
                C0GF5 aigcModel = c0gf5;
                Intrinsics.checkNotNullParameter(aigcModel, "aigcModel");
                if (aigcModel.LIZIZ() == null) {
                    ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigcSyncPictureToPicture failed error is server fail");
                    function1.invoke("error is server fail");
                } else {
                    C0GHA c0gha2 = c0gha;
                    String str4 = str;
                    List<AigcItem> list3 = list;
                    List<AigcSlotParams> list4 = list2;
                    C0GYJ c0gyj2 = c0gyj;
                    Function0<Unit> function02 = function0;
                    Function1<String, Unit> function12 = function1;
                    String strLIZIZ = aigcModel.LIZIZ();
                    if (strLIZIZ != null) {
                        if (((Boolean) VideoTemplateAigcParseFromNode.LIZ.getValue()).booleanValue()) {
                            try {
                                arrayList2 = new ArrayList();
                                JSONArray jSONArray3 = JSONObjectProtectorUtils.getJSONArray(new JSONObject(new JSONObject(strLIZIZ).optString("VeditOutput")), "Output");
                                int length2 = jSONArray3.length();
                                for (int i3 = 0; i3 < length2; i3++) {
                                    JSONObject jSONObject8 = JSONArrayProtectorUtils.getJSONObject(jSONArray3, i3);
                                    String strOptString = jSONObject8.optString("NodeId");
                                    JSONArray jSONArrayOptJSONArray = jSONObject8.optJSONArray("Output");
                                    String strOptString2 = "";
                                    if (jSONArrayOptJSONArray != null) {
                                        length = jSONArrayOptJSONArray.length();
                                    } else {
                                        length = 0;
                                    }
                                    for (int i4 = 0; i4 < length; i4++) {
                                        if (jSONArrayOptJSONArray != null && (jSONObject7 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i4)) != null) {
                                            strOptString2 = jSONObject7.optString("ImageUrl");
                                        } else {
                                            strOptString2 = null;
                                        }
                                    }
                                    if (strOptString2 != null && strOptString2.length() != 0 && strOptString != null && strOptString.length() != 0) {
                                        arrayList2.add(TuplesKt.to(strOptString, strOptString2));
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pix.aig.aig10", "paaigpicfnod", "java/lang/Exception", ProfileManager.VERSION);
                                arrayList2 = new ArrayList();
                            }
                            boolean zIsEmpty = arrayList2.isEmpty();
                            listLJ = arrayList2;
                            if (zIsEmpty) {
                                ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc result from result by node empty");
                                listLJ = C425030Geo.LJ(strLIZIZ);
                            }
                        } else {
                            ToolsLogUtil.i(ToolsLogBusiness.AigcCore.INSTANCE, "aigc result from result");
                            listLJ = C425030Geo.LJ(strLIZIZ);
                        }
                        if (listLJ.size() < list3.size()) {
                            ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("aigc result size not valid, result: ");
                            sb2.append(listLJ.size());
                            sb2.append(" count = ");
                            sb2.append(list3.size());
                            ToolsLogUtil.i(aigcCore2, StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("aigc result size not valid, result: ");
                            sb3.append(listLJ.size());
                            function12.invoke(StringBuilderCache.release(sb3));
                        } else {
                            ToolsLogBusiness.AigcCore aigcCore3 = ToolsLogBusiness.AigcCore.INSTANCE;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("aigc result creationId = ");
                            sb4.append(str4);
                            ToolsLogUtil.i(aigcCore3, StringBuilderCache.release(sb4));
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AigcTemplatePrepareKt$handleAigcSuccess$1$1(listLJ, c0gha2, c0gyj2, C2268221DjV.LIZ().LJJIJL().LIZIZ(str4, DraftResourceType.TEMPLATE_AIGC), list4, function12, function02, null), 3, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS893S0100000_9(function1, 251));
    }
}
