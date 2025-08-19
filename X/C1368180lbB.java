package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0lbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368180lbB {
    public static final List<AdjustmentData> LIZ = new ArrayList();
    public static boolean LIZIZ;
    public static Function1<? super List<AdjustmentData>, Unit> LIZJ;
    public static Function1<? super String, Unit> LIZLLL;

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LIZJ(new ToolsLogBusiness() { // from class: X.0lfB
        }, msg);
    }

    public static void LIZ(C0GDR effectPlatform, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        LIZIZ("[AdjustmentDataManager]: fetchData");
        ArrayList arrayList = (ArrayList) LIZ;
        if (!arrayList.isEmpty()) {
            LIZIZ("[AdjustmentDataManager]: has cache return");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AdjustmentData adjustmentData = (AdjustmentData) it.next();
                AdjustmentData adjustmentDataCopy = adjustmentData.copy(adjustmentData.filterBean, adjustmentData.intensity, adjustmentData.f68default, adjustmentData.slideTypeDoubleDirection, adjustmentData.state, adjustmentData.cancel);
                Intrinsics.checkNotNullParameter(adjustmentDataCopy, "<this>");
                adjustmentDataCopy.setIntensity(0.0f);
                adjustmentDataCopy.setState(FilterState.FILTER_STATE_UNKNOWN);
                arrayList2.add(adjustmentDataCopy);
            }
            if (function1 != null) {
                function1.invoke(arrayList2);
                return;
            }
            return;
        }
        if (LIZIZ) {
            LIZIZ("[AdjustmentDataManager]: isFetching return");
            LIZJ = function1;
            LIZLLL = function12;
        } else {
            LIZIZ = true;
            effectPlatform.LJJJIL(new IFetchEffectChannelListener() { // from class: X.0lbC
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                public final void onFail(ExceptionResult exceptionResult) {
                    String msg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AdjustmentDataManager [onFail]: ");
                    sb.append(exceptionResult);
                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
                    C1368180lbB.LIZIZ = false;
                    Function1<? super String, Unit> function13 = C1368180lbB.LIZLLL;
                    if (function13 != null) {
                        if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                            msg = "no msg";
                        }
                        function13.invoke(msg);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Collection] */
                /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                    List<Effect> all_category_effects;
                    ?? EmptyList;
                    List<Effect> all_category_effects2;
                    int iIntValue;
                    Object objCreateFailure;
                    Object objCreateFailure2;
                    boolean zBooleanValue;
                    Object objCreateFailure3;
                    float fFloatValue;
                    String string;
                    String string2;
                    EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AdjustmentDataManager [onSuccess]: response:");
                    sb.append(effectChannelResponse2);
                    C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
                    C1368180lbB.LIZIZ = false;
                    if (effectChannelResponse2 != null && (all_category_effects = effectChannelResponse2.getAll_category_effects()) != null && !all_category_effects.isEmpty()) {
                        if (effectChannelResponse2 != null && (all_category_effects2 = effectChannelResponse2.getAll_category_effects()) != null) {
                            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(all_category_effects2, 10));
                            for (Effect effect : all_category_effects2) {
                                Intrinsics.checkNotNullParameter(effect, "<this>");
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(effect.getEffect_id());
                                if (intOrNull != null) {
                                    iIntValue = intOrNull.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                String resource_id = effect.getResource_id();
                                String extra = effect.getExtra();
                                String name = effect.getName();
                                ToolsUrlModel toolsUrlModel = new ToolsUrlModel();
                                toolsUrlModel.LIZJ(effect.getFile_url().getUri());
                                toolsUrlModel.LIZLLL(effect.getFile_url().getUrl_list());
                                List<String> tags = effect.getTags();
                                if (tags == null) {
                                    tags = new ArrayList<>();
                                }
                                try {
                                    objCreateFailure = Uri.parse((String) CollectionsKt___CollectionsKt.first((List) effect.getIcon_url().getUrl_list()));
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                C1368780lc9 c1368780lc9 = new C1368780lc9(iIntValue, resource_id, name, "", "", toolsUrlModel, tags, "", (Uri) objCreateFailure, extra);
                                FilterBean filterBean = new FilterBean();
                                C1368750lc6.LIZLLL(filterBean, c1368780lc9);
                                try {
                                    String extra2 = effect.getExtra();
                                    if (extra2 == null) {
                                        extra2 = "";
                                    }
                                    Object objOpt = new JSONObject(extra2).opt("bidirectional_slider_enabled");
                                    if (objOpt != null && (string2 = objOpt.toString()) != null) {
                                        objCreateFailure2 = Boolean.valueOf(Boolean.parseBoolean(string2));
                                    } else {
                                        objCreateFailure2 = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th2) {
                                    objCreateFailure2 = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                    objCreateFailure2 = null;
                                }
                                Boolean bool = (Boolean) objCreateFailure2;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                try {
                                    String extra3 = effect.getExtra();
                                    if (extra3 == null) {
                                        extra3 = "";
                                    }
                                    Object objOpt2 = new JSONObject(extra3).opt("default_value");
                                    if (objOpt2 != null && (string = objOpt2.toString()) != null) {
                                        objCreateFailure3 = Float.valueOf(Float.parseFloat(string));
                                    } else {
                                        objCreateFailure3 = null;
                                    }
                                    Result.m1866constructorimpl(objCreateFailure3);
                                } catch (Throwable th3) {
                                    objCreateFailure3 = ResultKt.createFailure(th3);
                                    Result.m1866constructorimpl(objCreateFailure3);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure3)) {
                                    objCreateFailure3 = null;
                                }
                                Float f = (Float) objCreateFailure3;
                                if (f != null) {
                                    fFloatValue = f.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                EmptyList.add(new AdjustmentData(filterBean, 0.0f, fFloatValue, zBooleanValue, FilterState.FILTER_STATE_UNKNOWN, false));
                            }
                        } else {
                            EmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        ArrayList arrayList3 = (ArrayList) C1368180lbB.LIZ;
                        arrayList3.clear();
                        arrayList3.addAll(EmptyList);
                        Function1<? super List<AdjustmentData>, Unit> function13 = C1368180lbB.LIZJ;
                        if (function13 != null) {
                            function13.invoke(EmptyList);
                            return;
                        }
                        return;
                    }
                    Function1<? super String, Unit> function14 = C1368180lbB.LIZLLL;
                    if (function14 != null) {
                        function14.invoke("list is empty");
                    }
                }
            }, "post_editing_adjustment", false, false);
        }
    }
}
