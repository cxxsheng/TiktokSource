package X;

import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G48, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G48 {
    public static List<? extends Effect> LIZ;
    public static List<? extends Effect> LIZIZ;
    public static final Map<String, String> LIZJ = new HashMap();

    public static void LIZ(final IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform;
        AICreationEffectDownloader.LIZ.getClass();
        EffectManager effectManager = AICreationEffectDownloader.LJFF().getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            String str = (String) ((HashMap) LIZJ).get("template");
            if (str == null) {
                str = "";
            }
            effectPlatform.LJFF("huafeng", "template", 0, 0, 0, str, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0G47
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List, java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect>] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    ?? list;
                    String version;
                    List<Effect> category_effects;
                    CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    CategoryEffectModel category_effects2 = response.getCategory_effects();
                    if (category_effects2 != null && (category_effects = category_effects2.getCategory_effects()) != null) {
                        list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects, 10));
                        Iterator it = category_effects.iterator();
                        while (it.hasNext()) {
                            list.add(new Effect((Effect) it.next()));
                        }
                    } else {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9((List) list, (List<? extends Effect>) 16));
                    Intrinsics.checkNotNullParameter(list, "list");
                    C0G48.LIZIZ = list;
                    Map<String, String> map = C0G48.LIZJ;
                    CategoryEffectModel category_effects3 = response.getCategory_effects();
                    if (category_effects3 == null || (version = category_effects3.getVersion()) == null) {
                        version = "";
                    }
                    ((HashMap) map).put("template", version);
                    IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener2 != null) {
                        iEffectPlatformBaseListener2.onSuccess(response);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    EffectPlatform effectPlatform2;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    final IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    AICreationEffectDownloader.LIZ.getClass();
                    EffectManager effectManager2 = AICreationEffectDownloader.LJFF().getEffectManager();
                    if (effectManager2 != null && (effectPlatform2 = effectManager2.getEffectPlatform()) != null) {
                        String str2 = (String) ((HashMap) C0G48.LIZJ).get("template");
                        if (str2 == null) {
                            str2 = "";
                        }
                        effectPlatform2.LJ("huafeng", "template", 0, 0, 0, str2, null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0G46
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                            /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List, java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect>] */
                            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                            public final void onSuccess(CategoryPageModel categoryPageModel2) {
                                ?? list;
                                String version;
                                List<Effect> category_effects;
                                CategoryPageModel response = categoryPageModel2;
                                Intrinsics.checkNotNullParameter(response, "response");
                                CategoryEffectModel category_effects2 = response.getCategory_effects();
                                if (category_effects2 != null && (category_effects = category_effects2.getCategory_effects()) != null) {
                                    list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects, 10));
                                    Iterator it = category_effects.iterator();
                                    while (it.hasNext()) {
                                        list.add(new Effect((Effect) it.next()));
                                    }
                                } else {
                                    list = CollectionsKt__CollectionsKt.emptyList();
                                }
                                ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9((List) list, (List<? extends Effect>) 16));
                                Intrinsics.checkNotNullParameter(list, "list");
                                C0G48.LIZIZ = list;
                                Map<String, String> map = C0G48.LIZJ;
                                CategoryEffectModel category_effects3 = response.getCategory_effects();
                                if (category_effects3 == null || (version = category_effects3.getVersion()) == null) {
                                    version = "";
                                }
                                ((HashMap) map).put("template", version);
                                IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener2;
                                if (iEffectPlatformBaseListener3 != null) {
                                    iEffectPlatformBaseListener3.onSuccess(response);
                                }
                            }

                            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                            public final void onFail(CategoryPageModel categoryPageModel2, ExceptionResult exception2) {
                                Intrinsics.checkNotNullParameter(exception2, "exception");
                                IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener2;
                                if (iEffectPlatformBaseListener3 != null) {
                                    iEffectPlatformBaseListener3.onFail(categoryPageModel2, exception2);
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    public static void LIZIZ(final IEffectPlatformBaseListener iEffectPlatformBaseListener) {
        EffectPlatform effectPlatform;
        AICreationEffectDownloader.LIZ.getClass();
        EffectManager effectManager = AICreationEffectDownloader.LJFF().getEffectManager();
        if (effectManager != null && (effectPlatform = effectManager.getEffectPlatform()) != null) {
            String str = AICreationEffectDownloader.LIZIZ;
            String str2 = AICreationEffectDownloader.LIZJ;
            String str3 = (String) ((HashMap) LIZJ).get(str2);
            if (str3 == null) {
                str3 = "";
            }
            effectPlatform.LJI(str, str2, 12, 0, 0, str3, null, new IEffectPlatformBaseListener<CategoryPageModel>() { // from class: X.0G45
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List, java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect>] */
                /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    ?? list;
                    String version;
                    List<Effect> category_effects;
                    CategoryPageModel response = categoryPageModel;
                    Intrinsics.checkNotNullParameter(response, "response");
                    CategoryEffectModel category_effects2 = response.getCategory_effects();
                    if (category_effects2 != null && (category_effects = category_effects2.getCategory_effects()) != null) {
                        list = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(category_effects, 10));
                        Iterator it = category_effects.iterator();
                        while (it.hasNext()) {
                            list.add(new Effect((Effect) it.next()));
                        }
                    } else {
                        list = CollectionsKt__CollectionsKt.emptyList();
                    }
                    ThreadExtensionKt.LIZIZ(new ALambdaS840S0100000_9((List) list, (List<? extends Effect>) 16));
                    Intrinsics.checkNotNullParameter(list, "list");
                    C0G48.LIZ = list;
                    Map<String, String> map = C0G48.LIZJ;
                    AICreationEffectDownloader.LIZ.getClass();
                    String str4 = AICreationEffectDownloader.LIZJ;
                    CategoryEffectModel category_effects3 = response.getCategory_effects();
                    if (category_effects3 == null || (version = category_effects3.getVersion()) == null) {
                        version = "";
                    }
                    ((HashMap) map).put(str4, version);
                    IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener2 != null) {
                        iEffectPlatformBaseListener2.onSuccess(response);
                    }
                }

                @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                public final void onFail(CategoryPageModel categoryPageModel, ExceptionResult exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    IEffectPlatformBaseListener<CategoryPageModel> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                    if (iEffectPlatformBaseListener2 != null) {
                        iEffectPlatformBaseListener2.onFail(categoryPageModel, exception);
                    }
                }
            });
        }
    }
}
