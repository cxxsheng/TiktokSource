package com.bytedance.android.ec.core.imagex.tmplConv;

import X.C1886500z5B;
import X.C404180FmH;
import X.C404190FmI;
import X.C404200FmJ;
import X.C404230FmM;
import X.C404260FmP;
import X.C404270FmQ;
import X.C404350FmY;
import X.C974050bLU;
import X.C974060bLV;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;

/* loaded from: classes32.dex */
public final class TmplConvConfig {
    public static final C1886500z5B LJIIJJI;
    public static final C974050bLU LJIIL;
    public static final C974050bLU LJIILIIL;
    public static final C974050bLU LJIILJJIL;
    public static final C974050bLU LJIILL;
    public static final C974050bLU LJIILLIIL;
    public static final Lazy<Boolean> LJIIZILJ;
    public static final Lazy<Boolean> LJIJ;
    public static final Lazy<Boolean> LJIJI;
    public static final Lazy<Boolean> LJIJJ;

    @SerializedName("img_static_formats")
    public final HashSet<String> LIZ;

    @SerializedName("img_anim_formats")
    public final HashSet<String> LIZIZ;

    @SerializedName("img_alpha_formats")
    public final HashSet<String> LIZJ;

    @SerializedName("origin_templates")
    public final HashMap<String, C404270FmQ> LIZLLL;

    @SerializedName("replace_obj_templates")
    public final List<C404230FmM> LJ;

    @SerializedName("replace_old_templates")
    public final HashMap<String, C404200FmJ> LJFF;

    @SerializedName("ec_common_templates")
    public final HashMap<String, C404190FmI> LJI;

    @SerializedName("replace_format")
    public final List<C404350FmY> LJII;

    @SerializedName("replace_quality")
    public final List<Object> LJIIIIZZ;

