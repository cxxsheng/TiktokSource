package X;

import Y.AObjectS77S0200000_21;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.mix.MixCommandInterceptor;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.android.ugc.aweme.search.model.SearchAIData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200460hEf extends BaseModule {
    public final C1193120h2p d;
    public final Map<String, AiCardClientDataHolder> e;

    public final C0Z4V K0() {
        Fragment fragment;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            return C0Z4X.LIZ(fragment);
        }
        return null;
    }

    public final AiTTSViewModel L0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C1190700gyv.LIZ(fragmentActivity);
        }
        return null;
    }

    public final SearchAiStreamControlManageVM N0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            return C888020Ylp.LIZ(fragmentActivity);
        }
        return null;
    }

    public final void P0() {
        AiContainerScene aiContainerScene;
        C1200490hEi c1200490hEi;
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB02;
        Fragment fragment;
        AiTTSViewModel aiTTSViewModelL0;
        FragmentActivity fragmentActivity2;
        C0ZHL c0zhlB03;
        Fragment fragment2;
        AiTTSViewModel aiTTSViewModelL02;
        C1206640hOd c1206640hOd;
        C1205140hMD c1205140hMD;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
        C1205140hMD c1205140hMD2;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL2;
        C896600Yzf c896600Yzf;
        C0Z4V c0z4vK0 = K0();
        if (c0z4vK0 == null || (c1205140hMD2 = c0z4vK0.b) == null || (interfaceC891850Ys0LJIILIIL2 = c1205140hMD2.LJIILIIL()) == null || (c896600Yzf = (C896600Yzf) interfaceC891850Ys0LJIILIIL2.LLZLI(C896600Yzf.class)) == null || (aiContainerScene = c896600Yzf.LIZIZ) == null) {
            aiContainerScene = AiContainerScene.MAIN_BOT;
        }
        C0Z4V c0z4vK02 = K0();
        InterfaceC1204520hLD interfaceC1204520hLD = null;
        if (c0z4vK02 != null && (c1205140hMD = c0z4vK02.b) != null && (interfaceC891850Ys0LJIILIIL = c1205140hMD.LJIILIIL()) != null) {
            c1200490hEi = (C1200490hEi) interfaceC891850Ys0LJIILIIL.LLZLI(C1200490hEi.class);
        } else {
            c1200490hEi = null;
        }
        if (c1200490hEi != null) {
            boolean z = c1200490hEi.LJFF;
            boolean z2 = c1200490hEi.LJI;
            if (z) {
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 != null && (fragmentActivity2 = c0zhlB04.LIZJ) != null && (c0zhlB03 = B0()) != null && (fragment2 = c0zhlB03.LIZIZ) != null) {
                    if (z2 && (aiTTSViewModelL02 = L0()) != null && aiTTSViewModelL02.a != null) {
                        AiTTSViewModel aiTTSViewModelL03 = L0();
                        if (aiTTSViewModelL03 != null) {
                            interfaceC1204520hLD = aiTTSViewModelL03.a;
                        }
                        if ((interfaceC1204520hLD instanceof C1206640hOd) && (c1206640hOd = (C1206640hOd) interfaceC1204520hLD) != null) {
                            c1206640hOd.d = fragment2;
                            return;
                        }
                        return;
                    }
                    AiTTSViewModel aiTTSViewModelL04 = L0();
                    if (aiTTSViewModelL04 == null) {
                        return;
                    }
                    C1206640hOd c1206640hOd2 = new C1206640hOd(fragmentActivity2, new C1206620hOb(false, aiContainerScene), null, fragment2, 4);
                    c1206640hOd2.LIZJ();
                    aiTTSViewModelL04.a = c1206640hOd2;
                    return;
                }
                return;
            }
        }
        AiTTSViewModel aiTTSViewModelL05 = L0();
        if ((aiTTSViewModelL05 != null && aiTTSViewModelL05.a != null) || aiContainerScene != AiContainerScene.HUBBLE_NEW_FEED || (c0zhlB0 = B0()) == null || (fragmentActivity = c0zhlB0.LIZJ) == null || (c0zhlB02 = B0()) == null || (fragment = c0zhlB02.LIZIZ) == null || (aiTTSViewModelL0 = L0()) == null) {
            return;
        }
        C1206640hOd c1206640hOd3 = new C1206640hOd(fragmentActivity, new C1206620hOb(false, aiContainerScene), null, fragment, 4);
        c1206640hOd3.LIZJ();
        aiTTSViewModelL0.a = c1206640hOd3;
    }

    public C1200460hEf(C1193120h2p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = config;
        this.e = new LinkedHashMap();
    }

    public final void I0(C0ZHL c0zhl) {
        Object obj;
        Object next;
        Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC1203780hK1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1203780hK1) {
            obj = next;
        }
        InterfaceC1203780hK1 interfaceC1203780hK1 = (InterfaceC1203780hK1) obj;
        if (interfaceC1203780hK1 != null) {
            interfaceC1203780hK1.clear();
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMN0 = N0();
        if (searchAiStreamControlManageVMN0 != null) {
            searchAiStreamControlManageVMN0.Yk1();
        }
    }

    public final boolean O0(FeedStructModel feedStructModel) {
        Object data;
        SearchAIData searchAIData;
        BusinessDataItem businessDataItem;
        FusionCardData fusionCardData = null;
        if (feedStructModel != null && (businessDataItem = feedStructModel.getBusinessDataItem()) != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof FusionCardData) {
            fusionCardData = (FusionCardData) data;
        }
        if (fusionCardData == null || !Intrinsics.areEqual(fusionCardData.getCardTypeName(), this.d.LIZJ) || (searchAIData = fusionCardData.getSearchAIData()) == null || !searchAIData.getNeedAiSearchRealtimeReq()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 37));
        }
        if (this.d.LJII) {
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next3 = it2.next();
                    if (next3 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof C0Z4H)) {
                next3 = null;
            }
            C0Z4H c0z4h2 = (C0Z4H) next3;
            if (c0z4h2 != null) {
                c0z4h2.LJJJJJ(moduleContext.LIZIZ, new Observer() { // from class: X.0Z3Z
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        C1184710gpG c1184710gpG;
                        C898510Z6o c898510Z6o;
                        C1205140hMD c1205140hMD;
                        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
                        C1184720gpH c1184720gpH = (C1184720gpH) obj2;
                        if (c1184720gpH.LIZ == RequestType.REFRESH && c1184720gpH.LIZLLL == ResponseType.CHUNK_STREAM && (c1184720gpH instanceof C1184710gpG) && (c1184710gpG = (C1184710gpG) c1184720gpH) != null && (c898510Z6o = (C898510Z6o) c1184710gpG.LIZIZ) != null) {
                            int i = C884010YfM.LIZ[c1184710gpG.LJ.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    C1184690gpE c1184690gpE = c1184710gpG.LIZJ;
                                    FeedStructModel struct = c898510Z6o.getStruct();
                                    if (struct != null) {
                                        struct.traverseNew(new ALambdaS104S0400000_26(this.a, (C1200460hEf) c1184720gpH, (C1184720gpH<C898510Z6o>) c1184690gpE, (C1184690gpE) c898510Z6o, (C898510Z6o) 5));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            C1200460hEf c1200460hEf = this.a;
                            for (Map.Entry entry : ((LinkedHashMap) c1200460hEf.e).entrySet()) {
                                C0Z4V c0z4vK0 = c1200460hEf.K0();
                                if (c0z4vK0 != null && (c1205140hMD = c0z4vK0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null) {
                                    interfaceC1203780hK1LJ.remove(((AiCardClientDataHolder) entry.getValue()).a);
                                }
                            }
                            ((LinkedHashMap) this.a.e).clear();
                        }
                    }
                });
            }
        }
        if (this.d.LIZLLL) {
            Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next2 = it3.next();
                    if (next2 instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof C0Z4H) {
                obj = next2;
            }
            C0Z4H c0z4h3 = (C0Z4H) obj;
            if (c0z4h3 != null) {
                c0z4h3.LJJIIZI(moduleContext.LIZJ, new AObjectS77S0200000_21(this, moduleContext, 38));
            }
        }
    }

    public final void J0(C898510Z6o c898510Z6o, FeedStructModel feedStructModel, C1200430hEc c1200430hEc, Map<String, Object> map) {
        String asString;
        C874120YAt c874120YAt;
        Object next;
        C0Z4V c0z4vK0;
        C1205140hMD c1205140hMD;
        SearchAiStreamControlManageVM searchAiStreamControlManageVMN0;
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB02;
        Fragment fragment;
        C897690Z3k c897690Z3kLIZ;
        C874120YAt c874120YAt2;
        Object next2;
        Object data;
        FusionCardData fusionCardData;
        FoldableData foldableData;
        JsonElement jsonElement;
        JsonObject log = feedStructModel.getFeedModel().getLog();
        if (log != null && (jsonElement = log.get("search_id")) != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        AiCardClientDataHolder aiCardClientDataHolderM0 = M0(asString, c898510Z6o, feedStructModel, c1200430hEc, map);
        if (aiCardClientDataHolderM0 == null) {
            return;
        }
        if (this.d.LJIILIIL && (c0z4vK0 = K0()) != null && (c1205140hMD = c0z4vK0.b) != null && (searchAiStreamControlManageVMN0 = N0()) != null && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null && (c0zhlB02 = B0()) != null && (fragment = c0zhlB02.LIZIZ) != null && (c897690Z3kLIZ = C897680Z3j.LIZ(fragmentActivity)) != null) {
            c897690Z3kLIZ.b = null;
            c897690Z3kLIZ.a.setValue(null);
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (c874120YAt2 = c0zhlB03.LIZLLL) != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (next2 instanceof InterfaceC1208950hSM) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (!(next2 instanceof InterfaceC1208950hSM)) {
                    next2 = null;
                }
                InterfaceC1208950hSM interfaceC1208950hSM = (InterfaceC1208950hSM) next2;
                if (interfaceC1208950hSM != null) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    } else {
                        data = null;
                    }
                    if ((data instanceof FusionCardData) && (fusionCardData = (FusionCardData) data) != null && (foldableData = fusionCardData.getFoldableData()) != null) {
                        C1193120h2p c1193120h2p = this.d;
                        MixCommandInterceptor mixCommandInterceptor = new MixCommandInterceptor(fragmentActivity, fragment, aiCardClientDataHolderM0, foldableData, c897690Z3kLIZ, searchAiStreamControlManageVMN0, interfaceC1208950hSM, c1205140hMD, c1193120h2p.LJIIIIZZ, c1193120h2p.LJIIIZ, c1193120h2p.LJIIJ, c1193120h2p.LJIIJJI, c1193120h2p.LJIIL);
                        if (!aiCardClientDataHolderM0.LIZJ().contains(mixCommandInterceptor)) {
                            aiCardClientDataHolderM0.LIZJ().add(mixCommandInterceptor);
                        }
                    }
                }
            }
        }
        Map<String, Object> linkedHashMap = aiCardClientDataHolderM0.b.LIZLLL;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C0ZHL c0zhlB04 = B0();
        if (c0zhlB04 != null && (c874120YAt = c0zhlB04.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof InterfaceC1200350hEU) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC1200350hEU)) {
                next = null;
            }
            InterfaceC1197340h9d interfaceC1197340h9d = (InterfaceC1197340h9d) next;
            if (interfaceC1197340h9d != null) {
                interfaceC1197340h9d.x0(aiCardClientDataHolderM0, aiCardClientDataHolderM0.b.LIZ, linkedHashMap, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0224 A[PHI: r6
      0x0224: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v10 java.lang.String) binds: [B:128:0x0220, B:72:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[PHI: r7
      0x004b: PHI (r7v17 java.lang.String) = (r7v5 java.lang.String), (r7v2 java.lang.String) binds: [B:23:0x0049, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder M0(java.lang.String r24, X.C898510Z6o r25, com.ss.ugc.android.cachalot.core.model.FeedStructModel r26, X.C1200430hEc r27, java.util.Map<java.lang.String, java.lang.Object> r28) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1200460hEf.M0(java.lang.String, X.0Z6o, com.ss.ugc.android.cachalot.core.model.FeedStructModel, X.0hEc, java.util.Map):com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder");
    }
}
