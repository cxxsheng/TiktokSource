package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import X.C1896820zLp;
import android.util.LruCache;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoChannelPreloadInfo;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS130S1000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcGeckoTemplateCache {
    public static final /* synthetic */ KProperty[] LJI;
    public static final Lazy LJII;
    public static final C1896820zLp LJIIIIZZ;
    public boolean LIZ;
    public final LruCache<String, SlcTemplateLoadResult> LIZIZ = new LruCache<>(150);
    public final ConcurrentHashMap<String, Forest> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Set<String>> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, SlcGeckoChannelPreloadInfo> LJ = new ConcurrentHashMap<>();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(66));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcGeckoTemplateCache.class), "exprParseCache", "getExprParseCache()Ljava/util/concurrent/ConcurrentHashMap;");
        Reflection.property1(propertyReference1Impl);
        LJI = new KProperty[]{propertyReference1Impl};
        LJIIIIZZ = new C1896820zLp();
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(65));
    }

    public final SlcTemplateLoadResult LIZ(String str) {
        ISlcGeckoDebug slcGeckoDebug;
        List<Pair<String, Boolean>> selectedForestFetchers;
        ISlcGeckoConfig config = SlcGeckoTemplateMgr.INSTANCE.getConfig();
        if (config != null && (slcGeckoDebug = config.getSlcGeckoDebug()) != null && (selectedForestFetchers = slcGeckoDebug.getSelectedForestFetchers()) != null && !selectedForestFetchers.isEmpty()) {
            return null;
        }
        return this.LIZIZ.get(str);
    }

    public final List<String> LIZIZ(String str) {
        boolean z;
        int iLastIndexOf$default;
        ArrayList arrayList = new ArrayList();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Map<String, SlcTemplateLoadResult> mapSnapshot = this.LIZIZ.snapshot();
            Intrinsics.checkExpressionValueIsNotNull(mapSnapshot, "templateCache.snapshot()");
            Iterator<Map.Entry<String, SlcTemplateLoadResult>> it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                SlcGeckoLoaderHelper slcGeckoLoaderHelper = SlcGeckoLoaderHelper.INSTANCE;
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                slcGeckoLoaderHelper.getClass();
                String str2 = "";
                try {
                    int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) key, '/', 0, false, 6, (Object) null);
                    int iLastIndexOf$default3 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) key, '/', iLastIndexOf$default2 - 1, false, 4, (Object) null);
                    if (iLastIndexOf$default2 >= 0 && iLastIndexOf$default3 >= 0 && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) key, '/', iLastIndexOf$default3 - 1, false, 4, (Object) null)) >= 0) {
                        String strSubstring = key.substring(iLastIndexOf$default + 1, iLastIndexOf$default3);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        str2 = strSubstring;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcGeckoLoaderHelper", "getTemplateChannelByUrl", "java/lang/Throwable", ProfileManager.VERSION);
                    SlcDebug.assertNotPossible(th, new ALambdaS130S1000000_37(key, 0));
                }
                if (Intrinsics.areEqual(str2, str)) {
                    arrayList.add(key);
                }
            }
        }
        return arrayList;
    }

    public final void LIZJ(String str, SlcTemplateLoadResult slcTemplateLoadResult) {
        if (slcTemplateLoadResult.getRootElement() != null) {
            this.LIZIZ.put(str, SlcTemplateLoadResult.LIZ(slcTemplateLoadResult));
        }
    }
}