    @SerializedName("replace_templates")
    public final HashMap<String, HashMap<String, C404180FmH>> LJIIIZ;
    public final Lazy LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TmplConvConfig)) {
            return false;
        }
        TmplConvConfig tmplConvConfig = (TmplConvConfig) obj;
        return Intrinsics.areEqual(this.LIZ, tmplConvConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, tmplConvConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, tmplConvConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, tmplConvConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, tmplConvConfig.LJ) && Intrinsics.areEqual(this.LJFF, tmplConvConfig.LJFF) && Intrinsics.areEqual(this.LJI, tmplConvConfig.LJI) && Intrinsics.areEqual(this.LJII, tmplConvConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, tmplConvConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, tmplConvConfig.LJIIIZ);
    }

    public final int hashCode() {
        HashSet<String> hashSet = this.LIZ;
        int iHashCode = (hashSet == null ? 0 : hashSet.hashCode()) * 31;
        HashSet<String> hashSet2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (hashSet2 == null ? 0 : hashSet2.hashCode())) * 31;
        HashSet<String> hashSet3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (hashSet3 == null ? 0 : hashSet3.hashCode())) * 31;
        HashMap<String, C404270FmQ> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        List<C404230FmM> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        HashMap<String, C404200FmJ> map2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        HashMap<String, C404190FmI> map3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List<C404350FmY> list2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        HashMap<String, HashMap<String, C404180FmH>> map4 = this.LJIIIZ;
        return iHashCode9 + (map4 != null ? map4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TmplConvConfig(imgFormats=");
        sb.append(this.LIZ);
        sb.append(", imgAnimFormats=");
        sb.append(this.LIZIZ);
        sb.append(", alphaFormats=");
        sb.append(this.LIZJ);
        sb.append(", originTemplates=");
        sb.append(this.LIZLLL);
        sb.append(", replaceObjTemplates=");
        sb.append(this.LJ);
        sb.append(", replaceOldTemplates=");
        sb.append(this.LJFF);
        sb.append(", ecCommonTemplates=");
        sb.append(this.LJI);
        sb.append(", replaceFormats=");
        sb.append(this.LJII);
        sb.append(", replaceQuality=");
        sb.append(this.LJIIIIZZ);
        sb.append(", replaceTemplates=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashSet<String> LIZ() {
        return this.LIZJ;
    }

    public final HashMap<String, C404190FmI> LIZIZ() {
        return this.LJI;
    }

    public final HashSet<String> LIZJ() {
        return this.LIZ;
    }

    public final HashMap<String, C404270FmQ> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<C404350FmY> LJ() {
        return this.LJII;
    }

    public final List<C404230FmM> LJFF() {
        return this.LJ;
    }

    public final HashMap<String, C404200FmJ> LJI() {
        return this.LJFF;
    }

    public final HashMap<String, HashMap<String, C404180FmH>> LJII() {
        return this.LJIIIZ;
    }

    public TmplConvConfig() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    static {
        final C1886500z5B c1886500z5B = new C1886500z5B();
        LJIIJJI = c1886500z5B;
        LJIIL = C974060bLV.LIZJ("ec_image_tmpl_convergence", new TmplConvConfig(null, null, null, null, null, null, null, null, null, null), new TmplConvConfig$Companion$tmplConfig$2(c1886500z5B));
        LJIILIIL = C974060bLV.LIZJ("ec_image_format_convergence", new TmplConvConfig(null, null, null, null, null, null, null, null, null, null), new PropertyReference0Impl(c1886500z5B) { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$formatConfig$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                this.receiver.getClass();
                return Boolean.valueOf(TmplConvConfig.LJIJ.getValue().booleanValue());
            }
        });
        LJIILJJIL = C974060bLV.LIZJ("ec_tmpl_conv_global_mather", new C404260FmP(null, null, null), new TmplConvConfig$Companion$globalMather$2(c1886500z5B));
        LJIILL = C974060bLV.LIZJ("ec_edit_url_global_mather", new C404260FmP(null, null, null), new TmplConvConfig$Companion$editUrlGlobalMather$2(c1886500z5B));
        LJIILLIIL = C974060bLV.LIZJ("ec_big_image_cache_opt_config", new C404260FmP(null, null, null), new PropertyReference0Impl(c1886500z5B) { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$bigImageCacheOptMather$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                this.receiver.getClass();
                return Boolean.valueOf(TmplConvConfig.LJIJJ.getValue().booleanValue());
            }
        });
        LJIIZILJ = LazyKt__LazyJVMKt.lazy((TmplConvConfig$Companion$tmplEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$tmplEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_enable_image_tmpl_convergence", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_enable_image_tmpl_convergence", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_enable_image_tmpl_convergence", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIJ = LazyKt__LazyJVMKt.lazy((TmplConvConfig$Companion$formatEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$formatEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_enable_image_format_convergence", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_enable_image_format_convergence", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_enable_image_format_convergence", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIJI = LazyKt__LazyJVMKt.lazy((TmplConvConfig$Companion$offlineUrlTransformEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$offlineUrlTransformEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_offline_url_transform_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_offline_url_transform_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_offline_url_transform_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIJJ = LazyKt__LazyJVMKt.lazy((TmplConvConfig$Companion$bigImageCacheOptEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.tmplConv.TmplConvConfig$Companion$bigImageCacheOptEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_big_image_cache_opt_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_big_image_cache_opt_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_big_image_cache_opt_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public TmplConvConfig(HashSet<String> hashSet, HashSet<String> hashSet2, HashSet<String> hashSet3, HashMap<String, C404270FmQ> map, List<C404230FmM> list, HashMap<String, C404200FmJ> map2, HashMap<String, C404190FmI> map3, List<C404350FmY> list2, List<Object> list3, HashMap<String, HashMap<String, C404180FmH>> map4) {
        this.LIZ = hashSet;
        this.LIZIZ = hashSet2;
        this.LIZJ = hashSet3;
        this.LIZLLL = map;
        this.LJ = list;
        this.LJFF = map2;
        this.LJI = map3;
        this.LJII = list2;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = map4;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 1));
    }
}
