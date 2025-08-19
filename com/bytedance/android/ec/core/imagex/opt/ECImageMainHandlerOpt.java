package com.bytedance.android.ec.core.imagex.opt;

import X.C2118708Bq;
import X.C974070bLW;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class ECImageMainHandlerOpt {
    public static final ECImageMainHandlerOpt LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final C974070bLW LJ;
    public static C2118708Bq LJFF;

    /* loaded from: classes.dex */
    public static final class URIStruct {
        public final String LIZ;
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt$URIStruct$cache$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
                String strSubstring;
                int iIndexOf$default;
                ECImageMainHandlerOpt.URIStruct uRIStruct = this.this$0;
                uRIStruct.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = uRIStruct.LIZ;
                if (str != null && str.length() != 0 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) uRIStruct.LIZ, "?", 0, false, 6, (Object) null)) >= 0 && uRIStruct.LIZ.length() > 1) {
                    strSubstring = uRIStruct.LIZ.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = "";
                }
                Object obj = null;
                for (String str2 : StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{"&"}, false, 0, 6, (Object) null)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, obj);
                    obj = null;
                    String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null), 0);
                    if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                        linkedHashMap.put(str3, CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1));
                    }
                }
                return linkedHashMap;
            }
        });

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof URIStruct) && Intrinsics.areEqual(this.LIZ, ((URIStruct) obj).LIZ);
        }

        public final int hashCode() {
            String str = this.LIZ;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            String str = this.LIZ;
            if (str == null) {
                return "";
            }
            return str;
        }

        public URIStruct(String str) {
            this.LIZ = str;
        }

        public final String LIZ(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (String) ((Map) this.LIZIZ.getValue()).get(key);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECImageMainHandlerOpt.class, "configKeys", "getConfigKeys()Ljava/util/List;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        ECImageMainHandlerOpt eCImageMainHandlerOpt = new ECImageMainHandlerOpt();
        LIZ = eCImageMainHandlerOpt;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(11));
        LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt$enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = true;
                Object hostSettings = 1;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_main_handler_opt_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_main_handler_opt_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_main_handler_opt_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        ArrayList arrayList = new ArrayList();
        AFLambdaS335S0000000_37 isEnable = AFLambdaS335S0000000_37.get$arr$(10);
        ECImageMainHandlerOpt$configKeys$3 eCImageMainHandlerOpt$configKeys$3 = new ECImageMainHandlerOpt$configKeys$3(eCImageMainHandlerOpt);
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        LJ = new C974070bLW("ec_image_main_handler_opt_configs", arrayList, null, isEnable, eCImageMainHandlerOpt$configKeys$3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r9 != null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(final com.facebook.datasource.BaseDataSubscriber<?> r16, java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt.LIZ(com.facebook.datasource.BaseDataSubscriber, java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00db A[Catch: all -> 0x00e2, TRY_LEAVE, TryCatch #1 {all -> 0x00e2, blocks: (B:34:0x00a5, B:36:0x00af, B:44:0x00cd, B:45:0x00d1, B:39:0x00b8, B:41:0x00c4, B:48:0x00db), top: B:76:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x017f -> B:11:0x0040). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0182 -> B:11:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(java.util.List<java.lang.String> r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.opt.ECImageMainHandlerOpt.LIZIZ(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
