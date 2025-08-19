package X;

import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.bean.PropertyInitMode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kpx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1338900kpx extends AbstractC1338940kq1<Object> {
    public static final /* synthetic */ KProperty<Object>[] LJIIJJI;
    public final /* synthetic */ C1338950kq2<Object> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final C1338970kq4 LJ;
    public String LJFF;
    public final C1338970kq4 LJI;
    public final C1338970kq4 LJII;
    public final C1338970kq4 LJIIIIZZ;
    public final C1338970kq4 LJIIIZ;
    public final C1338970kq4 LJIIJ;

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

    public final Map<String, Object> LJ() {
        return CommonUtilsKt.LJIIIZ(this.LIZLLL);
    }

    public AbstractC1338900kpx() {
        this(new LinkedHashMap());
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, "_musicId", "get_musicId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, "ugId", "getUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, "majorUgId", "getMajorUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, "minorUgId", "getMinorUgId()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, "disableMusicTurnTableReason", "getDisableMusicTurnTableReason()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(AbstractC1338900kpx.class, MiPushMessage.KEY_PASS_THROUGH, "getPassThrough()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        LJIIJJI = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    public final void LJFF(String str) {
        String string;
        this.LJFF = str;
        if (str != null) {
            string = StringsKt__StringsKt.trim((CharSequence) str).toString();
        } else {
            string = null;
        }
        this.LJ.LIZJ(this, LJIIJJI[0], string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1338900kpx(Map<String, Object> map) {
        super(0);
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZJ = new C1338950kq2<>(map);
        this.LIZLLL = map;
        PropertyInitMode propertyInitMode = this.LIZ;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
        int i = C1ABA.LIZ[propertyInitMode.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq4 = new C1338970kq4("music_id", orCreateKotlinClass);
        ((ArrayList) this.LIZIZ).add(c1338970kq4);
        this.LJ = c1338970kq4;
        PropertyInitMode propertyInitMode2 = this.LIZ;
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Long.class);
        int i2 = C1ABC.LIZ[propertyInitMode2.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq42 = new C1338970kq4("ug_id", orCreateKotlinClass2);
        ((ArrayList) this.LIZIZ).add(c1338970kq42);
        this.LJI = c1338970kq42;
        PropertyInitMode propertyInitMode3 = this.LIZ;
        KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(Long.class);
        int i3 = C1ABE.LIZ[propertyInitMode3.ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq43 = new C1338970kq4("major_ug_id", orCreateKotlinClass3);
        ((ArrayList) this.LIZIZ).add(c1338970kq43);
        this.LJII = c1338970kq43;
        PropertyInitMode propertyInitMode4 = this.LIZ;
        KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Long.class);
        int i4 = C1ABG.LIZ[propertyInitMode4.ordinal()];
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq44 = new C1338970kq4("minor_ug_id", orCreateKotlinClass4);
        ((ArrayList) this.LIZIZ).add(c1338970kq44);
        this.LJIIIIZZ = c1338970kq44;
        PropertyInitMode propertyInitMode5 = this.LIZ;
        KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
        int i5 = C1ABI.LIZ[propertyInitMode5.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq45 = new C1338970kq4("disable_music_turntable_reason", orCreateKotlinClass5);
        ((ArrayList) this.LIZIZ).add(c1338970kq45);
        this.LJIIIZ = c1338970kq45;
        PropertyInitMode propertyInitMode6 = this.LIZ;
        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
        int i6 = C1ABK.LIZ[propertyInitMode6.ordinal()];
        if (i6 != 1 && i6 != 2 && i6 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        C1338970kq4 c1338970kq46 = new C1338970kq4("pass_through", orCreateKotlinClass6);
        ((ArrayList) this.LIZIZ).add(c1338970kq46);
        this.LJIIJ = c1338970kq46;
    }
}
