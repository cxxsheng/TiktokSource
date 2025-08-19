package Y;

import X.AbstractC21647719h2;
import X.C1025390cgI;
import X.C1109170erQ;
import X.C1123470fEU;
import X.C1127740fLN;
import X.C1128120fLz;
import X.C1129070fNW;
import X.C1131030fQg;
import X.InterfaceC1126160fIp;
import X.InterfaceC1127730fLM;
import X.InterfaceC1129150fNe;
import X.InterfaceC537170KvI;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.utils.ThreadPoolUtils;
import com.ss.android.ugc.pendant.atom.impl.BaseTriggerService;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant.core.model.FloatViewDragState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class AObjectS81S0200000_25 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS81S0200000_25 aObjectS81S0200000_25, Object obj) throws JSONException {
        boolean z;
        ((MutableLiveData) aObjectS81S0200000_25.l0).removeObserver(aObjectS81S0200000_25);
        InterfaceC537170KvI interfaceC537170KvI = (InterfaceC537170KvI) aObjectS81S0200000_25.l1;
        JSONObject jSONObject = new JSONObject();
        C1131030fQg c1131030fQg = (C1131030fQg) ((MutableLiveData) aObjectS81S0200000_25.l0).getValue();
        if (c1131030fQg != null && c1131030fQg.LJII() != PendantState.UNKNOWN.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("showSuccess", z);
        interfaceC537170KvI.onRawSuccess(jSONObject);
    }

    public static final void onChanged$0(AObjectS81S0200000_25 aObjectS81S0200000_25, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0 && ((C1123470fEU) aObjectS81S0200000_25.l0).getY() != 0.0f) {
            ((CrossDiversionManager) aObjectS81S0200000_25.l1).LIZLLL = ((C1123470fEU) aObjectS81S0200000_25.l0).getY();
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get view position y:");
            sb.append(((CrossDiversionManager) aObjectS81S0200000_25.l1).LIZLLL);
            campaignLogger.i("CrossDiversionManager", StringBuilderCache.release(sb));
        }
    }

    public static final void onChanged$1(AObjectS81S0200000_25 aObjectS81S0200000_25, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (Intrinsics.areEqual(((AbstractC21647719h2) aObjectS81S0200000_25.l0).getPagerNameByIndex(num.intValue()), "page_feed")) {
                CampaignLogger.INSTANCE.i(((C1109170erQ) aObjectS81S0200000_25.l1).j, "on detail page change current is detail");
                ((C1109170erQ) aObjectS81S0200000_25.l1).LJIILIIL(new C1025390cgI("detail"));
            } else {
                CampaignLogger.INSTANCE.i(((C1109170erQ) aObjectS81S0200000_25.l1).j, "on detail page change current is not detail");
                ((C1109170erQ) aObjectS81S0200000_25.l1).LJIILIIL(new C1025390cgI("others"));
            }
        }
    }

    public static final void onChanged$4(AObjectS81S0200000_25 aObjectS81S0200000_25, Object obj) {
        BaseTriggerService baseTriggerService = (BaseTriggerService) aObjectS81S0200000_25.l0;
        String key = ((InterfaceC1127730fLM) aObjectS81S0200000_25.l1).getKey();
        baseTriggerService.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList arrayList = new ArrayList();
        synchronized (baseTriggerService.LIZIZ.getValue()) {
            C1127740fLN c1127740fLN = baseTriggerService.LIZJ;
            c1127740fLN.LIZ = key;
            c1127740fLN.LIZIZ.put(key, obj);
            baseTriggerService.LIZJ.getClass();
            ArrayList<InterfaceC1126160fIp> arrayList2 = baseTriggerService.LJII().get("NuLL_TaG");
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            ArrayList<InterfaceC1126160fIp> arrayList3 = baseTriggerService.LJII().get(key);
            if (arrayList3 != null) {
                arrayList.addAll(arrayList3);
            }
        }
        Lazy lazy = ThreadPoolUtils.LIZ;
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ((InterfaceC1126160fIp) next).onEvent(baseTriggerService.LIZJ);
        }
    }

    public static final void onChanged$5(AObjectS81S0200000_25 aObjectS81S0200000_25, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 1) {
            C1129070fNW c1129070fNW = (C1129070fNW) aObjectS81S0200000_25.l0;
            C1128120fLz c1128120fLz = (C1128120fLz) ((LinkedHashMap) c1129070fNW.LJI).get(Integer.valueOf(c1129070fNW.hashCode()));
            if (c1128120fLz == null) {
                c1128120fLz = (C1128120fLz) aObjectS81S0200000_25.l1;
            }
            c1129070fNW.LJII = FloatViewDragState.ON_DRAG;
            InterfaceC1129150fNe interfaceC1129150fNe = c1129070fNW.LJFF;
            if (interfaceC1129150fNe != null) {
                C1128120fLz c1128120fLz2 = (C1128120fLz) ((LinkedHashMap) c1129070fNW.LJI).get(Integer.valueOf(c1129070fNW.hashCode()));
                if (c1128120fLz2 != null) {
                    c1128120fLz = c1128120fLz2;
                }
                interfaceC1129150fNe.LLLFF(c1128120fLz);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$3(Y.AObjectS81S0200000_25 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 817
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS81S0200000_25.onChanged$3(Y.AObjectS81S0200000_25, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS81S0200000_25(Object obj, MutableLiveData<C1131030fQg> mutableLiveData, InterfaceC537170KvI interfaceC537170KvI) {
        this.$t = interfaceC537170KvI;
        this.l0 = obj;
        this.l1 = mutableLiveData;
    }
}
