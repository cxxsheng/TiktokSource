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

/* renamed from: X.0kpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1338910kpy extends AbstractC1338940kq1<Object> {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public final /* synthetic */ C1338950kq2<Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final C1338970kq4 LJ;
    public final C1338970kq4 LJFF;
    public final C1338970kq4 LJI;
    public final C1338970kq4 LJII;
    public final C1338970kq4 LJIIIIZZ;
    public final C1338970kq4 LJIIIZ;
    public final C1338970kq4 LJIIJ;
    public final C1338970kq4 LJIIJJI;
    public final C1338970kq4 LJIIL;

    @Override // X.InterfaceC1338980kq5
    public final void LIZ(Object obj, String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        this.LIZJ.LIZ(obj, k, type);
    }

    @Override // X.InterfaceC1338980kq5
    public final Object LIZJ(String k, KClass type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(k, "k");
        return this.LIZJ.LIZJ(k, type);
    }

    public AbstractC1338910kpy() {
        this(new LinkedHashMap());
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "trendsDetailEnterFrom", "getTrendsDetailEnterFrom()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "trendsId", "getTrendsId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "musicId", "getMusicId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "ugId", "getUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "majorUgId", "getMajorUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "minorUgId", "getMinorUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "flashMobId", "getFlashMobId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "flashMobTitle", "getFlashMobTitle()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(AbstractC1338910kpy.class, "originalMaterial", "getOriginalMaterial()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        LJIILIIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1338910kpy(Map<String, Object> map) {
        super(0);
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZJ = new C1338950kq2<>(map);
        this.LIZLLL = map;
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
        int i = C1ACM.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("trends_detail_enter_from", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJ = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
        int i2 = C1ACN.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("trends_id", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJFF = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Long.class);
        int i3 = C1ACO.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("music_id", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJI = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Long.class);
        int i4 = C1ACP.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("ug_id", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJII = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(Long.class);
        int i5 = C1ACQ.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("major_ug_id", orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIIIIZZ = c1338970kq45;
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Long.class);
        int i6 = C1ACR.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("minor_ug_id", orCreateKotlinClass6);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIIIZ = c1338970kq46;
        PropertyInitMode propertyInitMode7 = this.LIZ;
        KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(String.class);
        int i7 = C1ACS.LIZ[propertyInitMode7.ordinal()];
        if (i7 != 1 && i7 != 2 && i7 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq47 = new C1338970kq4("flash_mob_id", orCreateKotlinClass7);
        ((ArrayList) this.LIZIZ).add(c1338970kq47);
        this.LJIIJ = c1338970kq47;
        PropertyInitMode propertyInitMode8 = this.LIZ;
        KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(String.class);
        int i8 = C1ACT.LIZ[propertyInitMode8.ordinal()];
        if (i8 != 1 && i8 != 2 && i8 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq48 = new C1338970kq4("flash_mob_title", orCreateKotlinClass8);
        ((ArrayList) this.LIZIZ).add(c1338970kq48);
        this.LJIIJJI = c1338970kq48;
        PropertyInitMode propertyInitMode9 = this.LIZ;
        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(String.class);
        int i9 = C1AC4.LIZ[propertyInitMode9.ordinal()];
        if (i9 != 1 && i9 != 2 && i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq49 = new C1338970kq4("original_material", orCreateKotlinClass9);
        ((ArrayList) this.LIZIZ).add(c1338970kq49);
        this.LJIIL = c1338970kq49;
    }
}
