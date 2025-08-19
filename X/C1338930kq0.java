package X;

import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0kq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338930kq0 extends AbstractC1338940kq1<String> {
    public static final /* synthetic */ KProperty<Object>[] LJIILJJIL;
    public final /* synthetic */ C1338950kq2<String> LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;
    public final C1338970kq4 LJFF;
    public final C1338970kq4 LJI;
    public final C1338970kq4 LJII;
    public final C1338970kq4 LJIIIIZZ;
    public final C1338970kq4 LJIIIZ;
    public final C1338970kq4 LJIIJ;
    public final C1338970kq4 LJIIJJI;
    public final C1338970kq4 LJIIL;
    public final C1338970kq4 LJIILIIL;

    public C1338930kq0() {
        throw null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1338930kq0.class, "queryType", "getQueryType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1338930kq0.class, "hashtagName", "getHashtagName()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1338930kq0.class, "chId", "getChId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1338930kq0.class, "previewId", "getPreviewId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1338930kq0.class, "clickReason", "getClickReason()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1338930kq0.class, "recAgeStage", "getRecAgeStage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1338930kq0.class, "passThroughExtras", "getPassThroughExtras()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1338930kq0.class, "effectSdkVersion", "getEffectSdkVersion()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1338930kq0.class, "featureBits", "getFeatureBits()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LJIILJJIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
    }

    public C1338930kq0(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        super(0);
        this.LIZJ = new C1338950kq2<>(linkedHashMap);
        this.LIZLLL = z;
        this.LJ = linkedHashMap;
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        int i = C2179311AAs.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("query_type", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJFF = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
        int i2 = C2179321AAt.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("hashtag_name", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJI = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
        int i3 = C2179331AAu.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("ch_id", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJII = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(String.class);
        int i4 = C2179341AAv.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("preview_id", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIIIIZZ = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
        int i5 = C2179351AAw.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("click_reason", orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIIIZ = c1338970kq45;
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
        int i6 = C2179361AAx.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("rec_age_stage", orCreateKotlinClass6);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIIJ = c1338970kq46;
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
        int i7 = C2179371AAy.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq47 = new C1338970kq4("pass_through_extras", orCreateKotlinClass7);
        ((ArrayList) this.LIZIZ).add(c1338970kq47);
        this.LJIIJJI = c1338970kq47;
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
        int i8 = C2179381AAz.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1 && i8 != 2 && i8 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq48 = new C1338970kq4("effect_sdk_version", orCreateKotlinClass8);
        ((ArrayList) this.LIZIZ).add(c1338970kq48);
        this.LJIIL = c1338970kq48;
        PropertyInitMode propertyInitMode9 = this.LIZ;
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(String.class);
        int i9 = C1AB0.LIZ[propertyInitMode9.ordinal()];
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq49 = new C1338970kq4("feature_bits", orCreateKotlinClass9);
        ((ArrayList) this.LIZIZ).add(c1338970kq49);
        this.LJIILIIL = c1338970kq49;
    }

    @Override // X.InterfaceC1338980kq5
    public final Object LIZJ(String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        return this.LIZJ.LIZJ(k, type);
    }

    @Override // X.InterfaceC1338980kq5
    public final void LIZ(Object obj, String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        this.LIZJ.LIZ(obj, k, type);
    }
}
