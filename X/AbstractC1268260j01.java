package X;

import Y.AConsumerS114S0100000_27;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0j01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1268260j01 extends AbstractC1268270j02 {
    public final List<Float> b = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(Float.MIN_VALUE), Float.valueOf(Float.MAX_VALUE)});

    public abstract AbstractC1268410j0G LJFF(String str, List<Float> list, JsonObject jsonObject);

    public abstract AbstractC1268410j0G LJI(String str, JsonObject jsonObject, String str2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // X.AbstractC1268270j02
    public final void LJ(JsonObject value, String key) {
        Consumer<? super C0CYR> consumer;
        List<Float> listListOf;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        int i = 0;
        Object obj = null;
        if (StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) ".", false, 2, (Object) null)) {
            String str = (String) CollectionsKt___CollectionsKt.first(StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null));
            final String str2 = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null));
            String asString = value.get("value_type").getAsString();
            if (Intrinsics.areEqual(asString, "string")) {
                final JsonObject asJsonObject = value.getAsJsonObject("values");
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                final HashMap map = new HashMap();
                for (String str3 : asJsonObject.keySet()) {
                    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject(str3);
                    Intrinsics.checkNotNullExpressionValue(asJsonObject2, "getAsJsonObject(...)");
                    AbstractC1268410j0G abstractC1268410j0GLJI = LJI(str, asJsonObject2, str2);
                    map.put(str3, abstractC1268410j0GLJI);
                    name();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addAction for ");
                    sb.append(str3);
                    sb.append(", action = ");
                    sb.append(abstractC1268410j0GLJI);
                    sb.append(", json=");
                    sb.append(asJsonObject.getAsJsonObject(str3));
                    StringBuilderCache.release(sb);
                }
                consumer = new Consumer(str2, this, map, asJsonObject) { // from class: X.0izy
                    public final /* synthetic */ String a;
                    public final /* synthetic */ AbstractC1268260j01 b;
                    public final /* synthetic */ Map<String, AbstractC1268410j0G> c;

                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        Object obj3;
                        Map<String, Object> map2 = ((C0CYR) obj2).LIZIZ;
                        if (map2 != null && (obj3 = map2.get(this.a)) != null) {
                            AbstractC1268260j01 abstractC1268260j01 = this.b;
                            AbstractC1268410j0G abstractC1268410j0G = this.c.get(obj3.toString());
                            if (abstractC1268410j0G != null) {
                                List actions = CollectionsKt__CollectionsJVMKt.listOf(abstractC1268410j0G);
                                abstractC1268260j01.getClass();
                                Intrinsics.checkNotNullParameter(actions, "actions");
                                C1268490j0O.LIZ.getClass();
                                C1268490j0O.LIZIZ.LIZIZ().post(new RunnableC1268330j08(abstractC1268260j01, actions));
                            }
                        }
                    }
                };
            } else if (Intrinsics.areEqual(asString, "number")) {
                JsonObject asJsonObject3 = value.getAsJsonObject("values");
                Intrinsics.checkNotNullExpressionValue(asJsonObject3, "getAsJsonObject(...)");
                final HashMap map2 = new HashMap();
                final ArrayList arrayList = new ArrayList();
                for (String str4 : asJsonObject3.keySet()) {
                    Intrinsics.checkNotNull(str4);
                    if (!StringsKt__StringsJVMKt.startsWith$default(str4, "[", i, 2, obj) && !StringsKt__StringsJVMKt.endsWith$default(str4, "]", i, 2, obj)) {
                        listListOf = this.b;
                    } else {
                        String strSubstring = str4.substring(1, str4.length() - 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, (boolean) i, i, 6, (Object) null);
                        Float[] fArr = new Float[2];
                        fArr[i] = Float.valueOf(Float.parseFloat((String) listSplit$default.get(i)));
                        fArr[1] = Float.valueOf(Float.parseFloat((String) listSplit$default.get(1)));
                        listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) fArr);
                    }
                    JsonObject asJsonObject4 = asJsonObject3.getAsJsonObject(str4);
                    Intrinsics.checkNotNullExpressionValue(asJsonObject4, "getAsJsonObject(...)");
                    AbstractC1268410j0G abstractC1268410j0GLJFF = LJFF(str, listListOf, asJsonObject4);
                    map2.put(str4, abstractC1268410j0GLJFF);
                    arrayList.add(new Pair(listListOf, str4));
                    name();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addAction for ");
                    sb2.append(str4);
                    sb2.append(", action = ");
                    sb2.append(abstractC1268410j0GLJFF);
                    sb2.append(", json=");
                    sb2.append(asJsonObject3.getAsJsonObject(str4));
                    StringBuilderCache.release(sb2);
                    i = 0;
                    obj = null;
                }
                consumer = new Consumer() { // from class: X.0izx
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) throws NumberFormatException {
                        Object obj3;
                        AbstractC1268410j0G abstractC1268410j0G;
                        Map<String, Object> map3 = ((C0CYR) obj2).LIZIZ;
                        if (map3 != null && (obj3 = map3.get(str2)) != null) {
                            ArrayList<Pair<List<Float>, String>> arrayList2 = arrayList;
                            HashMap<String, AbstractC1268410j0G> map4 = map2;
                            AbstractC1268260j01 abstractC1268260j01 = this;
                            Iterator<Pair<List<Float>, String>> it = arrayList2.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                Pair<List<Float>, String> next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                Pair<List<Float>, String> pair = next;
                                List<Float> first = pair.getFirst();
                                float fFloatValue = first.get(0).floatValue();
                                float fFloatValue2 = first.get(1).floatValue();
                                float f = Float.parseFloat(obj3.toString());
                                if (fFloatValue <= f && f <= fFloatValue2 && (abstractC1268410j0G = map4.get(pair.getSecond())) != null) {
                                    List actions = CollectionsKt__CollectionsJVMKt.listOf(abstractC1268410j0G);
                                    abstractC1268260j01.getClass();
                                    Intrinsics.checkNotNullParameter(actions, "actions");
                                    C1268490j0O.LIZ.getClass();
                                    C1268490j0O.LIZIZ.LIZIZ().post(new RunnableC1268330j08(abstractC1268260j01, actions));
                                    return;
                                }
                            }
                        }
                    }
                };
            } else {
                consumer = new Consumer() { // from class: X.04Z3
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj2) {
                    }
                };
            }
            CompositeDisposable compositeDisposable = this.a;
            Observable<C0CYR> observableLJI = LIZ().LJI(CollectionsKt__CollectionsJVMKt.listOf(str));
            final AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(54);
            compositeDisposable.add(observableLJI.filter(new Predicate(aFLambdaS385S0000000_27) { // from class: X.0j05
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS385S0000000_27, "function");
                    this.a = aFLambdaS385S0000000_27;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj2) {
                    return ((Boolean) this.a.invoke(obj2)).booleanValue();
                }
            }).observeOn(AndroidSchedulers.from(LIZ().LIZIZ().getLooper())).subscribe(consumer, new AConsumerS114S0100000_27((Function1) new ALambdaS911S0100000_27(this, 29), 31)));
        }
        if (!(this instanceof C1272040j67)) {
            super.LJ(value, key);
        }
    }
}
