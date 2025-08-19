package X;

import android.content.Context;
import cn.everphoto.model.TemplateResponseItem;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsame.effectfetcher.DavinciManagerSingleton;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.ies.nle.editor_jni.NLEModelDownloader;
import com.bytedance.ies.nle.editor_jni.NLEResourceListDownloadCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.CutSourceType;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ttc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765450Ttc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, boolean z, String url, String str, C1112660ex3 listener, ICutReporter iCutReporter, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            NLETemplateSource nLETemplateSource = new NLETemplateSource(context, new CutSource(url, CutSourceType.URL), str, 8);
            nLETemplateSource.LJIIJ(DavinciManagerSingleton.LIZ.LIZIZ(context));
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            nLETemplateSource.LJIIIIZZ(new C1787100wUr(new C1787160wUx(applicationContext, null)));
            nLETemplateSource.LIZ(listener);
            nLETemplateSource.LJIIIZ(iCutReporter);
            nLETemplateSource.LJII(i);
            nLETemplateSource.LJ();
            listener.LJFF(nLETemplateSource);
            return;
        }
        TemplateSource templateSource = new TemplateSource(context, new CutSource(url, CutSourceType.URL), null, str);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        templateSource.LLJJJJJIL(new C1787100wUr(new C1787160wUx(applicationContext2, null)));
        templateSource.LLJJ(listener);
        templateSource.LLJJJJLIIL(iCutReporter);
        templateSource.LLJJJ();
        listener.LJII(templateSource);
    }

    public static void LIZ(Context context, boolean z, TemplateResponseItem templateInfo, C1112660ex3 listener, ICutReporter iCutReporter, boolean z2, int i) {
        String templateUrl;
        String md5;
        String[] effectInfo;
        String[] effectInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateInfo, "templateInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (z) {
            templateUrl = templateInfo.getNleTemplateUrl();
        } else {
            templateUrl = templateInfo.getTemplateUrl();
        }
        if (z) {
            md5 = templateInfo.getNleTemplateMd5();
        } else {
            md5 = templateInfo.getMd5();
        }
        if (templateUrl.length() == 0) {
            listener.onError(-999, "url empty");
            return;
        }
        if (z) {
            if (z2 && (effectInfo2 = templateInfo.getEffectInfo()) != null && effectInfo2.length != 0) {
                final NLEModelDownloader nLEModelDownloaderLIZIZ = DavinciManagerSingleton.LIZ.LIZIZ(context);
                nLEModelDownloaderLIZIZ.fetch(new ArrayList<>(ArraysKt___ArraysKt.toList(effectInfo2)), i, new NLEResourceListDownloadCallback() { // from class: X.0Ttd
                    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceListDownloadCallback
                    public final void onFailure(String urs, int i2, String str) {
                        Intrinsics.checkNotNullParameter(urs, "urs");
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceListDownloadCallback
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.ies.nle.editor_jni.NLEResourceListDownloadCallback
                    public final void onSuccess() {
                        nLEModelDownloaderLIZIZ.removeNLEResourceListDownloadCallback(this);
                    }
                });
            }
        } else if (z2 && (effectInfo = templateInfo.getEffectInfo()) != null && effectInfo.length != 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str : effectInfo) {
                if (StringsKt__StringsKt.indexOf$default((CharSequence) str, "effect_id=", 0, false, 6, (Object) null) != -1) {
                    arrayList.add(str);
                }
                if (StringsKt__StringsKt.indexOf$default((CharSequence) str, "resource_id=", 0, false, 6, (Object) null) != -1) {
                    arrayList2.add(str);
                }
            }
            final EffectManager effectManagerLIZLLL = EffectManagerSingleton.LIZ.LIZLLL(context, "cn");
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String strSubstring = str2.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList3.add(strSubstring);
            }
            if (!arrayList3.isEmpty()) {
                effectManagerLIZLLL.fetchEffectList(arrayList3, new IFetchEffectListListener() { // from class: X.0G1a
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        String msg;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchEffectList fail, error:");
                        if (exceptionResult != null) {
                            msg = exceptionResult.getMsg();
                        } else {
                            msg = null;
                        }
                        sb.append(msg);
                        StringBuilderCache.release(sb);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(List<Effect> list) {
                        List<Effect> list2 = list;
                        if (list2 != null && !list2.isEmpty()) {
                            EffectManager effectManager = effectManagerLIZLLL;
                            for (Effect effect : list2) {
                                if (!effectManager.isEffectDownloaded(effect)) {
                                    effectManager.fetchEffect(effect, new C412830G0o());
                                }
                            }
                        }
                    }
                });
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str3 = (String) next;
                String strSubstring2 = str3.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.indexOf$default((CharSequence) str3, "&", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strSubstring3 = str3.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null) + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                List arrayList4 = (List) linkedHashMap.get(strSubstring2);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(strSubstring2, arrayList4);
                }
                arrayList4.add(strSubstring3);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                effectManagerLIZLLL.fetchEffectList((List<String>) entry.getValue(), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("panel", entry.getKey())), new IFetchEffectListByIdsListener() { // from class: X.0G1b
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        String msg;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchResourceList fail, error:");
                        if (exceptionResult != null) {
                            msg = exceptionResult.getMsg();
                        } else {
                            msg = null;
                        }
                        sb.append(msg);
                        StringBuilderCache.release(sb);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectListResponse effectListResponse) {
                        List<Effect> data;
                        EffectListResponse effectListResponse2 = effectListResponse;
                        if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null && !data.isEmpty()) {
                            EffectManager effectManager = effectManagerLIZLLL;
                            for (Effect effect : data) {
                                if (!effectManager.isEffectDownloaded(effect)) {
                                    effectManager.fetchEffect(effect, new C412830G0o());
                                }
                            }
                        }
                    }
                });
            }
        }
        LIZIZ(context, z, templateUrl, md5, listener, iCutReporter, i);
    }
}
