package X;

import X.C1113830eyw;
import X.C2239851Ceq;
import X.C2239871Ces;
import X.InterfaceC2239861Cer;
import com.bytedance.ies.cutsame.resourcefetcher.EffectResourceFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.effectmanager.EffectManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS357S0300000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Ces, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239871Ces extends EffectResourceFetcher {
    public static final /* synthetic */ int c = 0;
    public final EffectManager a;
    public boolean b;

    public C2239871Ces(EffectManager effectManager) {
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        this.a = effectManager;
    }

    @Override // com.bytedance.ies.cutsame.resourcefetcher.EffectResourceFetcher
    public final void LIZ(final List effectItemList, final C2239851Ceq callback) {
        Intrinsics.checkNotNullParameter(effectItemList, "effectItemList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1113830eyw.LIZ("cut.EffectFetcher", Intrinsics.stringPlus("fetchEffect : begin ", effectItemList));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = effectItemList.iterator();
        while (it.hasNext()) {
            EffectResourceFetcher.EffectItem effectItem = (EffectResourceFetcher.EffectItem) it.next();
            String str = effectItem.type;
            Intrinsics.checkNotNullExpressionValue(str, "it.type");
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "emojiunicode", false, 2, (Object) null)) {
                List arrayList = (List) linkedHashMap.get(effectItem.type);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    String str2 = effectItem.type;
                    Intrinsics.checkNotNullExpressionValue(str2, "it.type");
                    linkedHashMap.put(str2, arrayList);
                }
                arrayList.add(effectItem);
            }
        }
        final Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(linkedHashMap.keySet());
        this.b = false;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final String str3 = (String) entry.getKey();
            List list = (List) entry.getValue();
            Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.bytedance.ies.cutsame.effectfetcher.CutSameEffectFetcher$onFetch$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str4) {
                    String it2 = str4;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    Set<String> set = mutableSet;
                    long j = jCurrentTimeMillis;
                    List<EffectResourceFetcher.EffectItem> list2 = effectItemList;
                    C2239871Ces c2239871Ces = this;
                    InterfaceC2239861Cer interfaceC2239861Cer = callback;
                    set.remove(str3);
                    if (set.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetchEffect: end cost ");
                        sb.append(System.currentTimeMillis() - j);
                        sb.append(' ');
                        sb.append(list2);
                        C1113830eyw.LIZ("cut.EffectFetcher", StringBuilderCache.release(sb));
                        if (!c2239871Ces.b) {
                            c2239871Ces.b = true;
                            ((C2239851Ceq) interfaceC2239861Cer).LIZ.notifySuccess(GsonProtectorUtils.toJson(new Gson(), list2));
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            ALambdaS357S0300000_48 aLambdaS357S0300000_48 = new ALambdaS357S0300000_48(effectItemList, (List<EffectResourceFetcher.EffectItem>) this, (C2239871Ces) callback, (InterfaceC2239861Cer) 0);
            EffectManager effectManager = this.a;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((EffectResourceFetcher.EffectItem) it2.next()).id);
            }
            effectManager.fetchEffectList(arrayList2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("panel", str3)), new C2239881Cet(list, aLambdaS357S0300000_48, str3, this, function1, effectItemList));
        }
    }
}
