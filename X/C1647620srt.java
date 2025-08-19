package X;

import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.recharge.util.GiftToRechargeParamsKey;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.reflect.KProperty;

/* renamed from: X.0srt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647620srt implements Map<String, String>, KMutableMap {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final /* synthetic */ Map<String, String> a;
    public final C1647690ss0 b;
    public final C1647690ss0 c;

    public C1647620srt() {
        this(0);
    }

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

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1647620srt.class, "giftNoBalanceScene", "getGiftNoBalanceScene()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1647620srt.class, "chargeReason", "getChargeReason()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1647620srt.class, "giftPanelSessionId", "getGiftPanelSessionId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        d = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
    }

    public /* synthetic */ C1647620srt(int i) {
        this(new LinkedHashMap());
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

    public C1647620srt(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.a = map;
        this.b = new C1647690ss0(GiftToRechargeParamsKey.KEY_GIFT_NO_BALANCE_SCENE.getKeyName(), new AObjectS39S0000000_32(4));
        new C1647690ss0(GiftToRechargeParamsKey.KEY_SEND_GIFT_CHARGE_REASON.getKeyName(), new AObjectS39S0000000_32(4));
        this.c = new C1647690ss0(GiftToRechargeParamsKey.KEY_GIFT_PANEL_SESSION_ID.getKeyName(), new AObjectS39S0000000_32(4));
    }

    @Override // java.util.Map
    public final String put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.a.put(key, value);
    }
}
