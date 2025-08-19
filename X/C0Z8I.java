package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Z8I, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8I implements C0Z8M {
    public final String a;
    public boolean b;
    public long c;
    public long d;
    public int e;
    public int f;
    public int g;
    public final HashSet<Integer> h;
    public Integer i;
    public final StringBuilder j;
    public final HashMap<String, Object> k;
    public final List<C0Z8H> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<C1G9V> f2650m;

    @Override // X.C0Z8M
    public final String Wb() {
        return this.a;
    }

    @Override // X.C0Z8M
    public final void XF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.C0Z8M
    public final void ZQ(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public C0Z8I(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.h = new HashSet<>();
        this.j = new StringBuilder();
        this.k = new HashMap<>();
        this.l = new ArrayList();
        this.f2650m = new ArrayList();
    }

    @Override // X.C0Z8M
    public final synchronized void uU(C0Z8F record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.c += record.LIZJ;
        Long l = record.LIZLLL;
        if (l != null) {
            ((ArrayList) this.f2650m).add(new C1G9V(record.LIZIZ, record.LIZJ, l.longValue(), record.LJI));
        }
    }

    @Override // X.C0Z8M
    public final synchronized void t5(C0Z8H data) {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        int asInt;
        String str;
        List listSplit$default;
        String str2;
        Integer intOrNull;
        String str3;
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.l).add(data);
        this.e++;
        this.d += data.LJIIIZ + data.LJIIJ + data.LJIIJJI + data.LJIIL + data.LJIILIIL;
        this.h.add(Integer.valueOf(data.LIZIZ));
        if (this.e == 1) {
            this.i = Integer.valueOf(data.LIZIZ);
        }
        RenderType renderType = data.LIZLLL;
        if (renderType == RenderType.LYNX) {
            this.f++;
        }
        if (renderType == RenderType.NATIVE) {
            this.g++;
        }
        if (data.LJIIZILJ.length() > 0) {
            String str4 = data.LJIIZILJ;
            if (((HashMap) data.LJII).containsKey("card_name") && SearchAdMonitorSetting.INSTANCE.isOpen() && (str = (String) ((HashMap) data.LJII).get("card_name")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null)) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null && intOrNull.intValue() == 3 && (str3 = (String) ((HashMap) data.LJII).get("card_name")) != null) {
                str4 = str3;
            }
            if (this.j.length() == 0) {
                this.j.append(str4);
            } else {
                StringBuilder sb = this.j;
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(str4);
            }
        }
        JsonObject jsonObject = data.LJIJ;
        if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str5 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement.isJsonPrimitive()) {
                    JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                    if (asJsonPrimitive.isNumber()) {
                        Object obj = this.k.get(str5);
                        HashMap<String, Object> map = this.k;
                        if (obj instanceof Integer) {
                            asInt = ((Number) obj).intValue() + asJsonPrimitive.getAsInt();
                        } else {
                            asInt = asJsonPrimitive.getAsInt();
                        }
                        map.put(str5, Integer.valueOf(asInt));
                    } else if (asJsonPrimitive.isString()) {
                        this.k.put(str5, asJsonPrimitive.getAsString());
                    }
                }
            }
        }
    }
}
