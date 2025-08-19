package Y;

import X.C02FO;
import X.C19831712bo;
import X.C19832812bz;
import X.C19834012cB;
import X.C19834312cE;
import X.C19834512cG;
import X.C19834612cH;
import X.C19836112cW;
import X.C19836212cX;
import X.InterfaceC19831512bm;
import X.InterfaceC19833312c4;
import X.InterfaceC19834412cF;
import X.InterfaceC19836012cV;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxMonitor;
import com.bytedance.sdk.bdlynx.base.ability.BDLynxThreads;
import com.bytedance.sdk.bdlynx.template.DefaultMemCacheStrategy$createCacheKey$cacheKeyBuilder$1;
import com.bytedance.sdk.bdlynx.template.LynxTemplateManager;
import com.lynx.tasm.LynxEnv;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ARunnableS4S2400000_39 implements Runnable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS4S2400000_39 aRunnableS4S2400000_39) throws JSONException {
        String str = aRunnableS4S2400000_39.s0;
        String eventName = aRunnableS4S2400000_39.s1;
        JSONObject jSONObject = (JSONObject) aRunnableS4S2400000_39.l2;
        C19831712bo c19831712bo = (C19831712bo) aRunnableS4S2400000_39.l3;
        JSONObject jSONObject2 = (JSONObject) aRunnableS4S2400000_39.l4;
        JSONObject jSONObject3 = (JSONObject) aRunnableS4S2400000_39.l5;
        Intrinsics.checkNotNullParameter(eventName, "$eventName");
        InterfaceC19831512bm interfaceC19831512bm = (InterfaceC19831512bm) BDLynxMonitor.LIZ.getValue();
        if (interfaceC19831512bm != null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("bid", "");
            jSONObject4.put("pid", "");
            jSONObject4.put("ev_type", "custom");
            jSONObject4.put("url", str);
            jSONObject4.put("host", "");
            jSONObject4.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "");
            jSONObject4.put("platform", 3);
            JSONObject jSONObject5 = new JSONObject();
            if (jSONObject != null) {
                C02FO.LIZ(jSONObject5, jSONObject);
            }
            jSONObject5.put("sdk_type", "bdLynx");
            jSONObject5.put("core_js_version", "1.0.0");
            jSONObject5.put("bd_core_js_version", "0.1.0");
            jSONObject5.put("lynx_version", C19834512cG.LIZ);
            jSONObject5.put("bdlynx_version", "3.3.4-pgo");
            if (c19831712bo != null) {
                jSONObject5.put("group_id", c19831712bo.LIZ);
                jSONObject5.put("card_id", c19831712bo.LIZIZ);
            }
            JSONObject jSONObject6 = new JSONObject();
            if (jSONObject2 != null) {
                C02FO.LIZ(jSONObject6, jSONObject2);
            }
            JSONObject jSONObject7 = new JSONObject();
            if (jSONObject3 != null) {
                C02FO.LIZ(jSONObject7, jSONObject3);
            }
            jSONObject7.put("event_name", eventName);
            interfaceC19831512bm.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.12c9] */
    public static final void run$1(ARunnableS4S2400000_39 aRunnableS4S2400000_39) {
        LinkedList<InterfaceC19834412cF> linkedListReversed;
        final LynxTemplateManager this$0 = (LynxTemplateManager) aRunnableS4S2400000_39.l2;
        final String groupId = aRunnableS4S2400000_39.s0;
        final String cardId = aRunnableS4S2400000_39.s1;
        C19834012cB tplExtras = (C19834012cB) aRunnableS4S2400000_39.l3;
        final InterfaceC19836012cV callback = (InterfaceC19836012cV) aRunnableS4S2400000_39.l4;
        final InterfaceC19833312c4 bdLynxMonitorSession = (InterfaceC19833312c4) aRunnableS4S2400000_39.l5;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(groupId, "$groupId");
        Intrinsics.checkNotNullParameter(cardId, "$cardId");
        Intrinsics.checkNotNullParameter(tplExtras, "$tplExtras");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(bdLynxMonitorSession, "$bdLynxMonitorSession");
        final ?? r9 = new InterfaceC19836012cV() { // from class: X.12c9
            @Override // X.InterfaceC19836012cV
            public final void onFail(final int i) {
                Lazy lazy = BDLynxThreads.LIZ;
                final InterfaceC19836012cV interfaceC19836012cV = callback;
                BDLynxThreads.LIZ(new Runnable() { // from class: X.12cA
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC19836012cV callback2 = interfaceC19836012cV;
                        int i2 = i;
                        Intrinsics.checkNotNullParameter(callback2, "$callback");
                        callback2.onFail(i2);
                    }
                });
                C19832812bz c19832812bz = this$0.LIZ;
                c19832812bz.getClass();
                c19832812bz.LIZ = "fail";
                bdLynxMonitorSession.LIZLLL(this$0.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTemplate fail: groupId=");
                sb.append(groupId);
                sb.append(", cardId=");
                sb.append(cardId);
                sb.append(", errCode=");
                sb.append(i);
                C19836212cX.LIZJ("TemplateProvider", StringBuilderCache.release(sb));
            }
        };
        this$0.getClass();
        if (C19834612cH.LIZ.get() && LynxEnv.inst().isNativeLibraryLoaded()) {
            boolean z = tplExtras.LIZJ;
            final boolean z2 = tplExtras.LIZLLL;
            this$0.LIZJ.getClass();
            final String cacheKey = (String) ((DefaultMemCacheStrategy$createCacheKey$cacheKeyBuilder$1) new Function1<List<? extends String>, String>() { // from class: com.bytedance.sdk.bdlynx.template.DefaultMemCacheStrategy$createCacheKey$cacheKeyBuilder$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(List<? extends String> list) {
                    List<? extends String> list2 = list;
                    Intrinsics.checkNotNullParameter(list2, "list");
                    Iterator<T> it = list2.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((String) next);
                            sb.append(str);
                            next = StringBuilderCache.release(sb);
                        }
                        return (String) next;
                    }
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
            }).invoke(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{groupId, cardId}));
            if (z) {
                C19834312cE c19834312cE = this$0.LIZIZ;
                c19834312cE.getClass();
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                if (c19834312cE.LIZ.get(cacheKey) != null) {
                    this$0.LIZ.LIZIZ = true;
                    throw null;
                }
            }
            Boolean bool = Boolean.TRUE;
            List<String> list = tplExtras.LIZIZ;
            synchronized (this$0) {
                LinkedList<InterfaceC19834412cF> linkedList = this$0.LIZLLL;
                LinkedList<InterfaceC19834412cF> linkedList2 = linkedList;
                if (list != null) {
                    ?? arrayList = new ArrayList();
                    Iterator<InterfaceC19834412cF> it = linkedList.iterator();
                    while (it.hasNext()) {
                        InterfaceC19834412cF next = it.next();
                        if (list.contains(next.getName())) {
                            arrayList.add(next);
                        }
                    }
                    linkedList2 = arrayList;
                }
                linkedListReversed = linkedList2;
                if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                    linkedListReversed = CollectionsKt___CollectionsKt.reversed(linkedList2);
                }
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            for (InterfaceC19834412cF interfaceC19834412cF : linkedListReversed) {
                C19836112cW c19836112cWLIZIZ = interfaceC19834412cF.LIZIZ();
                if (c19836112cWLIZIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("use preload template success, provider=");
                    sb.append(interfaceC19834412cF.getName());
                    C19836212cX.LIZJ("TemplateProvider", StringBuilderCache.release(sb));
                    if (z2) {
                        C19834312cE c19834312cE2 = this$0.LIZIZ;
                        c19834312cE2.getClass();
                        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                        c19834312cE2.LIZ.put(cacheKey, c19836112cWLIZIZ);
                    }
                    C19832812bz c19832812bz = this$0.LIZ;
                    String name = interfaceC19834412cF.getName();
                    c19832812bz.getClass();
                    Intrinsics.checkNotNullParameter(name, "<set-?>");
                    c19832812bz.LIZJ = name;
                    throw null;
                }
            }
            if (booleanRef.element) {
                C19836212cX.LIZJ("TemplateProvider", "use preload template success, but still fetch");
            } else {
                C19836212cX.LIZJ("TemplateProvider", "use preload template fail, try runtime");
            }
            this$0.LIZIZ(new LinkedList<>(linkedListReversed), groupId, cardId, tplExtras, new InterfaceC19836012cV(z2, this$0, cacheKey, r9, booleanRef) { // from class: X.12cC
                public final /* synthetic */ InterfaceC19836012cV LIZ;
                public final /* synthetic */ Ref.BooleanRef LIZIZ;

                @Override // X.InterfaceC19836012cV
                public final void onFail(int i) {
                    if (!this.LIZIZ.element) {
                        this.LIZ.onFail(i);
                    }
                }

                {
                    this.LIZ = r9;
                    this.LIZIZ = booleanRef;
                }
            });
            return;
        }
        r9.onFail(3);
    }

    public ARunnableS4S2400000_39(Object obj, String str, String str2, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
        this.l4 = obj3;
        this.l5 = obj4;
    }
}
