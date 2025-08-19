package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel;
import com.ss.android.ugc.aweme.discover.model.CardProtocolType;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183400gn9 extends AbstractC892640YtH {
    public ECAiLynxCardDataViewModel c;
    public final List<String> d = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"productInquiry", "cardThinkingFinish", "cardSummaryFinish", "scrollToTop", "scrollToSection"});
    public final C1183390gn8 e = new JsEventSubscriber() { // from class: X.0gn8
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r6) {
            /*
                r5 = this;
                java.lang.String r0 = "jsEvent"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                java.lang.String r2 = r6.getEventName()
                int r0 = r2.hashCode()
                java.lang.String r1 = "data"
                r4 = 1
                switch(r0) {
                    case -1725319789: goto L14;
                    case -1410635875: goto L36;
                    case 403929769: goto L7d;
                    case 1821948376: goto L9f;
                    case 2055128589: goto Lce;
                    default: goto L13;
                }
            L13:
                return
            L14:
                java.lang.String r0 = "cardThinkingFinish"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L13
                X.0gn9 r0 = r5.a
                boolean r0 = r0.LJIILL(r6)
                if (r0 != 0) goto L25
                return
            L25:
                X.0gn9 r0 = r5.a
                com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel r0 = r0.c
                if (r0 == 0) goto L13
                X.0gmy r2 = r0.b
                if (r2 == 0) goto L13
                long r0 = java.lang.System.currentTimeMillis()
                r2.LIZJ = r0
                return
            L36:
                java.lang.String r0 = "scrollToSection"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L13
                X.0gn9 r0 = r5.a
                boolean r0 = r0.LJIILL(r6)
                if (r0 != 0) goto L47
                return
            L47:
                com.bytedance.ies.xbridge.XReadableMap r0 = r6.getParams()
                if (r0 == 0) goto L7a
                com.bytedance.ies.xbridge.XReadableMap r2 = r0.getMap(r1)
                if (r2 == 0) goto L7a
                java.lang.String r0 = "section_idx"
                int r1 = r2.getInt(r0)
                java.lang.String r0 = "force"
                boolean r0 = r2.getBoolean(r0)
                if (r0 != r4) goto L7b
            L61:
                X.0gn9 r0 = r5.a
                com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel r0 = r0.c
                if (r0 == 0) goto L13
                androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Boolean>> r3 = r0.e
                kotlin.Pair r2 = new kotlin.Pair
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                r2.<init>(r1, r0)
                r3.postValue(r2)
                return
            L7a:
                r1 = 0
            L7b:
                r4 = 0
                goto L61
            L7d:
                java.lang.String r0 = "cardSummaryFinish"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L13
                X.0gn9 r0 = r5.a
                boolean r0 = r0.LJIILL(r6)
                if (r0 != 0) goto L8e
                return
            L8e:
                X.0gn9 r0 = r5.a
                com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel r0 = r0.c
                if (r0 == 0) goto L13
                X.0gmy r2 = r0.b
                if (r2 == 0) goto L13
                long r0 = java.lang.System.currentTimeMillis()
                r2.LIZLLL = r0
                return
            L9f:
                java.lang.String r0 = "productInquiry"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L13
                X.0gn9 r0 = r5.a
                boolean r0 = r0.LJIILL(r6)
                if (r0 != 0) goto Lb0
                return
            Lb0:
                com.bytedance.ies.xbridge.XReadableMap r0 = r6.getParams()
                if (r0 == 0) goto L13
                java.util.Map r0 = r0.toMap()
                if (r0 == 0) goto L13
                org.json.JSONObject r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)
                if (r1 == 0) goto L13
                X.0gn9 r0 = r5.a
                com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel r0 = r0.c
                if (r0 == 0) goto L13
                androidx.lifecycle.MutableLiveData<java.lang.Object> r0 = r0.c
                r0.postValue(r1)
                return
            Lce:
                java.lang.String r0 = "scrollToTop"
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L13
                X.0gn9 r0 = r5.a
                boolean r0 = r0.LJIILL(r6)
                if (r0 != 0) goto Ldf
                return
            Ldf:
                X.0gn9 r0 = r5.a
                com.ss.android.ugc.aweme.discover.commodity.ai.ECAiLynxCardDataViewModel r0 = r0.c
                if (r0 == 0) goto L13
                androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r0.d
                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                r1.postValue(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1183390gn8.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
        }
    };

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "ECAiCardEventAbility";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
        LJIILLIIL(this.d);
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        LJIILLIIL(this.d);
    }

    public final void LJIILLIIL(List<String> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EventCenter.unregisterJsEventSubscriber((String) it.next(), this.e);
        }
    }

    public final boolean LJIILL(Js2NativeEvent js2NativeEvent) {
        String string;
        String sessionId;
        InterfaceC889010YnQ interfaceC889010YnQ;
        AnnieXLynxView annieXLynxViewLIZLLL;
        XReadableMap params = js2NativeEvent.getParams();
        if (params != null && (string = params.getString("containerID")) != null) {
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            if (dynamicCardContextLJIIJJI != null && (interfaceC889010YnQ = dynamicCardContextLJIIJJI.o) != null && (annieXLynxViewLIZLLL = interfaceC889010YnQ.LIZLLL()) != null) {
                sessionId = annieXLynxViewLIZLLL.getSessionId();
            } else {
                sessionId = null;
            }
            return Intrinsics.areEqual(sessionId, string);
        }
        return false;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel;
        TemplateData templateData;
        Object arrayList;
        CardProtocolType cardProtocolType;
        DynamicDocument dynamicDocument;
        C893390YuU c893390YuU;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
        LJIILLIIL(this.d);
        SearchAggregateCommodity searchAggregateCommodityLIZLLL = C889660YoT.LIZLLL(cardData);
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        String cardType = null;
        if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null && (c893390YuU = dynamicDocument.c) != null && (fragment = c893390YuU.LJIIIZ) != null) {
            eCAiLynxCardDataViewModel = (ECAiLynxCardDataViewModel) ViewModelProviders.of(fragment).get(ECAiLynxCardDataViewModel.class);
        } else {
            eCAiLynxCardDataViewModel = null;
        }
        this.c = eCAiLynxCardDataViewModel;
        if (searchAggregateCommodityLIZLLL != null && (cardProtocolType = searchAggregateCommodityLIZLLL.getCardProtocolType()) != null) {
            cardType = cardProtocolType.getCardType();
        }
        if (Intrinsics.areEqual(cardType, "cot")) {
            try {
                AnnieXLynxModel annieXLynxModel = cardData.LIZ;
                if (annieXLynxModel != null && (templateData = annieXLynxModel.getTemplateData()) != null) {
                    ECAiLynxCardDataViewModel eCAiLynxCardDataViewModel2 = this.c;
                    if (eCAiLynxCardDataViewModel2 == null || (arrayList = (List) ((Map) eCAiLynxCardDataViewModel2.a.getValue()).get("cot")) == null) {
                        arrayList = new ArrayList();
                    }
                    templateData.put("bytesync_data", arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.eco1.ECAiCardEventAbility", "setCotCardDataCache", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            EventCenter.registerJsEventSubscriber((String) it.next(), this.e);
        }
    }
}
