package X;

import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.music.api.MusicDetailApiCacheHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0kpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338880kpv extends AbstractC1338900kpx {
    public static final /* synthetic */ KProperty<Object>[] LJIL;
    public final C1338970kq4 LJIIL;
    public final C1338970kq4 LJIILIIL;
    public final C1338970kq4 LJIILJJIL;
    public final C1338970kq4 LJIILL;
    public final C1338970kq4 LJIILLIIL;
    public final C1338970kq4 LJIIZILJ;
    public final C1338970kq4 LJIJ;
    public final C1338970kq4 LJIJI;
    public transient String LJIJJ;
    public final C1338970kq4 LJIJJLI;

    public C1338880kpv() {
        this(null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1338880kpv.class, Scene.SCENE_SERVICE, "getScene()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1338880kpv.class, "clickReason", "getClickReason()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1338880kpv.class, "effectSdkVersion", "getEffectSdkVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1338880kpv.class, "featureBits", "getFeatureBits()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1338880kpv.class, "originalMaterial", "getOriginalMaterial()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1338880kpv.class, "activityMobMap", "getActivityMobMap()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1338880kpv.class, "musicDiversionReq", "getMusicDiversionReq()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1338880kpv.class, "showPriorPgcInfo", "getShowPriorPgcInfo()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1338880kpv.class, "extraInfo", "getExtraInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1338880kpv.class, "followItemId", "getFollowItemId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1338880kpv.class, "originalItemId", "getOriginalItemId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LJIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, propertyReference1Impl, propertyReference1Impl2, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
    }

    public C1338880kpv(Object obj) {
        super(new LinkedHashMap());
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        int i = C1ABU.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4(Scene.SCENE_SERVICE, orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJIIL = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i2 = C1ABV.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("click_reason", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJIILIIL = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
        int i3 = C1ABW.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("effect_sdk_version", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJIILJJIL = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
        int i4 = C1ABX.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("feature_bits", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIILL = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
        int i5 = C1AB1.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("original_material", orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIILLIIL = c1338970kq45;
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
        int i6 = C1AB2.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("activity_mob_map", orCreateKotlinClass6);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIIZILJ = c1338970kq46;
        String strLIZ = MusicDetailApiCacheHelper.LIZ();
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
        int i7 = C1ABS.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    if (strLIZ != null && LIZJ("music_diversion_req", orCreateKotlinClass7) == null) {
                        LIZ(strLIZ, "music_diversion_req", orCreateKotlinClass7);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (strLIZ != null) {
                LIZ(strLIZ, "music_diversion_req", orCreateKotlinClass7);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("music_diversion_req", orCreateKotlinClass7));
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i8 = C1ABT.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 == 3) {
                    if (LIZJ("show_prior_pgc_info", orCreateKotlinClass8) == null) {
                        LIZ(1, "show_prior_pgc_info", orCreateKotlinClass8);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                LIZ(1, "show_prior_pgc_info", orCreateKotlinClass8);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("show_prior_pgc_info", orCreateKotlinClass8));
        PropertyInitMode propertyInitMode9 = this.LIZ;
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(String.class);
        int i9 = C1AB3.LIZ[propertyInitMode9.ordinal()];
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq47 = new C1338970kq4("extra_info", orCreateKotlinClass9);
        ((ArrayList) this.LIZIZ).add(c1338970kq47);
        this.LJIJ = c1338970kq47;
        PropertyInitMode propertyInitMode10 = this.LIZ;
        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(String.class);
        int i10 = C1AB5.LIZ[propertyInitMode10.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq48 = new C1338970kq4("follow_item_id", orCreateKotlinClass10);
        ((ArrayList) this.LIZIZ).add(c1338970kq48);
        this.LJIJI = c1338970kq48;
        PropertyInitMode propertyInitMode11 = this.LIZ;
        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(String.class);
        int i11 = C1AB7.LIZ[propertyInitMode11.ordinal()];
        if (i11 != 1 && i11 != 2 && i11 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq49 = new C1338970kq4("original_item_id", orCreateKotlinClass11);
        ((ArrayList) this.LIZIZ).add(c1338970kq49);
        this.LJIJJLI = c1338970kq49;
    }
}
