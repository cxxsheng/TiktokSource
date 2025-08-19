package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AISuiteKeva;
import com.ss.android.ugc.aweme.property.AICreationSuiteMaxCount;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G4A, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G4A {
    public static final Map<String, Effect> LIZ = new LinkedHashMap();
    public static final Map<String, List<Effect>> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new HashMap();

    public static boolean LIZLLL(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (((LinkedHashMap) LIZ).get(effectId) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[PHI: r1
      0x004b: PHI (r1v2 com.ss.android.ugc.effectmanager.effect.model.Effect) = 
      (r1v1 com.ss.android.ugc.effectmanager.effect.model.Effect)
      (r1v8 com.ss.android.ugc.effectmanager.effect.model.Effect)
     binds: [B:5:0x001e, B:12:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final java.lang.String r7) {
        /*
            java.lang.String r4 = "effect_"
            java.lang.String r0 = "effectId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r7.length()
            r3 = 1
            if (r0 == 0) goto L7a
            kotlin.jvm.internal.Ref$BooleanRef r6 = new kotlin.jvm.internal.Ref$BooleanRef
            r6.<init>()
            java.util.Map<java.lang.String, com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = X.C0G4A.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r7)
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r1
            r5 = 0
            if (r1 != 0) goto L4b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.aicreation.AISuiteKeva.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.aicreation.AISuiteKeva.LIZ     // Catch: com.google.gson.JsonParseException -> L5d
            java.lang.Object r2 = r0.getValue()     // Catch: com.google.gson.JsonParseException -> L5d
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: com.google.gson.JsonParseException -> L5d
            com.bytedance.keva.Keva r2 = (com.bytedance.keva.Keva) r2     // Catch: com.google.gson.JsonParseException -> L5d
            java.lang.String r1 = r4.concat(r7)     // Catch: com.google.gson.JsonParseException -> L5d
            java.lang.String r0 = ""
            java.lang.String r1 = r2.getString(r1, r0)     // Catch: com.google.gson.JsonParseException -> L5d
            if (r1 == 0) goto L69
            int r0 = r1.length()     // Catch: com.google.gson.JsonParseException -> L5d
            if (r0 == 0) goto L69
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r0 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: com.google.gson.JsonParseException -> L5d
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = (com.ss.android.ugc.effectmanager.effect.model.Effect) r1     // Catch: com.google.gson.JsonParseException -> L5d
            if (r1 == 0) goto L69
        L4b:
            com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader r0 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LIZ
            r0.getClass()
            X.0GU1 r0 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LJFF()
            boolean r0 = r0.LJIJJ(r1)
            if (r0 == 0) goto L69
            r6.element = r3
            goto L69
        L5d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.aic.ais1"
            java.lang.String r2 = "gsav1ef"
            java.lang.String r1 = "com/google/gson/JsonParseException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L69:
            com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader r0 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LIZ
            r0.getClass()
            X.0GU1 r1 = com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader.LJFF()
            X.0G4B r0 = new X.0G4B
            r0.<init>()
            r1.LJIIJJI(r7, r5, r0)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0G4A.LIZ(java.lang.String):void");
    }

    public static List LIZJ(String panel, String category) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Map<String, List<Effect>> map = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        sb.append('_');
        sb.append(category);
        List list = (List) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C418540GMn.LJJIZ((Effect) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static void LIZIZ(final IFetchCategoryEffectListener iFetchCategoryEffectListener, final String panel, final String category) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        AICreationEffectDownloader.LIZ.getClass();
        C0GU1 c0gu1LJFF = AICreationEffectDownloader.LJFF();
        C413780G4f.LIZLLL(AICreationSuiteMaxCount.LIZ(), 0, 0, new IFetchCategoryEffectListener() { // from class: X.0G49
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                IFetchCategoryEffectListener iFetchCategoryEffectListener2 = iFetchCategoryEffectListener;
                if (iFetchCategoryEffectListener2 != null) {
                    iFetchCategoryEffectListener2.onFail(exceptionResult);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                List<Effect> category_effects;
                String version;
                CategoryEffectModel category_effects2;
                CategoryEffectModel category_effects3;
                List<Effect> category_effects4;
                CategoryEffectModel categoryEffects;
                CategoryPageModel categoryPageModel2 = categoryPageModel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[downloadPanelAndSingleCategoryAllEffects] onSuccess: response = ");
                if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null) {
                    category_effects = categoryEffects.getCategory_effects();
                } else {
                    category_effects = null;
                }
                sb.append(category_effects);
                StringBuilderCache.release(sb);
                IFetchCategoryEffectListener iFetchCategoryEffectListener2 = iFetchCategoryEffectListener;
                if (iFetchCategoryEffectListener2 != null) {
                    iFetchCategoryEffectListener2.onSuccess(categoryPageModel2);
                }
                if (categoryPageModel2 != null && (category_effects3 = categoryPageModel2.getCategory_effects()) != null && (category_effects4 = category_effects3.getCategory_effects()) != null) {
                    String str = panel;
                    String str2 = category;
                    Map<String, List<Effect>> map = C0G4A.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(str2);
                    String strRelease = StringBuilderCache.release(sb2);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects4, 10));
                    Iterator<T> it = category_effects4.iterator();
                    while (it.hasNext()) {
                        Effect effect = new Effect((Effect) it.next());
                        if (C418540GMn.LJJJ(effect)) {
                            C0G4A.LIZ.put(effect.getEffectId(), effect);
                            AISuiteKeva.LIZ(effect);
                        }
                        arrayList.add(effect);
                    }
                    map.put(strRelease, arrayList);
                }
                Map<String, String> map2 = C0G4A.LIZJ;
                String str3 = category;
                if (categoryPageModel2 == null || (category_effects2 = categoryPageModel2.getCategory_effects()) == null || (version = category_effects2.getVersion()) == null) {
                    version = "";
                }
                ((HashMap) map2).put(str3, version);
            }
        }, c0gu1LJFF, panel, category, (String) ((HashMap) LIZJ).get(category), null, false);
    }
}
