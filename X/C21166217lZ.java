package X;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.reflect.KProperty;

/* renamed from: X.17lZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21166217lZ implements Map<String, String>, KMutableMap {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final /* synthetic */ Map<String, String> a;
    public final C21200017r1 b;
    public final C21200017r1 c;
    public final C21200017r1 d;
    public final C21200017r1 e;
    public final C21200017r1 f;
    public final C21200017r1 g;
    public final C21200017r1 h;

    @Override // java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends String> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.a.putAll(from);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, String>> entrySet() {
        return this.a.entrySet();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.Map
    public final Collection<String> values() {
        return this.a.values();
    }

    public C21166217lZ() {
        this(new LinkedHashMap());
    }

    public final String LIZ() {
        return (String) this.d.LIZ(this, i[2]);
    }

    public final String LIZLLL() {
        return (String) this.b.LIZ(this, i[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21166217lZ.class, "requestPage", "getRequestPage()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C21166217lZ.class, "chargeScene", "getChargeScene()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C21166217lZ.class, "chargeReason", "getChargeReason()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C21166217lZ.class, "eventModule", "getEventModule()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C21166217lZ.class, "promotionSource", "getPromotionSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C21166217lZ.class, "diamondExchangeOptimize", "getDiamondExchangeOptimize()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C21166217lZ.class, "guideSource", "getGuideSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        i = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7};
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d.LIZIZ(this, str, i[2]);
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c.LIZIZ(this, str, i[1]);
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b.LIZIZ(this, str, i[0]);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object key) {
        if (!(key instanceof String)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.containsKey(key);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object value) {
        if (!(value instanceof String)) {
            return false;
        }
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.containsValue(value);
    }

    @Override // java.util.Map
    public final String get(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.get(key);
    }

    @Override // java.util.Map
    public final String remove(Object key) {
        if (!(key instanceof String)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(key, "key");
        return this.a.remove(key);
    }

    public C21166217lZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.a = map;
        this.b = C21188617pB.LIZ("request_page", this);
        this.c = C21188617pB.LIZ("charge_scene", this);
        this.d = C21188617pB.LIZ("charge_reason", this);
        this.e = C21188617pB.LIZ("event_module", this);
        this.f = C21188617pB.LIZ("promotion_source", this);
        this.g = C21188617pB.LIZ("diamond_exchange_optimize", this);
        this.h = C21188617pB.LIZ("guide_source", this);
    }

    @Override // java.util.Map
    public final String put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.put(key, value);
    }
}
