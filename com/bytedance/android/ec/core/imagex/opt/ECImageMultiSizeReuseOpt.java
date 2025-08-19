package com.bytedance.android.ec.core.imagex.opt;

import X.C0H05;
import X.C1886280z4p;
import X.C1886390z50;
import X.C1886610z5M;
import X.C404340FmX;
import X.C974050bLU;
import X.C974060bLV;
import X.InterfaceC1886640z5P;
import android.util.LruCache;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS10S1102000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class ECImageMultiSizeReuseOpt {
    public static final ECImageMultiSizeReuseOpt LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final C974050bLU LJ;

    public static final class InnerLruCache extends HashMap<String, List<? extends C1886390z50>> {
        public final ReadWriteLock lock = new ReentrantReadWriteLock();
        public final C1886610z5M lru;
        public final int maxSize;

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<String, List<C1886390z50>>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<String, List<C1886390z50>>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<String> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<List<C1886390z50>> getValues() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<String> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<List<C1886390z50>> values() {
            return getValues();
        }

        public /* bridge */ boolean containsKey(String str) {
            return super.containsKey((Object) str);
        }

        public /* bridge */ boolean containsValue(List<C1886390z50> list) {
            return super.containsValue((Object) list);
        }

        public /* bridge */ List<C1886390z50> get(String str) {
            return (List) super.get((Object) str);
        }

        public /* bridge */ List<C1886390z50> remove(String str) {
            return (List) super.remove((Object) str);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (!(obj instanceof String)) {
                return false;
            }
            return containsKey((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return containsValue((List<C1886390z50>) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ List<C1886390z50> get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0z5M] */
        public InnerLruCache(final int i) {
            this.maxSize = i;
            this.lru = new LruCache<String, String>(i) { // from class: X.0z5M
                @Override // android.util.LruCache
                public final void entryRemoved(boolean z, String str, String str2, String str3) {
                    String str4 = str;
                    String str5 = str2;
                    if (z && str4 != null && str5 != null) {
                        this.LIZ.removeCache(str5, str4);
                    }
                }
            };
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return get((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ List<C1886390z50> remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (!(obj instanceof String)) {
                return null;
            }
            return remove((String) obj);
        }

        public /* bridge */ List<C1886390z50> getOrDefault(String str, List<C1886390z50> list) {
            return (List) super.getOrDefault((Object) str, (String) list);
        }

        public final /* bridge */ List getOrDefault(Object obj, List list) {
            if (!(obj instanceof String)) {
                return list;
            }
            return getOrDefault((String) obj, (List<C1886390z50>) list);
        }

        public /* bridge */ boolean remove(String str, List<C1886390z50> list) {
            return super.remove((Object) str, (Object) list);
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            if (!(obj instanceof String)) {
                return obj2;
            }
            return getOrDefault((String) obj, (List<C1886390z50>) obj2);
        }

        public final void removeCache(String key, C1886390z50 value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            removeCache(key, value.LJIIL());
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (!(obj instanceof String) || !(obj2 instanceof List)) {
                return false;
            }
            return remove((String) obj, (List<C1886390z50>) obj2);
        }

        public final void removeCache(String str, String str2) {
            this.lock.writeLock().lock();
            try {
                List list = (List) get((Object) str);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C1886390z50) obj).LJIIL() != str2) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        put(str, arrayList);
                    } else {
                        remove((Object) str);
                    }
                }
            } finally {
                this.lock.writeLock().unlock();
            }
        }

        public final void putCache(String key, C1886390z50 value) {
            Object next;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.lock.writeLock().lock();
            try {
                List listEmptyList = (List) get((Object) key);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (true ^ Intrinsics.areEqual(((C1886390z50) obj).LJIIL(), value.LJIIL())) {
                        arrayList.add(obj);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if ((value.LIZIZ == 0 || value.LIZJ == 0) && mutableList.size() < listEmptyList.size()) {
                    Iterator it = listEmptyList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1886390z50 c1886390z50 = (C1886390z50) next;
                            if (Intrinsics.areEqual(c1886390z50.LJIIL(), value.LJIIL()) && c1886390z50.LIZIZ > 0 && c1886390z50.LIZJ > 0) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1886390z50 c1886390z502 = (C1886390z50) next;
                    if (c1886390z502 != null) {
                        value = c1886390z502;
                    }
                }
                mutableList.add(value);
                put(key, mutableList);
                put(value.LJIIL(), key);
            } finally {
                this.lock.writeLock().unlock();
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CacheType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CacheType[] $VALUES;
        public static final CacheType PRELOAD_REUSE_CACHE;
        public static final CacheType REUSE_CACHE;
        public static final CacheType REUSE_THUMB_CACHE;

        public static EnumEntries<CacheType> getEntries() {
            return $ENTRIES;
        }

        public static CacheType[] values() {
            return (CacheType[]) $VALUES.clone();
        }

        static {
            CacheType cacheType = new CacheType("REUSE_THUMB_CACHE", 0);
            REUSE_THUMB_CACHE = cacheType;
            CacheType cacheType2 = new CacheType("REUSE_CACHE", 1);
            REUSE_CACHE = cacheType2;
            CacheType cacheType3 = new CacheType("PRELOAD_REUSE_CACHE", 2);
            PRELOAD_REUSE_CACHE = cacheType3;
            CacheType[] cacheTypeArr = {cacheType, cacheType2, cacheType3};
            $VALUES = cacheTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cacheTypeArr);
        }

        public static CacheType valueOf(String str) {
            return (CacheType) Enum.valueOf(CacheType.class, str);
        }

        public CacheType(String str, int i) {
        }
    }

    public static boolean LIZLLL() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public final C404340FmX LIZJ() {
        return (C404340FmX) LJ.getValue(this, LIZIZ[0]);
    }

    public final InnerLruCache LJ() {
        if (LIZJ() != null) {
            return (InnerLruCache) LIZJ.getValue();
        }
        return null;
    }

    public final boolean LJI() {
        C404340FmX c404340FmXLIZJ;
        if (!LIZLLL() || (c404340FmXLIZJ = LIZJ()) == null || !Intrinsics.areEqual(c404340FmXLIZJ.LIZLLL(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        C404340FmX c404340FmXLIZJ;
        if (!LIZLLL() || (c404340FmXLIZJ = LIZJ()) == null || !Intrinsics.areEqual(c404340FmXLIZJ.LJFF(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIIZZ() {
        C404340FmX c404340FmXLIZJ;
        if (!LIZLLL() || (c404340FmXLIZJ = LIZJ()) == null || !Intrinsics.areEqual(c404340FmXLIZJ.LJI(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECImageMultiSizeReuseOpt.class, "config", "getConfig()Lcom/bytedance/android/ec/core/imagex/opt/ECSimilarConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        LIZ = new ECImageMultiSizeReuseOpt();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(13));
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt$enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_support_multi_size_reuse_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_support_multi_size_reuse_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_support_multi_size_reuse_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJ = C974060bLV.LIZJ("ec_image_multi_size_reuse_config", new C404340FmX(null, null, null, null, null, null, null, null, null), AFLambdaS335S0000000_37.get$arr$(12));
    }

    public static void LJIIJ(C1886280z4p c1886280z4p, ImageRequest imageRequest) {
        if (c1886280z4p != null && imageRequest != null) {
            C0H05 c0h05 = C0H05.LIZ;
            C0H05.LIZ.LIZ(new ALambdaS562S0200000_37(c1886280z4p, imageRequest, 0), false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt.CacheType, X.C1886390z50> LIZIZ(X.C1886380z4z r17, X.InterfaceC1886640z5P r18) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt.LIZIZ(X.0z4z, X.0z5P):kotlin.Pair");
    }

    public static Pair LJFF(InterfaceC1886640z5P interfaceC1886640z5P, int i, int i2) {
        int iIntValue;
        Integer value = interfaceC1886640z5P.LJI().getValue();
        int iIntValue2 = 0;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        Integer value2 = interfaceC1886640z5P.LIZ().getValue();
        if (value2 != null) {
            iIntValue2 = value2.intValue();
        }
        if (iIntValue > 0) {
            if (iIntValue2 > 0) {
                int i3 = (iIntValue2 * i) / i2;
                int i4 = (i2 * iIntValue) / i;
                if (i3 <= iIntValue) {
                    return new Pair(Integer.valueOf(i3), Integer.valueOf(iIntValue2));
                }
                return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(i4));
            }
            return new Pair(Integer.valueOf(iIntValue), Integer.valueOf((i2 * iIntValue) / i));
        }
        if (iIntValue2 > 0) {
            return new Pair(Integer.valueOf((i * iIntValue2) / i2), Integer.valueOf(iIntValue2));
        }
        return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    public static void LJIIIZ(C1886280z4p imageCallerContext, ImageRequest imageRequest, ImageInfo image) {
        InterfaceC1886640z5P interfaceC1886640z5PLJIIJ;
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        Intrinsics.checkNotNullParameter(image, "image");
        String string = imageRequest.getSourceUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "ec_use_multi_image_size_cache=1", false, 2, (Object) null)) {
            interfaceC1886640z5PLJIIJ = imageCallerContext.LJJI;
        } else {
            interfaceC1886640z5PLJIIJ = imageCallerContext.LJIIJ();
        }
        if (interfaceC1886640z5PLJIIJ != null) {
            int width = image.getWidth();
            int height = image.getHeight();
            C0H05 c0h05 = C0H05.LIZ;
            C0H05.LIZ.LIZ(new ALambdaS10S1102000_37(width, height, interfaceC1886640z5PLJIIJ, string, 0), false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C1886390z50 r8, X.InterfaceC1886640z5P r9, boolean r10) {
        /*
            int r5 = r8.LIZIZ
            int r2 = r8.LIZJ
            kotlin.Pair r1 = LJFF(r8, r5, r2)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r4 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            kotlin.Pair r2 = LJFF(r9, r5, r2)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r7 = -1
            r6 = 0
            r5 = 1
            if (r1 != 0) goto L8e
            if (r0 != 0) goto L8e
            if (r4 != 0) goto L9d
            if (r3 != 0) goto L9d
        L3f:
            r4 = 0
        L40:
            X.0z2L r0 = r8.getQuality()
            java.lang.Integer r0 = r0.getValue()
            r1 = 100
            r3 = 0
            if (r0 == 0) goto L8c
            int r0 = r0.intValue()
            if (r0 > 0) goto L55
            r0 = 100
        L55:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L59:
            X.0z2L r0 = r9.getQuality()
            java.lang.Integer r0 = r0.getValue()
            if (r0 == 0) goto L6e
            int r0 = r0.intValue()
            if (r0 <= 0) goto L6a
            r1 = r0
        L6a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
        L6e:
            if (r2 == 0) goto L7d
            if (r3 == 0) goto L7d
            int r1 = r2.intValue()
            int r0 = r3.intValue()
            if (r1 <= r0) goto L84
            r7 = 1
        L7d:
            if (r10 == 0) goto L9f
            if (r4 < 0) goto La6
            if (r7 < 0) goto La6
            return r5
        L84:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r0 == 0) goto L7d
            r7 = 0
            goto L7d
        L8c:
            r2 = r3
            goto L59
        L8e:
            if (r4 != 0) goto L94
            if (r3 != 0) goto L9d
        L92:
            r4 = 1
            goto L40
        L94:
            if (r4 <= 0) goto L9d
            if (r1 <= 0) goto L9d
            if (r4 < r1) goto L9d
            if (r4 != r1) goto L92
            goto L3f
        L9d:
            r4 = -1
            goto L40
        L9f:
            if (r4 > 0) goto La5
            if (r4 != 0) goto La6
            if (r7 < 0) goto La6
        La5:
            return r5
        La6:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt.LIZ(X.0z50, X.0z5P, boolean):boolean");
    }
}
