package com.bytedance.android.annie.resource;

import X.AbstractC1534390pvG;
import X.C1531460pqX;
import X.C1531470pqY;
import X.C1534320pv9;
import X.C1534330pvA;
import X.C1537550q0M;
import X.C1537810q0m;
import X.InterfaceC1537800q0l;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.web.resource.ForestWebHelper;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ResourceLoaderHelper {
    public static final ResourceLoaderHelper LIZ = new ResourceLoaderHelper();
    public static final C1537550q0M LIZIZ = AnnieConfigSettingKeys.FOREST_MEM_CACHE_CONFIG.LIZ();

    @JvmStatic
    public static final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LLIIIILZ(url);
    }

    @JvmStatic
    public static final boolean LJFF(String str) {
        if (str == null) {
            return false;
        }
        ResourceLoaderHelper resourceLoaderHelper = LIZ;
        List<String> listLIZ = AnnieConfigSettingKeys.GECKO_LOADER_TTNET_ENGINE_DISALLOW_LIST.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "GECKO_LOADER_TTNET_ENGINE_DISALLOW_LIST.value");
        resourceLoaderHelper.getClass();
        return LJ(str, listLIZ);
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(boolean z) {
        if (z) {
            Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_ENABLE_FOREST_SESSION.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "LIVE_HYBRID_ENABLE_FOREST_SESSION.value");
            if (boolLIZ.booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(IHybridComponent.HybridType containerType) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        int i = C1537810q0m.LIZ[containerType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ.LIZJ();
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZIZ.LIZ();
    }

    @JvmStatic
    public static final C1534330pvA LIZIZ(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LJJJZ(url, str);
    }

    public static boolean LJ(String str, List list) {
        for (Object obj : list) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) obj, false, 2, (Object) null)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final AbstractC1534390pvG LJII(String url, RequestConfig config) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        return ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LJJIL(url, config);
    }

    @JvmStatic
    public static final String LIZLLL(String url, RequestConfig config) {
        AbstractC1534390pvG abstractC1534390pvGLJJIL;
        C1531460pqX c1531460pqXLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1537800q0l interfaceC1537800q0l = (InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host");
        if (interfaceC1537800q0l.LJJLJLI(url) && (abstractC1534390pvGLJJIL = interfaceC1537800q0l.LJJIL(url, config)) != null && (c1531460pqXLIZIZ = abstractC1534390pvGLJJIL.LIZIZ()) != null && (str = c1531460pqXLIZIZ.LIZ) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    @JvmStatic
    public static final AbstractC1534390pvG LJI(String url, RequestConfig config, Function1<? super C1531470pqY, Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LJIJI(url, config, callback);
    }

    @JvmStatic
    public static final boolean LJIIIZ(String str, IHybridComponent.HybridType containerType, String str2) {
        Pair pair;
        boolean z;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        if (str == null || (Annie.LJIIIZ(InterfaceC1537800q0l.class, "host") instanceof C1534320pv9)) {
            return false;
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.FORCE_USE_FOREST.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "FORCE_USE_FOREST.value");
        if (boolLIZ.booleanValue()) {
            return true;
        }
        Boolean boolLIZ2 = AnnieConfigSettingKeys.DISABLE_FOREST_LOADER.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "DISABLE_FOREST_LOADER.value");
        if (boolLIZ2.booleanValue()) {
            return false;
        }
        int[] iArr = C1537810q0m.LIZ;
        int i = iArr[containerType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ResourceLoaderHelper resourceLoaderHelper = LIZ;
                List<String> listLIZ = AnnieConfigSettingKeys.GECKO_LOADER_DISALLOW_LIST.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ, "GECKO_LOADER_DISALLOW_LIST.value");
                resourceLoaderHelper.getClass();
                if (LJ(str, listLIZ)) {
                    return false;
                }
            }
        } else {
            ResourceLoaderHelper resourceLoaderHelper2 = LIZ;
            List<String> listLIZ2 = AnnieConfigSettingKeys.GECKO_LOADER_DISALLOW_LIST_LYNX.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ2, "GECKO_LOADER_DISALLOW_LIST_LYNX.value");
            resourceLoaderHelper2.getClass();
            if (LJ(str, listLIZ2)) {
                return false;
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        if (Intrinsics.areEqual(str2, "forest")) {
            return true;
        }
        if (Intrinsics.areEqual(str2, "default")) {
            return false;
        }
        int i2 = iArr[containerType.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                ResourceLoaderHelper resourceLoaderHelper3 = LIZ;
                List<String> listLIZ3 = AnnieConfigSettingKeys.GECKO_LOADER_WHITE_LIST.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ3, "GECKO_LOADER_WHITE_LIST.value");
                resourceLoaderHelper3.getClass();
                if (LJ(str, listLIZ3)) {
                    return true;
                }
                Iterator<String> it = ForestWebHelper.LIZ().LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null) && ForestWebHelper.LIZ().LIZ() > 0) {
                            Boolean bool = Boolean.TRUE;
                            if (ForestWebHelper.LIZ().LIZ() != 3 && ForestWebHelper.LIZ().LIZ() != 4) {
                                z = false;
                            } else {
                                z = true;
                            }
                            pair = new Pair(bool, Boolean.valueOf(z));
                        }
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        pair = new Pair(bool2, bool2);
                        break;
                    }
                }
                if (((Boolean) pair.getFirst()).booleanValue()) {
                    return true;
                }
            }
        } else {
            ResourceLoaderHelper resourceLoaderHelper4 = LIZ;
            List<String> listLIZ4 = AnnieConfigSettingKeys.GECKO_LOADER_WHITE_LIST_LYNX.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ4, "GECKO_LOADER_WHITE_LIST_LYNX.value");
            resourceLoaderHelper4.getClass();
            if (LJ(str, listLIZ4)) {
                return true;
            }
        }
        return false;
    }

    public static int preload$default(String str, JSONObject jSONObject, String source, String bizKey, String str2, String str3, IHybridComponent.HybridType hybridType, int i, Object obj) {
        IHybridComponent.HybridType hybridType2 = hybridType;
        String str4 = str2;
        String str5 = null;
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) == 0) {
            str5 = str3;
        }
        if ((i & 64) != 0) {
            hybridType2 = IHybridComponent.HybridType.LYNX;
        }
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        Intrinsics.checkNotNullParameter(hybridType2, "hybridType");
        return ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).LJJLIIJ(hybridType2, str, source, str4, str5, bizKey, jSONObject, !LJFF(str));
    }
}
