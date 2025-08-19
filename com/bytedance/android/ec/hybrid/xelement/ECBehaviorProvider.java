package com.bytedance.android.ec.hybrid.xelement;

import X.C02YL;
import X.C02YN;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ECCustomUiImage;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.BehaviorClassWarmer;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.ECFlattenUIImage;
import com.lynx.tasm.ui.image.ECFlattenUIImage2;
import com.lynx.tasm.ui.image.ECUIImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ECBehaviorProvider {
    public static final ECBehaviorProvider LIZ = new ECBehaviorProvider();
    public static final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(14));

    static {
        new LinkedHashMap();
    }

    public static List LIZ(String str, boolean z) {
        String strTakeIfNotEmpty;
        Object objCreateFailure;
        if (str != null && !ECSettingKeys.getECOM_USE_ECOM_IMAGE()) {
            try {
                Uri uri = Uri.parse(str);
                String host = uri.getHost();
                String str2 = "";
                if (host == null) {
                    host = "";
                }
                String path = uri.getPath();
                if (path != null) {
                    str2 = path;
                }
                String queryParameter = uri.getQueryParameter("use_ecom_image");
                String queryParameter2 = uri.getQueryParameter("scene_tag");
                if (queryParameter2 != null) {
                    str2 = queryParameter2;
                }
                String queryParameter3 = uri.getQueryParameter("biz_tag");
                if (queryParameter3 != null) {
                    host = queryParameter3;
                }
                if (queryParameter != null && !Intrinsics.areEqual(queryParameter, "0")) {
                    String[] strArr = {host, str2};
                    String queryParameter4 = uri.getQueryParameter("ec_mall_preload_image_opt");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (queryParameter4 != null) {
                        linkedHashMap.put("ec_mall_preload_image_opt", queryParameter4);
                    }
                    String queryParameter5 = uri.getQueryParameter("ecom_image_log_extra");
                    if (queryParameter5 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(queryParameter5)) != null) {
                        try {
                            Object objFromJson = GsonHelper.get().fromJson(strTakeIfNotEmpty, HashMap.class);
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                                if ((entry.getKey() instanceof String) && entry.getValue() != null) {
                                    Object key = entry.getKey();
                                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                                    linkedHashMap.put((String) key, entry.getValue());
                                }
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.xe.ecb5", "ecbehrep", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    ECBehaviorProvider eCBehaviorProvider = LIZ;
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    eCBehaviorProvider.getClass();
                    return LIZIZ(strArr, linkedHashMap, string, z, false);
                }
                return CollectionsKt__CollectionsKt.emptyList();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.e.hy.xe.ecb5", "ecbehrep", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static List LIZIZ(final String[] monitorTag, final Map monitorParams, String url, boolean z, final boolean z2) {
        boolean z3;
        String str;
        String str2;
        int iLIZ;
        List<C02YN> listLIZ;
        Intrinsics.checkNotNullParameter(monitorTag, "monitorTag");
        Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
        Intrinsics.checkNotNullParameter(url, "url");
        if (monitorTag.length == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            str = monitorTag[0];
        } else {
            str = null;
        }
        if (monitorTag.length == 2) {
            str2 = monitorTag[1];
        } else {
            str2 = null;
        }
        boolean z4 = !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "use_ecom_image=0", false, 2, (Object) null);
        ImageExperiments.LIZ.getClass();
        Lazy lazy = ImageExperiments.LJIIZILJ;
        List<C02YN> listLIZ2 = ((C02YL) lazy.getValue()).LIZ();
        if (listLIZ2 != null && !listLIZ2.isEmpty() && (listLIZ = ((C02YL) lazy.getValue()).LIZ()) != null) {
            for (C02YN c02yn : listLIZ) {
                if (c02yn.LIZIZ(str, str2, url)) {
                    iLIZ = c02yn.LIZ();
                    break;
                }
            }
            iLIZ = -1;
        } else {
            iLIZ = -1;
        }
        if (!z && iLIZ <= 0) {
            ArrayList arrayList = new ArrayList();
            if (z4) {
                arrayList.add(new Behavior(z2) { // from class: X.0zGN
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        ECCustomUiImage eCCustomUiImage = new ECCustomUiImage(lynxContext);
                        String[] strArr = monitorTag;
                        Map<String, ? extends Object> map = monitorParams;
                        eCCustomUiImage.setMonitorTag(strArr);
                        eCCustomUiImage.setMonitorParams(map);
                        return eCCustomUiImage;
                    }
                });
            }
            arrayList.add(new Behavior(z2) { // from class: X.0zGO
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    ECCustomUiImage eCCustomUiImage = new ECCustomUiImage(lynxContext);
                    String[] strArr = monitorTag;
                    Map<String, ? extends Object> map = monitorParams;
                    eCCustomUiImage.setMonitorTag(strArr);
                    eCCustomUiImage.setMonitorParams(map);
                    return eCCustomUiImage;
                }
            });
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        final boolean z5 = !ECAppInfoService.INSTANCE.isDyLite();
        if (iLIZ == 2) {
            if (z4) {
                arrayList2.add(new Behavior(z5) { // from class: X.0zGQ
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final BehaviorClassWarmer createClassWarmer() {
                        return new C1892980zFd();
                    }

                    @Override // com.lynx.tasm.behavior.Behavior
                    public final ShadowNode createShadowNode() {
                        return new AutoSizeImage();
                    }

                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                        ECFlattenUIImage2 eCFlattenUIImage2 = new ECFlattenUIImage2(lynxContext);
                        String[] strArr = monitorTag;
                        Map<String, Object> map = monitorParams;
                        eCFlattenUIImage2.setMonitorTag(strArr);
                        eCFlattenUIImage2.setMonitorParams(map);
                        return eCFlattenUIImage2;
                    }

                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        ECUIImage eCUIImage = new ECUIImage(lynxContext);
                        String[] strArr = monitorTag;
                        Map<String, ? extends Object> map = monitorParams;
                        eCUIImage.setMonitorTag(strArr);
                        eCUIImage.setMonitorParams(map);
                        return eCUIImage;
                    }
                });
            }
            arrayList2.add(new Behavior(z5) { // from class: X.0zGP
                @Override // com.lynx.tasm.behavior.Behavior
                public final BehaviorClassWarmer createClassWarmer() {
                    return new C1892980zFd();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new AutoSizeImage();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                    ECFlattenUIImage2 eCFlattenUIImage2 = new ECFlattenUIImage2(lynxContext);
                    String[] strArr = monitorTag;
                    Map<String, Object> map = monitorParams;
                    eCFlattenUIImage2.setMonitorTag(strArr);
                    eCFlattenUIImage2.setMonitorParams(map);
                    return eCFlattenUIImage2;
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    ECUIImage eCUIImage = new ECUIImage(lynxContext);
                    String[] strArr = monitorTag;
                    Map<String, ? extends Object> map = monitorParams;
                    eCUIImage.setMonitorTag(strArr);
                    eCUIImage.setMonitorParams(map);
                    return eCUIImage;
                }
            });
            return arrayList2;
        }
        if (z4) {
            arrayList2.add(new Behavior(z5) { // from class: X.0zGR
                @Override // com.lynx.tasm.behavior.Behavior
                public final BehaviorClassWarmer createClassWarmer() {
                    return new C1892990zFe();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final ShadowNode createShadowNode() {
                    return new AutoSizeImage();
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                    ECFlattenUIImage eCFlattenUIImage = new ECFlattenUIImage(lynxContext);
                    String[] strArr = monitorTag;
                    Map<String, Object> map = monitorParams;
                    eCFlattenUIImage.setMonitorTag(strArr);
                    eCFlattenUIImage.setMonitorParams(map);
                    return eCFlattenUIImage;
                }

                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext lynxContext) {
                    ECUIImage eCUIImage = new ECUIImage(lynxContext);
                    String[] strArr = monitorTag;
                    Map<String, ? extends Object> map = monitorParams;
                    eCUIImage.setMonitorTag(strArr);
                    eCUIImage.setMonitorParams(map);
                    return eCUIImage;
                }
            });
        }
        arrayList2.add(new Behavior(z5) { // from class: X.0zGS
            @Override // com.lynx.tasm.behavior.Behavior
            public final BehaviorClassWarmer createClassWarmer() {
                return new C1892990zFe();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoSizeImage();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                ECFlattenUIImage eCFlattenUIImage = new ECFlattenUIImage(lynxContext);
                String[] strArr = monitorTag;
                Map<String, Object> map = monitorParams;
                eCFlattenUIImage.setMonitorTag(strArr);
                eCFlattenUIImage.setMonitorParams(map);
                return eCFlattenUIImage;
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                ECUIImage eCUIImage = new ECUIImage(lynxContext);
                String[] strArr = monitorTag;
                Map<String, ? extends Object> map = monitorParams;
                eCUIImage.setMonitorTag(strArr);
                eCUIImage.setMonitorParams(map);
                return eCUIImage;
            }
        });
        return arrayList2;
    }
}
