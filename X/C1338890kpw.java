package X;

import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import com.ss.android.ugc.aweme.trends.ab.TrendsCollectEnhanceAB;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0kpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338890kpw extends AbstractC1338910kpy {
    public static final /* synthetic */ KProperty<Object>[] LJIL;
    public final C1338970kq4 LJIILJJIL;
    public final C1338970kq4 LJIILL;
    public final C1338970kq4 LJIILLIIL;
    public final C1338970kq4 LJIIZILJ;
    public final C1338970kq4 LJIJ;
    public final C1338970kq4 LJIJI;
    public final C1338970kq4 LJIJJ;
    public final C1338970kq4 LJIJJLI;

    public C1338890kpw() {
        this(null);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1338890kpw.class, "originalItemId", "getOriginalItemId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1338890kpw.class, "effectSdkVersion", "getEffectSdkVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1338890kpw.class, "featureBits", "getFeatureBits()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1338890kpw.class, "activityMobMap", "getActivityMobMap()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1338890kpw.class, "collectMaterial", "getCollectMaterial()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1338890kpw.class, "canCollect", "getCanCollect()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1338890kpw.class, "collectValid", "getCollectValid()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1338890kpw.class, "demonstrationContent", "getDemonstrationContent()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1338890kpw.class, "extraInfo", "getExtraInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        LJIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, propertyReference1Impl, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8};
    }

    public C1338890kpw(Object obj) {
        super(new LinkedHashMap());
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        int i = C1ACE.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("original_item_id", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJIILJJIL = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
        int i2 = C1ACF.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("effect_sdk_version", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJIILL = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
        int i3 = C1ACG.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("feature_bits", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJIILLIIL = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
        int i4 = C1ACH.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("activity_mob_map", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIIZILJ = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
        int i5 = C1ACI.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("collect_material", orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIJ = c1338970kq45;
        Object value = TrendsCollectEnhanceAB.LIZJ.getValue();
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
        int i6 = C1ACD.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    if (value != null && LIZJ("can_collect", orCreateKotlinClass6) == null) {
                        LIZ(value, "can_collect", orCreateKotlinClass6);
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (value != null) {
                LIZ(value, "can_collect", orCreateKotlinClass6);
            }
        }
        ((ArrayList) this.LIZIZ).add(new C1338970kq4("can_collect", orCreateKotlinClass6));
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Integer.class);
        int i7 = C1ACJ.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("collect_valid", orCreateKotlinClass7);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIJI = c1338970kq46;
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
        int i8 = C1ACK.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1 && i8 != 2 && i8 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq47 = new C1338970kq4("demonstration_content", orCreateKotlinClass8);
        ((ArrayList) this.LIZIZ).add(c1338970kq47);
        this.LJIJJ = c1338970kq47;
        PropertyInitMode propertyInitMode9 = this.LIZ;
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(String.class);
        int i9 = C1ACL.LIZ[propertyInitMode9.ordinal()];
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq48 = new C1338970kq4("extra_info", orCreateKotlinClass9);
        ((ArrayList) this.LIZIZ).add(c1338970kq48);
        this.LJIJJLI = c1338970kq48;
    }
}
